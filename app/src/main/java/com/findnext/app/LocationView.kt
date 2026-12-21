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
import androidx.compose.ui.viewinterop.AndroidView
import androidx.lifecycle.compose.LifecycleResumeEffect
import org.osmdroid.config.Configuration
import org.osmdroid.tileprovider.tilesource.TileSourceFactory
import org.osmdroid.util.GeoPoint
import org.osmdroid.views.MapView
import org.osmdroid.events.MapEventsReceiver
import org.osmdroid.views.overlay.MapEventsOverlay
import org.osmdroid.views.CustomZoomButtonsController
import java.io.File
import android.location.Geocoder

internal data class Spot(val title: String, val lat: Double, val lon: Double)
internal fun Pin.spot() = Spot(name, lat, lon)

@Composable internal fun StreetMap(spot: Spot, picker: Boolean = false, ready: (MapView) -> Unit = {}) {
    val context = LocalContext.current
    val map = remember(context) {
        Configuration.getInstance().apply {
            userAgentValue = "FindNext/1.2 (${context.packageName})"
            osmdroidBasePath = File(context.cacheDir, "atlas")
            osmdroidTileCache = File(osmdroidBasePath, "tiles")
            expirationExtendedDuration = 604800000L
        }
        MapView(context).apply {
            setTileSource(TileSourceFactory.MAPNIK)
            setMultiTouchControls(picker)
            zoomController.setVisibility(CustomZoomButtonsController.Visibility.NEVER)
            controller.setZoom(if (picker && spot.title.isBlank()) 3.0 else 16.0)
            controller.setCenter(GeoPoint(spot.lat, spot.lon))
            if (picker) {
                val camera = controller
                overlays.add(MapEventsOverlay(object : MapEventsReceiver {
                    override fun singleTapConfirmedHelper(p: GeoPoint): Boolean {
                        camera.setCenter(p)
                        return true
                    }
                    override fun longPressHelper(p: GeoPoint) = singleTapConfirmedHelper(p)
                }))
            } else setOnTouchListener { _, _ -> true }
        }
    }
    LifecycleResumeEffect(map) {
        map.onResume()
        onPauseOrDispose { map.onPause() }
    }
    DisposableEffect(map) { onDispose { map.onDetach() } }
    LaunchedEffect(spot, picker) {
        if (!picker) map.controller.setCenter(GeoPoint(spot.lat, spot.lon))
    }
    Box(Modifier.fillMaxSize()) {
        AndroidView(factory = { map.also(ready) }, modifier = Modifier.matchParentSize())
        Icon(Icons.Rounded.LocationOn, "Map pin",
            Modifier.align(Alignment.Center).offset(y = if (picker) (-21).dp else (-45).dp).size(44.dp), tint = Coral)
        if (!picker) Surface(Modifier.align(Alignment.Center).fillMaxWidth(.76f),
            shape = CardShape, color = Color.White, shadowElevation = 4.dp) {
            Text(spot.title, Modifier.padding(10.dp), textAlign = TextAlign.Center,
                color = Navy, fontWeight = FontWeight.Bold, maxLines = 2)
        }
        Text("© OpenStreetMap contributors", Modifier.align(Alignment.BottomEnd)
            .background(Color.White).clickable {
                context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("https://www.openstreetmap.org/copyright")))
            }.padding(4.dp), fontSize = 11.sp, color = Navy)
    }
}

@Suppress("DEPRECATION")
internal suspend fun searchSpot(context: Context, input: String): Spot? = withContext(Dispatchers.IO) {
    parsePin("Pin", input, 250)?.let { return@withContext it.spot().copy(title = input) }
    runCatching {
        Geocoder(context).getFromLocationName(input.trim(), 1)?.firstOrNull()?.let {
            Spot(it.featureName ?: input.trim(), it.latitude, it.longitude)
        }
    }.getOrNull()
}

@Composable internal fun PinPicker(start: Spot?, close: () -> Unit, save: (Spot) -> Unit) {
    val context = LocalContext.current
    var query by rememberSaveable { mutableStateOf("") }
    var label by rememberSaveable { mutableStateOf("") }
    var notice by remember { mutableStateOf("Tap or drag the map to position the pin.") }
    var map by remember { mutableStateOf<MapView?>(null) }
    var working by remember { mutableStateOf(false) }
    val scope = rememberCoroutineScope()
    fun locate(current: Boolean) {
        working = true
        notice = if (current) "Finding your location…" else "Searching…"
        scope.launch {
            val spot = if (current) {
                val fix = runCatching { preciseFix(context) }.getOrNull()
                fix?.let { Spot("My location", it.latitude, it.longitude) }
            } else searchSpot(context, query)
            working = false
            if (spot == null) notice = "No result. Try coordinates or move the map."
            else {
                map?.controller?.apply { setZoom(16.0); setCenter(GeoPoint(spot.lat, spot.lon)) }
                label = spot.title.take(60)
                notice = "Confirm the pin position and name."
            }
        }
    }
    val permission = rememberLauncherForActivityResult(ActivityResultContracts.RequestMultiplePermissions()) {
        if (it.values.any { allowed -> allowed }) locate(true) else notice = "Location access off. Move the map manually."
    }
    BackHandler(onBack = close)
    Column(Modifier.fillMaxSize().safeDrawingPadding().imePadding().padding(12.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            TextButton(close) { Text("Back") }
            Title("Pin location")
            Spacer(Modifier.weight(1f))
            IconButton({ permission.launch(arrayOf(android.Manifest.permission.ACCESS_FINE_LOCATION,
                android.Manifest.permission.ACCESS_COARSE_LOCATION)) }, enabled = !working) {
                Icon(Icons.Rounded.MyLocation, "Find my location")
            }
        }
        val keyboard = androidx.compose.ui.platform.LocalSoftwareKeyboardController.current
        OutlinedTextField(query, { query = it }, Modifier.fillMaxWidth(), singleLine = true,
            label = { Text("Address or latitude, longitude") },
            trailingIcon = { IconButton({ keyboard?.hide(); locate(false) }, enabled = !working && query.isNotBlank()) {
                Icon(Icons.Rounded.Search, "Search")
            } })
        Box(Modifier.weight(1f)) {
            StreetMap(start ?: Spot("", 20.0, 0.0), true) { map = it }
            Column(Modifier.align(Alignment.TopEnd).padding(8.dp)) {
                RoundIcon(Icons.Rounded.Add, "Zoom in") { map?.controller?.zoomIn() }
                RoundIcon(Icons.Rounded.Remove, "Zoom out") { map?.controller?.zoomOut() }
            }
        }
        Caption(notice)
        OutlinedTextField(label, { label = it.take(60) }, Modifier.fillMaxWidth(), singleLine = true,
            label = { Text("Pin name") })
        Primary("Save pin", Modifier.fillMaxWidth(), !working && map != null && label.isNotBlank()) {
            map?.mapCenter?.let { save(Spot(label.trim(), it.latitude, it.longitude)) }
        }
    }
}