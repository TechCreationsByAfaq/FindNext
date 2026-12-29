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
import com.google.firebase.FirebaseApp
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import androidx.lifecycle.compose.LifecycleStartEffect
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.style.TextOverflow
import kotlinx.coroutines.tasks.await
import org.json.JSONObject

internal enum class Panel { HOME, SAVED, VIEW, SETTINGS, PRIVACY, LOCAL, ACCOUNT, SHARE, PICK, RESULT }
internal enum class FamilyPage { Family, Circle }

@Composable internal fun Dashboard(tab: Tab, profile: Profile, choose: (Tab) -> Unit,
    language: () -> Unit, edit: () -> Unit) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val configured = remember { FirebaseApp.getApps(context).any { it.name == FirebaseApp.DEFAULT_APP_NAME } }
    val token = if (configured) rememberMapboxToken() else null
    val db = if (configured) remember { FirebaseFirestore.getInstance() } else null
    val auth = if (configured) remember { FirebaseAuth.getInstance() } else null
    val user = if (auth != null) rememberFirebaseUser(auth) else null
    val circle = if (db != null) rememberCircle(db, user?.uid) else CircleState()
    val active by LiveSharing.session.collectAsState()
    val status by LiveSharing.status.collectAsState()
    val stopping by LiveSharing.revoking.collectAsState()
    var error by remember { mutableStateOf<String?>(if(configured) null else "Firebase configuration is missing in this build.") }
    var refresh by remember { mutableIntStateOf(0) }
    val locations=rememberFamilyLocations(db,circle.code?.takeUnless { circle.closing },user?.uid,refresh)
    LaunchedEffect(circle.closing, active) {
        if (circle.closing && active != null) LiveSharing.stop(context, "This circle is being deleted.")
    }
    fun requestFamily(){
        if(auth!=null && user==null) scope.launch {
            try { auth.signInAnonymously().await(); error=null }
            catch(e:Exception){error="Sign in under Map > Settings > Help & Support > Family account."}
        }
    }
    var panel by remember { mutableStateOf(Panel.HOME) }
    var fromSettings by remember { mutableStateOf(false) }
    var result by remember { mutableStateOf<Spot?>(null) }
    var here by remember { mutableStateOf<Spot?>(null) }
    var selectedDevice by remember { mutableStateOf<String?>(null) }
    val prefs = remember { context.getSharedPreferences("pinned_map", 0) }
    var saved by remember {
        mutableStateOf(runCatching {
            val json = JSONObject(prefs.getString("pin", "")!!)
            Spot(json.getString("name"), json.getDouble("lat"), json.getDouble("lon"))
        }.getOrNull())
    }
    fun home() { panel = Panel.HOME; selectedDevice=null; fromSettings=false }
    fun shareText(text:String){
        val send=Intent(Intent.ACTION_SEND).setType("text/plain").putExtra(Intent.EXTRA_TEXT,text)
        try { context.startActivity(Intent.createChooser(send,"Share")) }
        catch(e:android.content.ActivityNotFoundException){
            android.widget.Toast.makeText(context,"No sharing app is available.",android.widget.Toast.LENGTH_SHORT).show()
        }
    }
    suspend fun refreshReports(){
        val code=requireNotNull(circle.code)
        requireNotNull(db).collection("findnextCircles").document(code).collection("signals")
            .get(com.google.firebase.firestore.Source.SERVER).await()
        refresh++
    }
    fun show(spot: Spot) { result = spot; panel = Panel.RESULT }
    fun invite() { home(); choose(Tab.Family) }
    fun pick() { panel = Panel.PICK }
    when (panel) {
        Panel.PICK -> {
            PinPicker(token, here ?: saved, ::home) {
                saved = it
                prefs.edit().putString("pin", JSONObject().put("name", it.title)
                    .put("lat", it.lat).put("lon", it.lon).toString()).apply()
                show(it)
            }
            return
        }
        Panel.RESULT -> {
            val spot = result ?: return
            BackHandler { home() }
            Column(Modifier.fillMaxSize().safeDrawingPadding()) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    TextButton({ home() }) { Text("Back") }
                    Title("Location")
                }
                Box(Modifier.weight(1f)) { MapboxReport(token, com.mapbox.geojson.Point.fromLngLat(spot.lon, spot.lat), spot.title) }
                CardBox(Modifier.fillMaxWidth()) {
                    Text(spot.title, Modifier.fillMaxWidth(), textAlign = TextAlign.Center, fontWeight = FontWeight.Bold)
                    Caption("${spot.lat}, ${spot.lon}")
                    Row {
                        TextButton({ shareText("${spot.lat}, ${spot.lon}") }) { Text("Share coordinates") }
                        if (spot == saved) TextButton({
                            saved = null
                            prefs.edit().remove("pin").apply()
                            home()
                        }) { Text("Remove pin") }
                    }
                }
            }
            return
        }
        Panel.SHARE, Panel.ACCOUNT -> {
            fun returnFromAccount() { if (fromSettings) panel = Panel.SETTINGS else home() }
            BackHandler { returnFromAccount() }
            AppWindow(null, choose) {
                if (panel == Panel.SHARE) {
                    val local = context.getSharedPreferences("findnext", 0)
                    val family = local.getString("circleDisplay:" + (circle.code ?: "local"), null)
                        ?: circle.displayName ?: if (circle.code == null || local.getString("createdCircle", null) == circle.code)
                            profile.name + "\u2019s Family" else "My Family"
                    FamilySharingScreen(profile, user?.uid, circle, family, locations.devices.map { it.uid }.toSet(),
                        status, stopping, back = ::returnFromAccount, openFamily = ::invite,
                        stop = { LiveSharing.stop(context) })
                } else PageFrame("Family account", back = ::returnFromAccount) {
                    if (auth == null || db == null) Note("Firebase configuration is missing in this build.")
                    else FamilyAccountContent(profile, auth, db, user, circle, active != null || stopping)
                }
            }
            return
        }
        Panel.SETTINGS -> {
            BackHandler { home() }
            NearTrackSettings(auth, user, active != null || stopping, ::home, edit, language,
                { fromSettings = true; panel = Panel.SHARE },
                { fromSettings = true; panel = Panel.ACCOUNT },
                { panel = Panel.PRIVACY }, ::shareText)
            return
        }
        Panel.SAVED, Panel.LOCAL, Panel.VIEW, Panel.PRIVACY -> {
            fun back(){
                when {
                    panel==Panel.PRIVACY -> panel=Panel.SETTINGS
                    panel==Panel.VIEW && selectedDevice!=null -> selectedDevice=null
                    else -> home()
                }
            }
            BackHandler { back() }
            AppWindow(Tab.Explore,{ home();choose(it) }){
                when(panel){
                    Panel.SAVED -> PageFrame("Saved Places", back = ::back) {
                        saved?.let { spot -> Tile(spot.title, "Saved pin") { show(spot) } }
                        SavedPlaces(::show)
                    }
                    Panel.LOCAL -> PageFrame("My Location",back=::back){
                        UserLocationMap(token,Modifier.fillMaxWidth().height(320.dp)){here=it}
                        here?.let{
                            Note("${it.lat}, ${it.lon}")
                            Action("Share location"){shareText("${it.lat}, ${it.lon}")}
                        }
                    }
                    Panel.VIEW -> PageFrame("Family View",back=::back){
                        val available=circle.members.filter{it.uid!=user?.uid}.mapNotNull { person ->
                            locations.devices.firstOrNull{it.uid==person.uid}?.let{ person to it }
                        }
                        val current=available.firstOrNull{it.first.uid==selectedDevice}
                        if(selectedDevice==null){
                            Note("Choose a family member who has shared their location.")
                            if(available.isEmpty()) Tile("Find My Phone","No other family devices have shared a location yet.")
                            available.forEach{(person,device)->
                                Tile(person.name,device.updateLabel()){selectedDevice=person.uid}
                            }
                            Action("View family",click=::invite)
                        }else{
                            if(current==null) Note("This device no longer has a shared location.")
                            else {
                                Heading(current.first.name)
                                ReportMap(token,current.second,current.first.name,320)
                                Note(current.second.updateLabel())
                            }
                            var checking by remember{mutableStateOf(false)}
                            var feedback by remember{mutableStateOf("")}
                            Action("Refresh location",enabled=!checking){
                                checking=true
                                scope.launch{
                                    try { refreshReports();feedback="Location checked." }
                                    catch(e:CancellationException){throw e}
                                    catch(e:Exception){feedback="Couldn't check for a newer location."}
                                    finally{checking=false}
                                }
                            }
                            if(feedback.isNotEmpty()) Note(feedback)
                        }
                    }
                    Panel.PRIVACY -> PageFrame("Privacy Policy",back=::back){
                        Heading("Profile and account")
                        Note("Your profile and language are saved on this device. Firebase identifies your account. When you join or create a family, its members can see your name and role.")
                        Heading("Location and maps")
                        Note("Location permission lets you see your position. Sharing a location sends coordinates to the people you choose. Live sharing sends your position, phone model and optional self-reported number to your circle. Reports expire within two minutes of the last update.")
                        Note("Mapbox provides map tiles and telemetry controls in its attribution menu. Map requests reveal the viewed area to Mapbox.")
                        Heading("Your choices")
                        Note("Place alerts use background location with permission. Places and alert history are saved locally. You can change permission in Android settings. Clearing storage can remove access to your family account.")
                    }
                    else -> Unit
                }
            }
            return
        }
        Panel.HOME -> Unit
    }
    if(tab!=Tab.Explore && tab!=Tab.Places){
        SafetyFlow(tab,choose,profile,circle,user?.uid,token,locations,active!=null,stopping,status,
            { if(!it) LiveSharing.stop(context) },::refreshReports,edit,error,::requestFamily) { panel = Panel.SETTINGS }
        return
    }
    AppWindow(if(tab==Tab.Places) Tab.Explore else tab,choose){
        if (tab == Tab.Places) Box(Modifier.weight(1f)) {
            PlaceAlerts(token, ::show) { choose(Tab.Explore) }
        } else Box(Modifier.weight(1f)) {
            ExploreScreen(location = { panel = Panel.LOCAL }, alerts = { choose(Tab.Places) },
                saved = { panel = Panel.SAVED }, pin = ::pick)
        }
    }
}
