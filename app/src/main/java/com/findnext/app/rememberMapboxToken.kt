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
import com.mapbox.maps.MapView
import com.mapbox.maps.Style
import com.mapbox.maps.plugin.annotation.annotations
import com.mapbox.maps.plugin.annotation.generated.CircleAnnotation
import com.mapbox.maps.plugin.annotation.generated.CircleAnnotationManager
import com.mapbox.maps.plugin.annotation.generated.CircleAnnotationOptions
import com.mapbox.maps.plugin.annotation.generated.createCircleAnnotationManager
import kotlin.coroutines.resume
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlinx.coroutines.tasks.await
import kotlinx.coroutines.withTimeoutOrNull

@Composable
internal fun rememberMapboxToken(): String? {
    val config = remember { FirebaseRemoteConfig.getInstance() }
    val parameter = "mapbox_token"
    fun currentToken() = config.getString(parameter).trim().takeIf { it.startsWith("pk.") && it.length > 3 }

    var token by remember { mutableStateOf(currentToken()) }
    LaunchedEffect(config) {
        try {
            config.fetchAndActivate().await()
            token = currentToken()
        } catch (cancelled: CancellationException) {
            throw cancelled
        } catch (_: Exception) {
            // Keep the last activated token or the offline map.
        }
    }
    return token
}

private enum class Accuracy { None, Approximate, Precise }

private fun locationAccuracy(context: Context): Accuracy = when {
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
internal fun UserLocationMap(token: String?, modifier: Modifier = Modifier) {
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
        if (currentFix != null && accuracy != Accuracy.None) {
            if (token != null) LocationBasemap(token, currentFix, Modifier.matchParentSize())
            else Column(Modifier.align(Alignment.Center).padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Title("Your location")
                val coordinates = "${currentFix.point.latitude()},${currentFix.point.longitude()}"
                Caption(coordinates)
                Caption("Open these coordinates in your maps app.")
                OpenMap("Show on map", "geo:$coordinates?q=$coordinates")
            }
            Box(Modifier.align(Alignment.TopEnd).padding(top = 70.dp, end = 14.dp)) {
                RoundIcon(Icons.Rounded.MyLocation, "Refresh and center on my location") {
                    if (!searching) requestId++
                }
            }
        } else {
            Column(Modifier.align(Alignment.Center).padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally) {
                when {
                    accuracy == Accuracy.None -> {
                        androidx.compose.foundation.Image(androidx.compose.ui.res.painterResource(R.drawable.onboard_map), null, Modifier.fillMaxWidth().heightIn(max = 180.dp))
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

private suspend fun currentLocation(context: Context, accuracy: Accuracy): Location? {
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

private class LocationMarker {
    private var manager: CircleAnnotationManager? = null
    private var marker: CircleAnnotation? = null
    private var lastFix: LocationFix? = null

    fun update(view: MapView, fix: LocationFix) {
        if (fix == lastFix) return
        lastFix = fix
        val annotations = manager ?: view.annotations.createCircleAnnotationManager().also { manager = it }
        val currentMarker = marker
        if (currentMarker == null) {
            marker = annotations.create(
                CircleAnnotationOptions().withPoint(fix.point)
                    .withCircleRadius(9.0).withCircleColor("#2164DB")
                    .withCircleStrokeWidth(3.0).withCircleStrokeColor("#FFFFFF")
            )
        } else {
            currentMarker.point = fix.point
            annotations.update(currentMarker)
            view.mapboxMap.setCamera(fix.camera())
        }
    }
}

@Composable
private fun LocationBasemap(token: String, fix: LocationFix, modifier: Modifier) {
    key(token) {
        val marker = remember { LocationMarker() }
        AndroidView(
            modifier = modifier,
            factory = { context ->
                MapboxOptions.accessToken = token
                MapView(context).apply {
                    mapboxMap.setCamera(fix.camera())
                    mapboxMap.loadStyle(Style.MAPBOX_STREETS)
                }
            },
            update = { marker.update(it, fix) }
        )
    }
}
