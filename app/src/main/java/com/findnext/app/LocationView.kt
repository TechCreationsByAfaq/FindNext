package com.findnext.app

import android.content.Context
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
import androidx.compose.ui.viewinterop.AndroidView
import com.mapbox.geojson.Point
import com.mapbox.maps.CameraOptions
import com.mapbox.maps.MapInitOptions
import com.mapbox.maps.Style
import com.mapbox.maps.plugin.gestures.gestures
import com.mapbox.maps.plugin.scalebar.scalebar
import android.location.Geocoder

internal data class Spot(val title: String, val lat: Double, val lon: Double)
internal fun Pin.spot() = Spot(name, lat, lon)

@Suppress("DEPRECATION")
internal suspend fun searchSpot(context: Context, input: String): Spot? = withContext(Dispatchers.IO) {
    parsePin("Pin", input, 250)?.let { return@withContext it.spot().copy(title = input) }
    runCatching {
        Geocoder(context).getFromLocationName(input.trim(), 1)?.firstOrNull()?.let {
            Spot(it.featureName ?: input.trim(), it.latitude, it.longitude)
        }
    }.getOrNull()
}

@Composable internal fun PinPicker(token: String?, start: Spot?, close: () -> Unit, save: (Spot) -> Unit) {
    val context = LocalContext.current
    val focus = androidx.compose.ui.platform.LocalFocusManager.current
    val scope = rememberCoroutineScope()
    var query by rememberSaveable { mutableStateOf("") }
    var label by rememberSaveable { mutableStateOf("") }
    var notice by remember { mutableStateOf("Tap the map or drag it under the pin") }
    var selected by remember { mutableStateOf(start) }
    var target by remember { mutableStateOf(start) }
    var request by remember { mutableIntStateOf(0) }
    var job by remember { mutableStateOf<Job?>(null) }
    var settle by remember { mutableStateOf<Job?>(null) }
    var moving by remember { mutableStateOf(false) }
    var failed by remember(token) { mutableStateOf(false) }
    var ready by remember(token, failed) { mutableStateOf(false) }
    fun moveTo(spot: Spot) {
        target = spot
        selected = spot
        request++
    }
    fun settling() {
        moving = true
        settle?.cancel()
        settle = scope.launch { delay(350); moving = false }
    }
    fun manual() {
        job?.cancel()
        job = null
        focus.clearFocus()
        settling()
        query = ""
        notice = "Tap the map or drag it under the pin"
    }
    fun locate(current: Boolean) {
        val input = query.trim()
        if (!current && input.isEmpty()) return
        focus.clearFocus()
        job?.cancel()
        notice = if (current) "Finding your location…" else "Searching…"
        job = scope.launch(start = CoroutineStart.LAZY) {
            val result = if (current) {
                val accuracy = locationAccuracy(context)
                runCatching { currentLocation(context, accuracy) }.getOrNull()?.let {
                    Spot("My location", it.latitude, it.longitude)
                }
            } else searchSpot(context, input)
            ensureActive()
            job = null
            if (result == null) notice = "No result. Search again or tap the map."
            else {
                moveTo(result)
                if (!current && label.isBlank() && parsePin("Pin", input, 250) == null) label = result.title.take(60)
                query = ""
                notice = "Tap the map or drag it under the pin"
            }
        }
        job?.start()
    }
    val permission = rememberLauncherForActivityResult(ActivityResultContracts.RequestMultiplePermissions()) {
        if (locationAccuracy(context) != Accuracy.None) locate(true)
        else notice = "Location access off. Search or tap the map."
    }
    LaunchedEffect(Unit) {
        if (start == null && locationAccuracy(context) != Accuracy.None) locate(true)
    }
    BackHandler(onBack = close)
    val rounded = androidx.compose.foundation.shape.RoundedCornerShape(18.dp)
    Column(Modifier.fillMaxSize().background(Color(0xFFEEF5FC)).safeDrawingPadding().imePadding()) {
        Row(Modifier.fillMaxWidth().padding(horizontal = 8.dp), verticalAlignment = Alignment.CenterVertically) {
            IconButton(close) { Icon(Icons.Rounded.ArrowBack, "Back", tint = Navy) }
            Text("Pin Location", Modifier.weight(1f), color = Navy, fontSize = 21.sp, fontWeight = FontWeight.Bold)
            IconButton({
                if (locationAccuracy(context) != Accuracy.None) locate(true)
                else permission.launch(arrayOf(android.Manifest.permission.ACCESS_FINE_LOCATION,
                    android.Manifest.permission.ACCESS_COARSE_LOCATION))
            }) { Icon(Icons.Rounded.MyLocation, "Find my location", tint = Navy) }
        }
        OutlinedTextField(query, { query = it; job?.cancel(); job = null; notice = "Search or tap the map" },
            Modifier.fillMaxWidth().padding(horizontal = 16.dp).padding(bottom = 12.dp).background(Color.White, rounded),
            singleLine = true, shape = rounded,
            placeholder = { Text("Address or latitude, longitude", fontSize = 14.sp) },
            keyboardOptions = androidx.compose.foundation.text.KeyboardOptions(imeAction = androidx.compose.ui.text.input.ImeAction.Search),
            keyboardActions = androidx.compose.foundation.text.KeyboardActions(onSearch = { locate(false) }),
            trailingIcon = { IconButton({ locate(false) }, enabled = query.isNotBlank()) {
                Icon(Icons.Rounded.Search, "Search")
            } })
        Box(Modifier.weight(1f).fillMaxWidth()) {
            val initial = selected ?: Spot("", 0.0, 0.0)
            var zoom by remember(token, failed) { mutableStateOf<(Double) -> Unit>({}) }
            if (token == null || failed) MapUnavailable(Modifier.matchParentSize()) { failed = false }
            else if (token == MAP_PENDING) LoadingMap(Modifier.matchParentSize())
            else {
                val view = remember(token) {
                    com.mapbox.common.MapboxOptions.accessToken = requireNotNull(token)
                    com.mapbox.maps.MapView(context, MapInitOptions(context, textureView = true,
                        styleUri = Style.MAPBOX_STREETS, cameraOptions = CameraOptions.Builder()
                            .center(Point.fromLngLat(initial.lon, initial.lat))
                            .zoom(if (selected == null) 1.5 else 16.0).build())).apply {
                        scalebar.enabled = false
                        gestures.rotateEnabled = false
                        gestures.pitchEnabled = false
                    }
                }
                AndroidView(factory = { view }, modifier = Modifier.matchParentSize())
                val map = view.mapboxMap
                DisposableEffect(view) {
                    zoom = { map.setCamera(CameraOptions.Builder().zoom((map.cameraState.zoom + it).coerceIn(1.0, 21.0)).build()) }
                    val tap = com.mapbox.maps.plugin.gestures.OnMapClickListener { p ->
                        manual()
                        moveTo(Spot("", p.latitude(), p.longitude()))
                        true
                    }
                    view.gestures.addOnMapClickListener(tap)
                    view.setOnTouchListener { _, e ->
                        when (e.actionMasked) {
                            android.view.MotionEvent.ACTION_DOWN -> manual()
                            android.view.MotionEvent.ACTION_MOVE -> settling()
                        }
                        false
                    }
                    val style = map.subscribeStyleLoaded { ready = true }
                    val change = map.subscribeCameraChanged {
                        if (moving) {
                            settling()
                            val p = map.cameraState.center
                            selected = Spot("", p.latitude(), p.longitude())
                        }
                    }
                    
                    onDispose {
                        style.cancel()
                        change.cancel()
                        
                        view.gestures.removeOnMapClickListener(tap)
                        view.setOnTouchListener(null)
                    }
                }
                LaunchedEffect(view, request) {
                    if (request > 0) target?.let {
                        map.setCamera(CameraOptions.Builder().center(Point.fromLngLat(it.lon, it.lat))
                            .zoom(if (it.title.isBlank()) map.cameraState.zoom else 16.0).build())
                    }
                }
                LaunchedEffect(view, ready) {
                    if (!ready) { delay(20000); failed = !ready }
                }
                if (!ready) LoadingMap(Modifier.matchParentSize())
                if (selected != null) Icon(Icons.Rounded.LocationOn, "Map pin",
                    Modifier.align(Alignment.Center).offset(y = (-20).dp).size(48.dp), tint = Coral)
            }
            if (ready) Column(Modifier.align(Alignment.CenterEnd).padding(12.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                RoundIcon(Icons.Rounded.Add, "Zoom in") { zoom(1.0) }
                RoundIcon(Icons.Rounded.Remove, "Zoom out") { zoom(-1.0) }
            }
        }
        Column(Modifier.fillMaxWidth().background(Color.White).padding(horizontal = 18.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)) {
            val point = selected
            Text(if (point == null) "Choose a location" else java.lang.String.format(java.util.Locale.US,
                "%.6f,  %.6f", point.lat, point.lon), color = Navy, fontWeight = FontWeight.Bold, fontSize = 17.sp)
            Caption(if (moving) "Positioning pin…" else notice)
            OutlinedTextField(label, { label = it.take(60) }, Modifier.fillMaxWidth(), singleLine = true,
                shape = rounded, label = { Text("Pin name") }, placeholder = { Text("My pin") })
            Primary("Save pin", Modifier.fillMaxWidth(), ready && !moving && job == null && point != null && query.isBlank()) {
                point?.let { save(it.copy(title = label.trim().ifBlank { "My pin" })) }
            }
        }
    }
}

@Composable internal fun ReportMap(token:String?,device:FamilyLocation,name:String,height:Int){
    Box(Modifier.fillMaxWidth().height(height.dp).previewClip()){
        MapboxReport(token,device.point,name)
        SharingBadge(true)
    }
}