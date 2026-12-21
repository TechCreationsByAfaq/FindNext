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
import org.json.JSONObject

internal enum class Panel { HOME, SHARE, PICK, RESULT }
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
    val sharing = remember(user?.uid, circle.code) { CircleSharing(db, user?.uid, circle.code) }
    LifecycleStartEffect(sharing) { onStopOrDispose { sharing.stop() } }
    var page by rememberSaveable { mutableStateOf(FamilyPage.Family) }
    var panel by remember { mutableStateOf(Panel.HOME) }
    var result by remember { mutableStateOf<Spot?>(null) }
    var here by remember { mutableStateOf<Spot?>(null) }
    var denied by remember { mutableStateOf(false) }
    val prefs = remember { context.getSharedPreferences("pinned_map", 0) }
    var saved by remember {
        mutableStateOf(runCatching {
            val json = JSONObject(prefs.getString("pin", "")!!)
            Spot(json.getString("name"), json.getDouble("lat"), json.getDouble("lon"))
        }.getOrNull())
    }
    fun home() { panel = Panel.HOME }
    fun show(spot: Spot) { result = spot; panel = Panel.RESULT }
    fun invite() { home(); page = FamilyPage.Circle; choose(Tab.Family) }
    fun pick() { panel = Panel.PICK }
    val permission = rememberLauncherForActivityResult(ActivityResultContracts.RequestMultiplePermissions()) {
        denied = !it.values.any { allowed -> allowed }
        if (!denied && panel == Panel.SHARE) sharing.start(scope, context, profile.name)
    }
    when (panel) {
        Panel.PICK -> {
            PinPicker(saved ?: here, ::home) {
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
                Box(Modifier.weight(1f)) { StreetMap(spot) }
                CardBox(Modifier.fillMaxWidth()) {
                    Text(spot.title, Modifier.fillMaxWidth(), textAlign = TextAlign.Center, fontWeight = FontWeight.Bold)
                    Caption("${spot.lat}, ${spot.lon}")
                    Row {
                        OpenMap("Open maps", "geo:${spot.lat},${spot.lon}?q=${spot.lat},${spot.lon}")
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
        Panel.SHARE -> {
            SharingPage(sharing, circle.code != null && user != null, ::home, ::invite) {
                permission.launch(arrayOf(android.Manifest.permission.ACCESS_COARSE_LOCATION,
                    android.Manifest.permission.ACCESS_FINE_LOCATION))
            }
            if (denied) AlertDialog(onDismissRequest = { denied = false }, title = { Text("Location access needed") },
                text = { Text("Sharing is off. Enable location in Android settings to start sharing.") },
                confirmButton = { TextButton({ denied = false }) { Text("OK") } })
            return
        }
        Panel.HOME -> Unit
    }
    Column(Modifier.fillMaxSize().safeDrawingPadding()) {
        Row(Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 10.dp), verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f)) {
                Caption("FindNext")
                Title(tab.label)
            }
            if (tab == Tab.Map) RoundIcon(Icons.Rounded.AddLocationAlt, "Pin location", ::pick)
            RoundIcon(Icons.Rounded.Person, "Edit profile", edit)
        }
        Box(Modifier.weight(1f)) {
            if (tab == Tab.Map) {
                Column(Modifier.fillMaxSize()) {
                    Box(Modifier.weight(1f)) {
                        UserLocationMap(token, Modifier.fillMaxSize()) { here = it }
                        saved?.let { spot ->
                            FilledTonalButton({ show(spot) }, Modifier.align(Alignment.TopStart).padding(8.dp).fillMaxWidth(.66f)) {
                                Icon(Icons.Rounded.Place, null)
                                Text(spot.title, maxLines = 1, overflow = TextOverflow.Ellipsis)
                            }
                        }
                    }
                    if (sharing.notice.isNotBlank()) Caption(sharing.notice, Modifier.padding(horizontal = 16.dp))
                    Row(Modifier.fillMaxWidth().padding(12.dp).height(IntrinsicSize.Min),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        val button = Modifier.weight(1f).heightIn(min = 56.dp).fillMaxHeight()
                        Button(::invite, button, shape = CardShape, contentPadding = PaddingValues(6.dp)) {
                            Text("Invite Members", textAlign = TextAlign.Center)
                        }
                        Button({ panel = Panel.SHARE }, button, shape = CardShape, contentPadding = PaddingValues(6.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = if (sharing.phase == Phase.LIVE) Coral else Navy)) {
                            Text(sharing.phase.actionLabel(), textAlign = TextAlign.Center)
                        }
                    }
                }
            } else key(tab) {
                Column(Modifier.fillMaxSize()) {
                    if (tab == Tab.Family) {
                        TabRow(selectedTabIndex = page.ordinal, containerColor = Color.White) {
                            FamilyPage.entries.forEach { option ->
                                androidx.compose.material3.Tab(selected = page == option, onClick = { page = option },
                                    text = { Text(option.name) })
                            }
                        }
                    }
                    key(page) {
                        Column(Modifier.weight(1f).verticalScroll(rememberScrollState()).padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(14.dp)) {
                            when (tab) {
                                Tab.Map -> Unit
                                Tab.Family -> if (page == FamilyPage.Family)
                                    FamilyRoster(profile, circle, db, user?.uid, ::invite, ::show)
                                else if (db != null && auth != null)
                                    FamilyAccountContent(profile, auth, db, user, circle, sharing.phase != Phase.OFF)
                                else CardBox(Modifier.fillMaxWidth()) {
                                    Title("Family circle")
                                    Caption("This build needs Firebase configuration to sign in or invite members.")
                                    TextButton({ page = FamilyPage.Family }) { Text("View family") }
                                }
                                Tab.Places -> {
                                    PlaceAlerts(::show)
                                    SavedPlaces(::show)
                                }
                                Tab.Explore -> Explore(profile, saved, ::show, ::pick, ::invite,
                                    { choose(Tab.Places) }, { panel = Panel.SHARE }, sharing.phase, language, edit)
                            }
                        }
                    }
                }
            }
        }
        NavigationBar(containerColor = Color.White, windowInsets = WindowInsets(0)) {
            Tab.entries.forEach { item ->
                NavigationBarItem(tab == item, {
                    if (item == Tab.Family) page = FamilyPage.Family
                    choose(item)
                }, icon = { Icon(item.icon, null) }, label = { Text(item.label) })
            }
        }
    }
}

@Composable private fun Explore(profile: Profile, saved: Spot?, show: (Spot) -> Unit, pick: () -> Unit,
    invite: () -> Unit, places: () -> Unit, share: () -> Unit, phase: Phase, language: () -> Unit, edit: () -> Unit) {
    Row(Modifier.fillMaxWidth().background(Brush.linearGradient(listOf(Navy, Blue)), CardShape)
        .clickable(onClick = edit).padding(20.dp), verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(14.dp)) {
        Portrait(profile)
        Column(Modifier.weight(1f)) {
            Text(profile.name, fontSize = 22.sp, fontWeight = FontWeight.Bold, color = Color.White)
            Text(profile.role, color = Pale)
        }
        Icon(Icons.Rounded.Edit, "Edit profile", tint = Color.White)
    }
    Text("Quick actions", fontWeight = FontWeight.Bold, color = Navy, fontSize = 18.sp)
    Row(Modifier.fillMaxWidth().height(IntrinsicSize.Min), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
        ActionTile(Icons.Rounded.AddLocationAlt, "Pin location", Blue, pick)
        ActionTile(Icons.Rounded.Notifications, "Place alerts", Teal, places)
    }
    Row(Modifier.fillMaxWidth().height(IntrinsicSize.Min), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
        ActionTile(Icons.Rounded.GroupAdd, "Invite Members", Violet, invite)
        ActionTile(Icons.Rounded.Share, phase.actionLabel(), Coral, share)
    }
    CardBox(Modifier.fillMaxWidth()) {
        saved?.let {
            Text("Saved pin", fontWeight = FontWeight.Bold)
            TextButton({ show(it) }) { Icon(Icons.Rounded.Place, null); Text(it.title) }
            HorizontalDivider()
        }
        TextButton(language) { Icon(Icons.Rounded.Language, null); Spacer(Modifier.width(10.dp)); Text("Change language") }
    }
}

@Composable private fun RowScope.ActionTile(icon: ImageVector, title: String, color: Color, click: () -> Unit) {
    Surface(onClick = click, modifier = Modifier.weight(1f).fillMaxHeight(), shape = CardShape, color = Color.White) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Icon(icon, null, Modifier.background(color.copy(alpha = .12f), CircleShape).padding(10.dp), tint = color)
            Text(title, fontWeight = FontWeight.SemiBold, color = Navy)
        }
    }
}