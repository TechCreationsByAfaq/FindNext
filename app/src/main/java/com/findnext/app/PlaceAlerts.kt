package com.findnext.app

import android.Manifest.permission.*
import android.app.NotificationManager
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import kotlin.math.roundToInt
import kotlinx.coroutines.ensureActive
import android.content.*
import android.net.Uri
import android.os.Build
import android.provider.Settings
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.core.app.NotificationManagerCompat
import androidx.lifecycle.compose.LifecycleResumeEffect
import com.google.android.gms.location.LocationServices
import kotlinx.coroutines.launch
import java.text.DateFormat
import java.util.Date

@Composable internal fun PlaceAlerts(token: String?, show: (Spot) -> Unit, close: () -> Unit) {
    val app = LocalContext.current.applicationContext
    val prefs = remember { app.getSharedPreferences(ALERTS, 0) }
    val scope = rememberCoroutineScope()
    var list by remember { mutableStateOf(pins(app)) }
    var creating by rememberSaveable { mutableStateOf(false) }
    var name by rememberSaveable { mutableStateOf("") }
    var coords by rememberSaveable { mutableStateOf("") }
    var radius by rememberSaveable { mutableIntStateOf(250) }
    var message by remember { mutableStateOf("") }
    var lookup by remember { mutableStateOf<kotlinx.coroutines.Job?>(null) }
    var busy by remember { mutableStateOf(false) }
    var request by rememberSaveable { mutableStateOf<String?>(null) }
    var removing by remember { mutableStateOf<Pin?>(null) }
    var refresh by remember { mutableIntStateOf(0) }
    val permissions = rememberLauncherForActivityResult(ActivityResultContracts.RequestMultiplePermissions()) {
        refresh++
        if (it.values.any { ok -> !ok }) message = "Permission declined. You can change it in app settings."
    }
    LifecycleResumeEffect(app) {
        refresh++
        list = pins(app)
        val listener = SharedPreferences.OnSharedPreferenceChangeListener { _, _ -> list = pins(app); refresh++ }
        prefs.registerOnSharedPreferenceChangeListener(listener)
        onPauseOrDispose { prefs.unregisterOnSharedPreferenceChangeListener(listener) }
    }
    val precise = remember(refresh) { app.granted(ACCESS_FINE_LOCATION) }
    val background = remember(refresh) { app.canMonitor() }
    val notifications = remember(refresh) {
        NotificationManagerCompat.from(app).areNotificationsEnabled() &&
            (Build.VERSION.SDK_INT < 26 || app.getSystemService(NotificationManager::class.java)
                .getNotificationChannel(CHANNEL)?.importance != NotificationManager.IMPORTANCE_NONE)
    }
    fun settings() {
        app.startActivity(Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS, Uri.parse("package:" + app.packageName))
            .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK))
    }
    fun stop(pin: Pin, delete: Boolean) {
        message = ""
        if (delete) prefs.edit().remove("place:${pin.id}").apply() else pin.copy(enabled = false).save(app)
        app.getSystemService(NotificationManager::class.java).cancel(pin.id, 1)
        if (pin.enabled) {
            busy = true
            LocationServices.getGeofencingClient(app).removeGeofences(listOf(pin.id)).addOnCompleteListener {
                busy = false
                if (!it.isSuccessful) message = "Alerts stopped locally. Android could not remove the location boundary."
            }
        }
    }
    fun back() {
        if (creating) {
            lookup?.cancel()
            creating = false
            message = ""
        } else close()
    }
    BackHandler { back() }
    if (creating) {
        var query by rememberSaveable { mutableStateOf("") }
        val focus = LocalFocusManager.current
        val selected = remember(coords) { parsePin("Center", coords, 250)?.spot() }
        fun select(spot: Spot) {
            coords = "${spot.lat}, ${spot.lon}"
            query = ""
            message = ""
            focus.clearFocus()
        }
        fun locate(current: Boolean) {
            if (busy) return
            focus.clearFocus()
            message = ""
            if (current && !precise) {
                permissions.launch(arrayOf(ACCESS_FINE_LOCATION, ACCESS_COARSE_LOCATION))
                return
            }
            busy = true
            lookup = scope.launch {
                try {
                    val found = if (current) preciseFix(app)?.let { Spot("", it.latitude, it.longitude) }
                        else searchSpot(app, query.trim())
                    kotlinx.coroutines.currentCoroutineContext().ensureActive()
                    if (found != null) select(found)
                    else message = if (current) "No location fix. Try searching for an address."
                        else "No match found. Try another address or enter latitude, longitude."
                } catch (_: SecurityException) {
                    message = "Location access is required for your current position."
                } finally { busy = false }
            }
        }
        PageFrame("Add area", back = ::back) {
            OutlinedTextField(name, { name = it.take(60) }, Modifier.fillMaxWidth(),
                label = { Text("Area name") }, placeholder = { Text("Home, school or work") },
                leadingIcon = { Icon(Icons.Outlined.BookmarkBorder, null, tint = Blue) },
                singleLine = true, shape = CardShape, colors = fieldColors())
            OutlinedTextField(query, { query = it }, Modifier.fillMaxWidth(), enabled = !busy,
                label = { Text("Address or coordinates") }, singleLine = true,
                shape = CardShape, colors = fieldColors(),
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
                keyboardActions = KeyboardActions(onSearch = { if (query.isNotBlank()) locate(false) }),
                trailingIcon = { IconButton({ locate(false) }, enabled = query.isNotBlank() && !busy) {
                    Icon(Icons.Outlined.Search, "Search", tint = Blue)
                } })
            if (busy) LinearProgressIndicator(Modifier.fillMaxWidth())
            if (message.isNotBlank()) Note(message)
            if (selected == null) {
                Surface(shape = CardShape, color = Color.White, border = BorderStroke(1.dp, Line)) {
                    Column(Modifier.fillMaxWidth().padding(16.dp), horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Illustration(Art.Location, Modifier.width(76.dp).height(48.dp))
                        Note("Search or use your location to preview the area.", center = true)
                        Action("Use current location", outline = true, enabled = !busy,
                            icon = Icons.Outlined.MyLocation) { locate(true) }
                    }
                }
            } else {
                Box(Modifier.fillMaxWidth().height(164.dp).previewClip()) {
                    AreaMap(token, selected, radius) { if (!busy) select(it) }
                    FilledIconButton({ locate(true) }, Modifier.align(Alignment.TopEnd).padding(10.dp),
                        enabled = !busy, colors = IconButtonDefaults.filledIconButtonColors(containerColor = Color.White)) {
                        Icon(Icons.Outlined.MyLocation, "Use current location", tint = Blue)
                    }
                }
                Note("Tap the map to move the pin.", center = true)
            }
            Surface(shape = CardShape, color = Color.White, border = BorderStroke(1.dp, Line)) {
                Column(Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 6.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text("Alert radius", Modifier.weight(1f), color = Navy, fontWeight = FontWeight.Bold)
                        Surface(shape = CardShape, color = Mist) {
                            Text("$radius m", Modifier.padding(horizontal = 12.dp, vertical = 5.dp),
                                color = Blue, fontWeight = FontWeight.Bold)
                        }
                    }
                    Slider(radius.toFloat(), { radius = it.roundToInt() }, valueRange = 150f..1000f, steps = 16,
                        colors = SliderDefaults.colors(thumbColor = Blue, activeTrackColor = Blue, inactiveTrackColor = Mist))
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("150 m", color = InkLight, style = MaterialTheme.typography.labelMedium)
                        Text("1 km", color = InkLight, style = MaterialTheme.typography.labelMedium)
                    }
                }
            }
            Note("Set up arrival and departure alerts after saving.", center = true)
            Action("Save area", enabled = !busy && name.isNotBlank() && selected != null && query.isBlank()) {
                val pin = parsePin(name, coords, radius) ?: return@Action
                pin.save(app)
                list = pins(app)
                creating = false
                request = pin.id
                message = ""
            }
        }
        return
    }
    PageFrame("Places & Alerts", back = ::back) {
        CardBox(Modifier.fillMaxWidth()) {
            Title("Place alerts")
            val unavailable=remember(refresh){prefs.getBoolean("monitoringUnavailable",false)}
            if(unavailable && list.any{it.enabled}){
                Primary("Reconnect place monitoring",enabled=!busy){
                    if(!app.canMonitor()) settings()
                    else {
                        busy=true
                        register(app,list.filter{it.enabled}) { ok ->
                            prefs.edit().putBoolean("monitoringUnavailable",!ok).apply()
                            message=if(ok)"Place monitoring reconnected." else "Check Location and Google Play services."
                            busy=false
                        }
                    }
                }
            }
            Caption("Get notified when this phone enters or leaves a saved area. Alerts may be delayed.")
            Action("Add area", enabled = list.size < LIMIT && !busy, icon = Icons.Outlined.Add) {
                name = ""
                coords = ""
                radius = 250
                creating = true
                message = ""
            }
            if (message.isNotEmpty()) Caption(message)
            if (busy) LinearProgressIndicator(Modifier.fillMaxWidth())
        }
        val events=remember(refresh){placeHistory(app)}
        if(events.length()>0) CardBox(Modifier.fillMaxWidth()){
            Title("Recent activity")
            repeat(minOf(30,events.length())) { i ->
                events.optJSONObject(i)?.let{ event->
                    Text(event.optString("message"))
                    Caption(DateFormat.getDateTimeInstance().format(Date(event.optLong("time"))))
                }
            }
        }
        for (pin in list) key(pin.id) {
            CardBox(Modifier.fillMaxWidth()) {
                Text(pin.name, style = MaterialTheme.typography.titleLarge)
                Caption("${pin.radius} m radius · " + when {
                    !pin.enabled -> "Alerts off"
                    !background || !notifications -> "Check permissions"
                    prefs.getBoolean("monitoringUnavailable", false) -> "Reconnect monitoring"
                    else -> "Alerts on"
                })
                pin.arrived?.let {
                    Caption((if (it) "Arrived" else "Left") + " · " + DateFormat.getDateTimeInstance().format(Date(pin.time)))
                }

                Primary("Check pin") { show(pin.spot()) }
                if (pin.enabled) TextButton({ stop(pin, false) }, enabled = !busy) { Text("Turn off alerts") }
                if (!pin.enabled || !background || !notifications) {
                    TextButton({ request = pin.id; message = "" }, enabled = !busy) {
                        Text(if (pin.enabled) "Review access" else "Set up alerts")
                    }
                }
                TextButton({ removing = pin }, enabled = !busy) { Text("Remove area") }
            }
        }
        removing?.let { pin ->
            AlertDialog(onDismissRequest = { removing = null }, title = { Text("Remove ${pin.name}?") },
                text = { Text("This stops alerts for this place. Recent activity is kept.") },
                confirmButton = { TextButton({ stop(pin, true); removing = null }) { Text("Remove") } },
                dismissButton = { TextButton({ removing = null }) { Text("Cancel") } })
        }
        list.find { it.id == request }?.let { pin ->
            val action = when {
                !precise -> "Allow precise location"
                !notifications && Build.VERSION.SDK_INT >= 33 && !app.granted(POST_NOTIFICATIONS) -> "Allow notifications"
                !notifications -> "Notification settings"
                !background && Build.VERSION.SDK_INT == 29 -> "Allow background access"
                !background -> "Location settings"
                else -> "Turn on alerts"
            }
            AlertDialog(onDismissRequest = { request = null }, title = { Text(pin.name) },
                text = {
                    Column {
                        Text("NearTrack uses precise location even when closed to detect arrivals and departures on this phone. Android location access applies to the app. Only enabled areas send alerts.")
                        Spacer(Modifier.height(10.dp))
                        Text("Choose Allow all the time under Location. You can revoke access in app settings. Google Play services is required.")
                        if (message.isNotEmpty()) Caption(message)
                        TextButton({ settings() }) { Text("Open app settings") }
                    }
                },
                confirmButton = { TextButton({
                    when {
                        !precise -> permissions.launch(arrayOf(ACCESS_FINE_LOCATION, ACCESS_COARSE_LOCATION))
                        !notifications && Build.VERSION.SDK_INT >= 33 && !app.granted(POST_NOTIFICATIONS) ->
                            permissions.launch(arrayOf(POST_NOTIFICATIONS))
                        !notifications -> settings()
                        !background && Build.VERSION.SDK_INT == 29 -> permissions.launch(arrayOf(ACCESS_BACKGROUND_LOCATION))
                        !background -> settings()
                        else -> {
                            request = null
                            busy = true
                            app.ensureChannel()
                            register(app, listOf(pin)) { success ->
                                busy = false
                                if (success && prefs.contains("place:${pin.id}")) {
                                    pin.copy(enabled = true, arrived = null, time = 0).save(app)
                                    message = "Alerts enabled for ${pin.name}."
                                } else message = "Could not enable alerts. Check Google Play services and location settings."
                            }
                        }
                    }
                }) { Text(action) } },
                dismissButton = { TextButton({ request = null }) { Text("Cancel") } })
        }
    }
}

internal fun parsePin(name: String, input: String, radius: Int): Pin? {
    val parts = input.split(',')
    if (parts.size != 2) return null
    return runCatching { Pin(name.trim(), parts[0].trim().toDouble(), parts[1].trim().toDouble(), radius) }.getOrNull()
}