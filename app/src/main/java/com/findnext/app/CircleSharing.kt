package com.findnext.app

import android.content.Context
import android.content.Intent
import android.net.Uri
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.*
import com.google.firebase.firestore.*
import kotlinx.coroutines.tasks.await

import java.util.concurrent.atomic.AtomicBoolean

internal enum class Phase { OFF, STARTING, LIVE, STOPPING, RETRY }
internal fun Phase.actionLabel() = when (this) {
    Phase.OFF -> "Share Location"
    Phase.STARTING -> "Cancel Sharing"
    Phase.LIVE -> "Stop Sharing"
    Phase.STOPPING -> "Stopping…"
    Phase.RETRY -> "Retry Removal"
}

internal class CircleSharing(private val db: FirebaseFirestore?, private val uid: String?, private val code: String?) {
    var phase by mutableStateOf(Phase.OFF)
        private set
    var notice by mutableStateOf("")
        private set
    private var running: AtomicBoolean? = null
    private var job: Job? = null
    private var pending: com.google.android.gms.tasks.Task<Unit>? = null
    private val ref = if (uid != null && code != null)
        db?.collection("findnextCircles")?.document(code)?.collection("locations")?.document(uid) else null

    fun start(scope: CoroutineScope, context: Context, name: String) {
        val target = ref ?: return
        val store = db ?: return
        if (phase != Phase.OFF) return
        val active = AtomicBoolean(true)
        running = active
        phase = Phase.STARTING
        notice = "Waiting for a location fix and server confirmation."
        job = scope.launch {
            try {
                while (isActive && active.get()) {
                    val fix = preciseFix(context) ?: error("Location unavailable")
                    ensureActive()
                    val point = GeoPoint(fix.latitude, fix.longitude)
                    val upload = store.runTransaction { tx ->
                        check(active.get())
                        tx.set(target, mapOf("device" to name, "point" to point,
                            "updatedAt" to FieldValue.serverTimestamp()))
                        Unit
                    }
                    pending = upload
                    upload.await()
                    pending = null
                    ensureActive()
                    phase = Phase.LIVE
                    notice = "Sharing with your circle while FindNext is open."
                    delay(30000)
                }
            } catch (cancelled: CancellationException) {
                throw cancelled
            } catch (_: Exception) {
                stop("Could not update your location. Check location access and your connection.")
            }
        }
    }

    fun stop(reason: String = "Location updates stopped.") {
        if (phase == Phase.OFF || phase == Phase.STOPPING) return
        running?.set(false)
        job?.cancel()
        phase = Phase.STOPPING
        notice = "Updates stopped. Removing the last location…"
        fun removeLocation() {
            ref?.delete()?.addOnCompleteListener {
                phase = if (it.isSuccessful) Phase.OFF else Phase.RETRY
                notice = if (it.isSuccessful) reason else "Updates stopped. Could not remove the last location. Retry when connected."
            }
        }
        // Cancellation does not abort a Firestore transaction already in flight.
        val upload = pending
        pending = null
        if (upload != null && !upload.isComplete) upload.addOnCompleteListener { removeLocation() }
        else removeLocation()
    }
}

@Composable internal fun SharingPage(sharing: CircleSharing, canShare: Boolean, close: () -> Unit,
    circle: () -> Unit, start: () -> Unit) {
    val phase = sharing.phase
    BackHandler(onBack = close)
    Column(Modifier.fillMaxSize().safeDrawingPadding().verticalScroll(rememberScrollState()).padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp)) {
        TextButton(close) { Text("Back") }
        Title(phase.actionLabel())
        CardBox(Modifier.fillMaxWidth()) {
            Icon(Icons.Rounded.LocationOn, null, tint = Blue, modifier = Modifier.size(36.dp))
            if (phase == Phase.OFF) {
                Text("Share with your circle", fontWeight = FontWeight.Bold)
                Caption("Members will see your name and current position. FindNext updates it about every 30 seconds while open. Leaving the dashboard stops updates and requests removal of your last position.")
                if (!canShare) Caption("Sign in and join or create a circle first.")
            } else {
                Text("Your family circle", fontWeight = FontWeight.Bold)
                Caption("Stopping ends updates immediately and requests deletion of your last shared position. It does not remove you from the circle or disable place alerts.")
            }
            if (sharing.notice.isNotEmpty()) Text(sharing.notice, color = Navy)
        }
        if (phase == Phase.OFF) Primary(if (canShare) "Start Sharing" else "Open Circle",
            Modifier.fillMaxWidth(), action = if (canShare) start else circle)
        else {
            Button({ sharing.stop() }, Modifier.fillMaxWidth().heightIn(min = 52.dp),
                enabled = phase != Phase.STOPPING, colors = ButtonDefaults.buttonColors(containerColor = Coral)) {
                Text(phase.actionLabel())
            }
            if (phase == Phase.LIVE) TextButton(close) { Text("Keep sharing") }
        }
    }
}

@Composable internal fun FamilyRoster(profile: Profile, circle: CircleState, db: FirebaseFirestore?,
    uid: String?, openCircle: () -> Unit, show: (Spot) -> Unit) {
    var locations by remember(circle.code, uid) { mutableStateOf(emptyList<Pair<Spot, Long>>()) }
    var now by remember { mutableLongStateOf(System.currentTimeMillis()) }
    LaunchedEffect(Unit) { while (true) { now = System.currentTimeMillis(); delay(15000) } }
    DisposableEffect(db, circle.code, uid, circle.members) {
        val listener = circle.code?.let { code ->
            db?.collection("findnextCircles")?.document(code)?.collection("locations")
                ?.addSnapshotListener(MetadataChanges.INCLUDE) { snapshot, _ ->
                    locations = if (snapshot == null || snapshot.metadata.isFromCache) emptyList()
                    else snapshot.documents.mapNotNull { doc ->
                        val member = circle.members.find { it.uid == doc.id } ?: return@mapNotNull null
                        val point = doc.getGeoPoint("point") ?: return@mapNotNull null
                        val stamp = doc.getTimestamp("updatedAt")?.toDate()?.time ?: return@mapNotNull null
                        Spot(member.name, point.latitude, point.longitude) to stamp
                    }
                }
        }
        onDispose { listener?.remove() }
    }
    CardBox(Modifier.fillMaxWidth()) {
        Text("Family members", fontWeight = FontWeight.Bold)
        Text(profile.name + " (You)", color = Blue)
        circle.members.filter { it.uid != uid }.forEach { Text(it.name + " · " + it.role) }
        if (circle.code == null) Caption("Open Circle to sign in, join a group or invite members.")
        Primary(if (circle.code == null) "Open Circle" else "Invite Members", action = openCircle)
    }
    locations.filter { now - it.second in -15000L..120000L }.forEach { (spot, _) ->
        CardBox(Modifier.fillMaxWidth()) {
            Text(spot.title)
            TextButton({ show(spot) }) { Text("View recent location") }
        }
    }
}