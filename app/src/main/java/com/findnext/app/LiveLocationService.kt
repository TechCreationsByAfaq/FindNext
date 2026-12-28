package com.findnext.app
import android.app.*
import android.content.*
import android.os.*
import androidx.compose.runtime.*
import androidx.core.app.NotificationCompat
import androidx.core.content.ContextCompat
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.*

import com.mapbox.geojson.Point
import kotlinx.coroutines.*
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.tasks.await


internal fun recentLocation(nowNanos:Long, fixNanos:Long) = nowNanos - fixNanos in 0L..90_000_000_000L
internal fun nextUpdateDelay(intervalSeconds:Int,elapsedMillis:Long) =
    (intervalSeconds * 1000L - elapsedMillis).coerceAtLeast(1000L)

internal data class LiveSession(val uid:String,val circle:String,val interval:Int,val minutes:Int,val number:String?){
    private val end=SystemClock.elapsedRealtime()+minutes*60000L
    fun remaining()=(end-SystemClock.elapsedRealtime()).coerceAtLeast(0)
}
internal object LiveSharing {
    val session=MutableStateFlow<LiveSession?>(null)
    val status=MutableStateFlow<String?>(null)
    val revoking=MutableStateFlow(false)
    fun start(context:Context,next:LiveSession){
        if(session.value!=null || revoking.value)return
        status.value="Getting location…"
        session.value=next
        try { ContextCompat.startForegroundService(context,Intent(context,LiveLocationService::class.java)) }
        catch(e:Exception){session.value=null;status.value="Unable to start sharing."}
    }
    fun stop(context:Context,reason:String?=null){
        val s=session.value ?: return
        session.value=null
        status.value=reason
        context.stopService(Intent(context,LiveLocationService::class.java))
        val db=FirebaseFirestore.getInstance()
        val doc=db.collection("findnextCircles").document(s.circle)
        revoking.value=true
        db.batch().delete(doc.collection("locations").document(s.uid))
            .delete(doc.collection("signals").document(s.uid)).commit().addOnCompleteListener{
                revoking.value=false
                if(!it.isSuccessful)status.value="Updates stopped. The last report may remain until expiry."
            }
    }
}
class LiveLocationService:Service(){
    private val scope=CoroutineScope(SupervisorJob()+Dispatchers.Main.immediate)
    private var running:LiveSession?=null
    override fun onBind(intent:Intent?)=null
    override fun onStartCommand(intent:Intent?,flags:Int,startId:Int):Int{
        val s=LiveSharing.session.value
        if(s==null || intent?.action=="stop"){
            LiveSharing.stop(this)
            stopSelf()
            return START_NOT_STICKY
        }
        if(running===s)return START_NOT_STICKY
        running=s
        try{
            if(Build.VERSION.SDK_INT>=26)getSystemService(NotificationManager::class.java)
                .createNotificationChannel(NotificationChannel("live","Live location",NotificationManager.IMPORTANCE_LOW))
            val stop=PendingIntent.getService(this,0,Intent(this,LiveLocationService::class.java).setAction("stop"),PendingIntent.FLAG_IMMUTABLE)
            startForeground(3481,NotificationCompat.Builder(this,"live").setSmallIcon(android.R.drawable.ic_menu_mylocation)
                .setContentTitle("NearTrack · Sharing live location").setOngoing(true)
                .setContentText("Family updates every ${s.interval}s · Tap Stop to end sharing")
                .setWhen(System.currentTimeMillis()+s.remaining()).setUsesChronometer(true)
                .setChronometerCountDown(true).setOnlyAlertOnce(true)
                .addAction(0,"Stop sharing",stop).build())
        }catch(e:Exception){LiveSharing.stop(this,"Could not start location service.");return START_NOT_STICKY}
        scope.launch{
            val db=FirebaseFirestore.getInstance()
            val doc=db.collection("findnextCircles").document(s.circle)
            val membership=db.collection("findnextMemberships").document(s.uid).addSnapshotListener{snap,error->
                if(LiveSharing.session.value===s && (error!=null || (snap!=null && !snap.metadata.isFromCache && snap.getString("circleId")!=s.circle)))
                    LiveSharing.stop(this@LiveLocationService,"Sharing ended because your circle changed.")
            }
            try{
                withTimeoutOrNull(s.remaining()){
                    val clock = db.circleClock(s.uid)
                    while(isActive && LiveSharing.session.value===s){
                        val accuracy=locationAccuracy(applicationContext)
                        check(accuracy!=Accuracy.None)
                        val started=SystemClock.elapsedRealtime()
                        try {
                            val fix=currentLocation(applicationContext,accuracy)
                            ensureActive()
                            check(FirebaseAuth.getInstance().uid==s.uid)
                            if(fix!=null && recentLocation(SystemClock.elapsedRealtimeNanos(),fix.elapsedRealtimeNanos) && s.remaining()>0 && LiveSharing.session.value===s){
                                val data=mutableMapOf<String,Any>("device" to Build.MODEL.ifBlank { "Android phone" },
                                    "point" to GeoPoint(fix.latitude,fix.longitude),
                                    "updatedAt" to FieldValue.serverTimestamp(),
                                    "expiresAt" to clock.expiry(s.remaining()))
                                s.number?.let{data["number"]=it}
                                db.batch().set(doc.collection("locations").document(s.uid),data)
                                    .set(doc.collection("signals").document(s.uid),mapOf("updatedAt" to FieldValue.serverTimestamp()))
                                    .commit().await()
                                LiveSharing.status.value="Latest update saved to your circle."
                            }else LiveSharing.status.value="Waiting for a recent location fix."
                        } catch(e:FirebaseFirestoreException) {
                            if(e.code==FirebaseFirestoreException.Code.PERMISSION_DENIED ||
                                e.code==FirebaseFirestoreException.Code.UNAUTHENTICATED){
                                LiveSharing.status.value="Sharing unavailable. Check circle membership and server permissions."
                                break
                            }
                            LiveSharing.status.value="Update delayed. Retrying automatically."
                        }
                        delay(nextUpdateDelay(s.interval,SystemClock.elapsedRealtime()-started))
                    }
                }
            }catch(e:CancellationException){throw e}
            catch(e:Exception){LiveSharing.status.value="Sharing stopped. Check permissions and connection."}
            finally{
                membership.remove()
                if(LiveSharing.session.value===s)LiveSharing.stop(this@LiveLocationService,if(s.remaining()==0L)"Session ended" else LiveSharing.status.value)
            }
        }
        return START_NOT_STICKY
    }
    override fun onDestroy(){scope.cancel();super.onDestroy()}
}
internal data class FamilyLocation(val uid:String,val device:String,val point:Point,val updatedAt:Long,val number:String?,val expiresAt:Long){
    fun updateLabel()=android.text.format.DateUtils.getRelativeTimeSpanString(updatedAt).toString()
}
internal data class FamilyLocations(val devices:List<FamilyLocation> = emptyList(), val error: String? = null)
@Composable
internal fun rememberFamilyLocations(db: FirebaseFirestore?, circle: String?, uid: String?, refresh: Int): FamilyLocations {
    val reports = rememberReports(db, circle, uid, refresh)
    return FamilyLocations(reports.rows.mapNotNull { row ->
        val point = row.getGeoPoint("point") ?: return@mapNotNull null
        FamilyLocation(row.id, row.getString("device") ?: "Phone",
            Point.fromLngLat(point.longitude, point.latitude),
            row.getTimestamp("updatedAt")?.toDate()?.time ?: return@mapNotNull null,
            row.getString("number"), row.getTimestamp("expiresAt")!!.toDate().time)
    }, reports.error)
}
