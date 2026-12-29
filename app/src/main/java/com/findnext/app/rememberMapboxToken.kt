package com.findnext.app

import android.Manifest
import android.annotation.SuppressLint
import android.content.Context
import android.content.pm.PackageManager
import android.location.Location
import android.location.LocationManager
import android.os.Build
import android.os.CancellationSignal
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.MyLocation
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Surface
import androidx.compose.material3.TextButton
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.core.content.ContextCompat
import androidx.core.location.LocationManagerCompat
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.repeatOnLifecycle
import com.google.firebase.remoteconfig.FirebaseRemoteConfig
import com.mapbox.common.MapboxOptions
import com.mapbox.geojson.Point
import com.mapbox.maps.CameraOptions
import com.mapbox.maps.MapInitOptions
import com.mapbox.maps.MapView
import kotlinx.coroutines.delay
import com.mapbox.maps.plugin.scalebar.scalebar
import com.mapbox.maps.Style
import com.mapbox.maps.plugin.annotation.annotations
import com.mapbox.maps.plugin.annotation.generated.createPolygonAnnotationManager
import com.mapbox.maps.plugin.annotation.generated.PolygonAnnotationOptions
import com.mapbox.maps.plugin.annotation.generated.createCircleAnnotationManager
import com.mapbox.maps.plugin.annotation.generated.CircleAnnotationOptions
import com.mapbox.maps.plugin.gestures.gestures
import kotlin.math.*
import com.mapbox.maps.plugin.annotation.generated.PointAnnotation
import com.mapbox.maps.plugin.annotation.generated.PointAnnotationManager
import com.mapbox.maps.plugin.annotation.generated.PointAnnotationOptions
import com.mapbox.maps.plugin.annotation.generated.createPointAnnotationManager
import kotlin.coroutines.resume
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlinx.coroutines.tasks.await
import kotlinx.coroutines.withTimeoutOrNull

private var mapRetry by mutableIntStateOf(0)

@Composable
internal fun MapUnavailable(modifier: Modifier, retry: () -> Unit = {}) {
    Column(modifier.background(Color(0xFFE4F0FF)), horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center) {
        Text("Mapbox is unavailable", color = Navy)
        TextButton(onClick = { mapRetry++; retry() }) { Text("Retry") }
    }
}

@Composable
internal fun rememberMapboxToken(): String? {
    val config = remember { FirebaseRemoteConfig.getInstance() }
    val parameter = "mapbox_token"
    fun currentToken() = config.getString(parameter).trim().takeIf { it.startsWith("pk.") && it.length > 3 }

    var token by remember { mutableStateOf(currentToken()) }
    var pending by remember { mutableStateOf(token == null) }
    LaunchedEffect(config, mapRetry) {
        pending = token == null
        try {
            // Keep observing activation even if the first network fetch is slow.
            config.fetchAndActivate().await()
            currentToken()?.let { token = it }
        } catch (cancelled: CancellationException) {
            throw cancelled
        } catch (_: Exception) {
            // Keep the last activated Mapbox token.
        } finally {
            pending = false
        }
    }
    LaunchedEffect(pending) {
        if (pending) {
            delay(10000L)
            pending = false
        }
    }
    return if (pending) MAP_PENDING else token
}

internal const val MAP_PENDING = "loading"

@Composable
internal fun LoadingMap(modifier: Modifier) {
    Box(modifier.background(Color(0xFFDEEBF7)), contentAlignment = Alignment.Center) {
        CircularProgressIndicator(Modifier.size(26.dp), strokeWidth = 2.dp)
    }
}

internal enum class Accuracy { None, Approximate, Precise }

internal fun locationAccuracy(context: Context): Accuracy = when {
    ContextCompat.checkSelfPermission(context, Manifest.permission.ACCESS_FINE_LOCATION) ==
        PackageManager.PERMISSION_GRANTED -> Accuracy.Precise
    ContextCompat.checkSelfPermission(context, Manifest.permission.ACCESS_COARSE_LOCATION) ==
        PackageManager.PERMISSION_GRANTED -> Accuracy.Approximate
    else -> Accuracy.None
}

private data class LocationFix(val point: Point, val accuracy: Accuracy, val requestId: Int) {
    fun camera() = CameraOptions.Builder().center(point)
        .zoom(if (accuracy == Accuracy.Precise) 15.0 else 12.0).build()
}

@Composable
internal fun UserLocationMap(token: String?, modifier: Modifier, dashboardProfile:Profile?=null, familyPins:Map<Point,Profile> = emptyMap(), onPerson: ((Point, Boolean) -> Unit)? = null, onFix: (Spot) -> Unit = {}) {
    val context = LocalContext.current
    val lifecycle = LocalLifecycleOwner.current.lifecycle
    var accuracy by remember { mutableStateOf(locationAccuracy(context)) }
    var fix by remember { mutableStateOf<LocationFix?>(null) }
    var requestId by remember { mutableIntStateOf(0) }
    var searching by remember { mutableStateOf(false) }
    var locationUnavailable by remember { mutableStateOf(false) }

    val permissions = rememberLauncherForActivityResult(ActivityResultContracts.RequestMultiplePermissions()) {
        requestId++
    }

    var asked by androidx.compose.runtime.saveable.rememberSaveable { mutableStateOf(false) }
    LaunchedEffect(Unit){
        val prefs=context.getSharedPreferences("findnext",Context.MODE_PRIVATE)
        if(dashboardProfile!=null && !asked && accuracy==Accuracy.None && !prefs.getBoolean("askedOnMap",false)){
            prefs.edit().putBoolean("askedOnMap",true).apply()
            asked=true
            permissions.launch(arrayOf(Manifest.permission.ACCESS_FINE_LOCATION,Manifest.permission.ACCESS_COARSE_LOCATION))
        }
    }
    LaunchedEffect(lifecycle, requestId) {
        var lastCompletedAccuracy: Accuracy? = null
        lifecycle.repeatOnLifecycle(Lifecycle.State.RESUMED) {
            val current = locationAccuracy(context)
            if (current != accuracy) fix = null
            accuracy = current
            if (current == Accuracy.None) {
                lastCompletedAccuracy = null
                return@repeatOnLifecycle
            }
            if (current == lastCompletedAccuracy) return@repeatOnLifecycle

            searching = true
            locationUnavailable = false
            try {
                val location = currentLocation(context, current)
                if (location != null) {
                    fix = LocationFix(Point.fromLngLat(location.longitude, location.latitude), current, requestId)
                }
                locationUnavailable = location == null
                lastCompletedAccuracy = current
            } finally {
                searching = false
            }
        }
    }

    Box(modifier) {
        val currentFix = fix
        val onMarker: ((Point) -> Unit)? = onPerson?.let { select ->
            { point -> select(point, point == currentFix?.point) }
        }
        val first = familyPins.keys.firstOrNull()
        var initialWait by remember { mutableStateOf(true) }
        LaunchedEffect(Unit) {
            delay(3000)
            initialWait = false
        }
        val waitingForFix = initialWait && currentFix == null && accuracy != Accuracy.None && !locationUnavailable
        val showMap = currentFix != null || (dashboardProfile != null && (!waitingForFix || first != null))
        if (showMap) {
            when (token) {
                MAP_PENDING -> LoadingMap(Modifier.matchParentSize())
                null -> MapUnavailable(Modifier.matchParentSize())
                else -> LocationBasemap(token, currentFix, Modifier.matchParentSize(), familyPins,
                    ownLabel = dashboardProfile?.name ?: "You", onMarker = onMarker)
            }
        }
        if (currentFix != null && accuracy != Accuracy.None) {
            val spot = Spot("My location", currentFix.point.latitude(), currentFix.point.longitude())
            LaunchedEffect(spot) { onFix(spot) }
            Box(Modifier.align(Alignment.BottomEnd).padding(bottom = 24.dp, end = 10.dp)) {
                RoundIcon(Icons.Rounded.MyLocation, "Refresh and center on my location") {
                    if (!searching) requestId++
                }
            }
        } else {
            Column(Modifier.align(Alignment.BottomCenter).padding(14.dp).background(androidx.compose.ui.graphics.Color.White,CardShape).padding(8.dp),
                horizontalAlignment = Alignment.CenterHorizontally) {
                when {
                    accuracy == Accuracy.None -> {
                        Caption("Allow location to show yourself on the map.")
                        TextButton(onClick = {
                            permissions.launch(arrayOf(
                                Manifest.permission.ACCESS_FINE_LOCATION,
                                Manifest.permission.ACCESS_COARSE_LOCATION
                            ))
                        }) { Text("Show my location") }
                    }
                    locationUnavailable -> {
                        Caption("Couldn't find your location. Check that Location is turned on.")
                        TextButton(onClick = { requestId++ }) { Text("Try again") }
                    }
                    else -> {
                        CircularProgressIndicator(Modifier.size(28.dp), strokeWidth = 2.dp)
                        Spacer(Modifier.height(8.dp))
                        Caption("Finding your location…")
                    }
                }
            }
        }
        if (currentFix != null && (searching || locationUnavailable || accuracy == Accuracy.Approximate)) {
            Surface(Modifier.align(Alignment.BottomCenter).padding(bottom = 28.dp),
                shape = CircleShape, color = Color.White) {
                val status = when {
                    searching -> "Refreshing location…"
                    locationUnavailable -> "Showing your last location"
                    else -> "Approximate location"
                }
                Caption(status, Modifier.padding(horizontal = 10.dp, vertical = 4.dp))
            }
        }
    }
}

internal suspend fun preciseFix(context: Context) = currentLocation(context, Accuracy.Precise)

internal suspend fun currentLocation(context: Context, accuracy: Accuracy): Location? {
    val manager = context.getSystemService(LocationManager::class.java)
    val providers = buildList {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) add(LocationManager.FUSED_PROVIDER)
        add(LocationManager.NETWORK_PROVIDER)
        if (accuracy == Accuracy.Precise) add(LocationManager.GPS_PROVIDER)
    }
    for (provider in providers) {
        if (!manager.isProviderEnabled(provider)) continue
        val limit = if (provider == LocationManager.GPS_PROVIDER) 25_000L else 10_000L
        val result = withTimeoutOrNull(limit) { requestLocation(context, manager, provider) }
        if (result != null) return result
    }
    return null
}

@SuppressLint("MissingPermission")
private suspend fun requestLocation(
    context: Context, manager: LocationManager, provider: String
): Location? = suspendCancellableCoroutine { continuation ->
    val signal = CancellationSignal()
    continuation.invokeOnCancellation { signal.cancel() }
    try {
        LocationManagerCompat.getCurrentLocation(manager, provider, signal, ContextCompat.getMainExecutor(context)) {
            continuation.resume(it)
        }
    } catch (_: SecurityException) {
        continuation.resume(null)
    } catch (_: IllegalArgumentException) {
        continuation.resume(null)
    }
}

@Composable
internal fun AreaMap(token: String?, spot: Spot, radius: Int, select: (Spot) -> Unit) {
    when (token) {
        null -> MapUnavailable(Modifier.fillMaxSize())
        MAP_PENDING -> LoadingMap(Modifier.fillMaxSize())
        else -> LocationBasemap(token, null, Modifier.fillMaxSize(), emptyMap(),
            previewCenter = Point.fromLngLat(spot.lon, spot.lat), radius = radius, select = select)
    }
}

// Close a geodesic ring around the chosen center. Keep adjacent longitudes continuous.
private fun areaRing(center: Point, meters: Int): List<Point> {
    val lat = Math.toRadians(center.latitude())
    val distance = meters / 6371008.8
    val points = (0 until 96).map { i ->
        val bearing = i * PI / 48
        val y = asin((sin(lat) * cos(distance) + cos(lat) * sin(distance) * cos(bearing)).coerceIn(-1.0, 1.0))
        val x = atan2(sin(bearing) * sin(distance) * cos(lat), cos(distance) - sin(lat) * sin(y))
        Point.fromLngLat(center.longitude() + Math.toDegrees(x), Math.toDegrees(y))
    }
    return points + points.first()
}

@Composable
private fun LocationBasemap(token:String, fix:LocationFix?, modifier:Modifier, pins:Map<Point,Profile>, previewCenter:Point?=null, ownLabel:String="You", onMarker: ((Point) -> Unit)? = null,
    radius: Int? = null, select: ((Spot) -> Unit)? = null) {
    val handleMarker by rememberUpdatedState(onMarker)
    key(token) {

        val context=LocalContext.current
        val points = (pins.keys.toList() + listOfNotNull(fix?.point)).distinct()
        val startCamera = fix?.camera() ?: CameraOptions.Builder()
            .center(previewCenter ?: points.firstOrNull() ?: Point.fromLngLat(0.0,20.0))
            .zoom(if (previewCenter != null || points.isNotEmpty()) 14.0 else 2.0).build()
        var ready by remember { mutableStateOf(false) }
        var failed by remember { mutableStateOf(false) }
        if (failed) {
            MapUnavailable(modifier) { failed = false }
        } else {
            val manager = remember { arrayOfNulls<PointAnnotationManager>(1) }
            val view=remember {
                MapboxOptions.accessToken=token
                MapView(context, MapInitOptions(context, cameraOptions = startCamera,
                    textureView = true, styleUri = Style.MAPBOX_STREETS)).apply {
                    scalebar.enabled=false
                    setOnTouchListener { v, e ->
                        v.parent?.requestDisallowInterceptTouchEvent(e.actionMasked!=android.view.MotionEvent.ACTION_UP && e.actionMasked!=android.view.MotionEvent.ACTION_CANCEL)
                        false
                    }
                }
            }
            DisposableEffect(view) {
                var styled = false
                val style = view.mapboxMap.subscribeStyleLoaded { styled = true }
                val frame = view.mapboxMap.subscribeRenderFrameFinished {
                    if (styled && !ready) ready = true
                }
                val loaded = view.mapboxMap.subscribeMapLoaded { ready = true }
                onDispose {
                    style.cancel()
                    frame.cancel()
                    loaded.cancel()
                }
            }
            LaunchedEffect(view, ready) {
                if (!ready) {
                    delay(20000)
                    failed = !ready
                }
            }
            val pad = with(androidx.compose.ui.platform.LocalDensity.current) { 42.dp.toPx().toDouble() }
            var recenter by remember { mutableIntStateOf(0) }
            Box(modifier) {
                AndroidView(factory={view},modifier=Modifier.matchParentSize())
                if (!ready) LoadingMap(Modifier.matchParentSize())
                if (previewCenter == null && pins.isNotEmpty() && fix == null) {
                    Box(Modifier.align(Alignment.BottomEnd).padding(end=10.dp,bottom=24.dp)) {
                        RoundIcon(Icons.Rounded.MyLocation, "Center on shared location") { recenter++ }
                    }
                }
            }
            if (radius != null && previewCenter != null) {
                val onSelect by rememberUpdatedState(select)
                DisposableEffect(view) {
                    view.gestures.rotateEnabled = false
                    view.gestures.pitchEnabled = false
                    val tap = com.mapbox.maps.plugin.gestures.OnMapClickListener { point ->
                        onSelect?.invoke(Spot("", point.latitude(), point.longitude()))
                        true
                    }
                    view.gestures.addOnMapClickListener(tap)
                    onDispose { view.gestures.removeOnMapClickListener(tap) }
                }
                if (ready) {
                    val polygons = remember(view) { view.annotations.createPolygonAnnotationManager() }
                    val dots = remember(view) { view.annotations.createCircleAnnotationManager() }
                    LaunchedEffect(view, previewCenter, radius) {
                        polygons.deleteAll()
                        dots.deleteAll()
                        polygons.create(PolygonAnnotationOptions().withPoints(listOf(areaRing(previewCenter, radius)))
                            .withFillColor("#1375DE").withFillOpacity(0.28).withFillOutlineColor("#095BBC"))
                        dots.create(CircleAnnotationOptions().withPoint(previewCenter).withCircleColor("#096BCD")
                            .withCircleRadius(8.0).withCircleStrokeWidth(3.0).withCircleStrokeColor("#FFFFFF"))
                        val inset = view.height * .14
                        val camera = view.mapboxMap.cameraForCoordinates(areaRing(previewCenter, maxOf(350, radius)),
                            com.mapbox.maps.EdgeInsets(inset, inset, inset, inset), 0.0, 0.0)
                        view.mapboxMap.setCamera(camera)
                    }
                }
            }
            LaunchedEffect(view,fix,previewCenter,points,recenter) {
                if (radius != null) return@LaunchedEffect
                if (view.width == 0 || view.height == 0) {
                    while (view.width == 0 || view.height == 0) withFrameNanos { }
                }
                val camera = if (points.size > 1) {
                    view.mapboxMap.cameraForCoordinates(points,com.mapbox.maps.EdgeInsets(pad,pad,pad,pad),0.0,0.0)
                } else startCamera
                view.mapboxMap.setCamera(camera)
            }
            LaunchedEffect(view,fix,pins,ownLabel) {
                val layer=manager[0] ?: view.annotations.createPointAnnotationManager().also {
                    manager[0]=it
                    it.iconAllowOverlap=true
                    it.iconIgnorePlacement=true
                    it.addClickListener { marker ->
                        val handler = handleMarker
                        if (handler != null) handler(marker.point)
                        else marker.getData()?.asString?.let { label ->
                            android.widget.Toast.makeText(context,label,android.widget.Toast.LENGTH_SHORT).show()
                        }
                        true
                    }
                }
                layer.deleteAll()
                fun add(point:Point,label:String) {
                    layer.create(PointAnnotationOptions().withPoint(point).withIconImage(memberMarker(context,label))
                        .withData(com.google.gson.JsonPrimitive(label)))
                }
                fix?.let { add(it.point,ownLabel) }
                pins.forEach { (point,person)->add(point,person.name) }
            }
        }
    }
}

@Composable
internal fun MapboxReport(token:String?, point:Point, name:String) {
    if (token == null) MapUnavailable(Modifier.fillMaxSize())
    else if (token == MAP_PENDING) LoadingMap(Modifier.fillMaxSize())
    else LocationBasemap(token,null,Modifier.fillMaxSize(),mapOf(point to Profile(name,"",0,null)))
}
@Composable
internal fun ProfileMapPreview() {
    val context = LocalContext.current
    val configured = remember {
        com.google.firebase.FirebaseApp.getApps(context).any {
            it.name == com.google.firebase.FirebaseApp.DEFAULT_APP_NAME
        }
    }
    val token = if (configured) rememberMapboxToken() else null
    val sample = remember { Point.fromLngLat(73.0551, 33.7294) }
    var center by remember { mutableStateOf<Point?>(null) }
    LaunchedEffect(context) {
        val accuracy = locationAccuracy(context)
        val location = if (accuracy == Accuracy.None) null else withTimeoutOrNull(2500L) {
            currentLocation(context, accuracy)
        }
        center = location?.let { Point.fromLngLat(it.longitude, it.latitude) } ?: sample
    }
    val target = center
    when {
        target == null || token == MAP_PENDING -> Box(Modifier.fillMaxSize().background(Color(0xFFDEEBF7)))
        token != null -> LocationBasemap(token, null, Modifier.fillMaxSize(), emptyMap(), previewCenter = target)
        else -> MapUnavailable(Modifier.fillMaxSize())
    }
}

private fun memberMarker(context:Context, label:String): android.graphics.Bitmap {
    val scale=context.resources.displayMetrics.density
    val paint=android.graphics.Paint(android.graphics.Paint.ANTI_ALIAS_FLAG).apply {
        textAlign=android.graphics.Paint.Align.CENTER
        typeface=android.graphics.Typeface.DEFAULT_BOLD
        textSize=12f
    }
    val lines=label.replace('\n',' ').trim()
    val display=android.text.TextUtils.ellipsize(lines,android.text.TextPaint(paint),120f,android.text.TextUtils.TruncateAt.END).toString()
    val width=(paint.measureText(display)+28f).coerceIn(84f,152f)
    val bitmap=android.graphics.Bitmap.createBitmap((width*scale).toInt(),(112*scale).toInt(),android.graphics.Bitmap.Config.ARGB_8888)
    bitmap.density=context.resources.displayMetrics.densityDpi
    val canvas=android.graphics.Canvas(bitmap)
    canvas.scale(scale,scale)
    val x=width/2
    paint.color=0x352168C7
    canvas.drawCircle(x,56f,34f,paint)
    paint.color=android.graphics.Color.WHITE
    canvas.drawCircle(x,56f,21f,paint)
    paint.color=0xFF2168C7.toInt()
    canvas.drawCircle(x,56f,18f,paint)
    paint.color=0xFF142B49.toInt()
    canvas.drawRoundRect(1f,81f,width-1f,108f,14f,14f,paint)
    paint.color=android.graphics.Color.WHITE
    canvas.drawText(display,x,99f,paint)
    paint.textSize=18f
    canvas.drawText(lines.take(1).uppercase(),x,62f,paint)
    return bitmap
}
