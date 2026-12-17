package com.findnext.app

import android.os.Build
import android.text.format.DateUtils
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.PhoneAndroid
import androidx.compose.material.icons.rounded.Shield
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.repeatOnLifecycle
import com.google.firebase.firestore.FieldValue
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.GeoPoint
import com.google.firebase.firestore.Source
import com.mapbox.geojson.Point
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await
import java.util.Locale

internal data class FamilyLocation(val uid: String, val device: String, val point: Point, val updatedAt: Long) {
    fun updateLabel(): String = DateUtils.getRelativeTimeSpanString(
        updatedAt, System.currentTimeMillis(), DateUtils.MINUTE_IN_MILLIS
    ).toString()
}

internal data class FamilyLocations(val devices: List<FamilyLocation> = emptyList(), val error: Boolean = false)

private fun FirebaseFirestore.circleLocations(circle: String) =
    collection("findnextCircles").document(circle).collection("locations")

@Composable
internal fun rememberFamilyLocations(db: FirebaseFirestore, circle: String?): FamilyLocations {
    var state by remember(db, circle) { mutableStateOf(FamilyLocations()) }
    DisposableEffect(db, circle) {
        val listener = circle?.let {
            db.circleLocations(it).addSnapshotListener(com.google.firebase.firestore.MetadataChanges.INCLUDE) { snapshot, error ->
                state = if (error != null || snapshot == null || snapshot.metadata.isFromCache) FamilyLocations(error = true) else FamilyLocations(
                    snapshot.documents.mapNotNull { doc ->
                        val coordinate = doc.getGeoPoint("point") ?: return@mapNotNull null
                        val device = doc.getString("device") ?: return@mapNotNull null
                        val time = doc.getTimestamp("updatedAt") ?: return@mapNotNull null
                        FamilyLocation(doc.id, device, Point.fromLngLat(coordinate.longitude, coordinate.latitude),
                            time.toDate().time)
                    }
                )
            }
        }
        onDispose { listener?.remove() }
    }
    return state
}

@Composable
internal fun PublishFamilyLocation(
    db: FirebaseFirestore,
    uid: String?,
    circle: String?,
    sharing: Boolean,
    revoking: Boolean,
    onPermissionLost: () -> Unit,
    onRevoked: () -> Unit,
    onStatus: (String?) -> Unit
) {
    val context = LocalContext.current
    val lifecycle = LocalLifecycleOwner.current.lifecycle
    val permissionLost by rememberUpdatedState(onPermissionLost)
    val revoked by rememberUpdatedState(onRevoked)
    val status by rememberUpdatedState(onStatus)

    LaunchedEffect(db, uid, circle, sharing, revoking, lifecycle) {
        if (uid == null || circle == null || (!sharing && !revoking)) return@LaunchedEffect
        val locationDoc = db.circleLocations(circle).document(uid)
        if (revoking) {
            status("Sharing is paused here. Removal is pending a connection to Family.")
            while (true) {
                try {
                    locationDoc.delete().await()
                    status(null)
                    revoked()
                    break
                } catch (cancelled: CancellationException) {
                    throw cancelled
                } catch (_: Exception) {
                    // Retain the pending stop request for the next attempt.
                }
                status("Sharing is paused here. Removal is pending a connection to Family.")
                delay(60_000)
            }
      …1082 tokens truncated…    var role by rememberSaveable { mutableStateOf(prefs.getString("role", "").orEmpty()) }
    var color by rememberSaveable { mutableIntStateOf(prefs.getInt("pin", 0)) }
    var photo by rememberSaveable { mutableStateOf(prefs.getString("photo", null)) }
    var exit by rememberSaveable { mutableStateOf(false) }
    var sharing by rememberSaveable { mutableStateOf(prefs.getBoolean("familyLocationSharing", false)) }
    var revoking by rememberSaveable { mutableStateOf(prefs.getBoolean("familyLocationRevoking", false)) }
    var sharingStatus by remember { mutableStateOf<String?>(null) }
    var selectedDevice by rememberSaveable { mutableStateOf<String?>(null) }
    val auth = remember { FirebaseAuth.getInstance() }
    val firestore = remember { FirebaseFirestore.getInstance() }
    val user = rememberFirebaseUser(auth)
    var familyRequested by rememberSaveable { mutableStateOf(tab == Tab.Family) }
    var familySessionAttempt by remember { mutableIntStateOf(0) }
    var familySessionError by remember { mutableStateOf<String?>(null) }
    val circle = rememberCircle(firestore, user?.uid)
    val locations = rememberFamilyLocations(firestore, circle.code)
    val mapboxToken = rememberMapboxToken()
    val profile = Profile(name, role, color, photo)
    val selectedLanguage = Languages.firstOrNull { it.code == language } ?: Languages.first()

    LaunchedEffect(context) {
        restorePlaceMonitoring(context)
    }

    fun changeSharing(enabled: Boolean) {
        if (enabled == sharing || (enabled && (circle.code == null || revoking))) return
        sharing = enabled
        revoking = !enabled
        prefs.edit().putBoolean("familyLocationSharing", enabled)
            .putBoolean("familyLocationRevoking", revoking).apply()
    }

    PublishFamilyLocation(firestore, user?.uid, circle.code, sharing, revoking,
        onPermissionLost = { changeSharing(false) },
        onRevoked = {
            revoking = false
            prefs.edit().remove("familyLocationRevoking").apply()
        },
        onStatus = { sharingStatus = it }
    )

    LaunchedEffect(auth, familyRequested, familySessionAttempt) {
        if (!familyRequested || auth.currentUser != null) return@LaunchedEffect
        familySessionError = null
        try {
            auth.signInAnonymously().await()
        } catch (cancelled: CancellationException) {
            throw cancelled
        } catch (error: Exception) {
            familySessionError = if ((error as? FirebaseAuthException)?.errorCode == "ERROR_OPERATION_NOT_ALLOWED") {
                "Family circles are currently unavailable."
        }
    }
}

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
plugins {
    id("com.google.gms.google-services")
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    id("org.jetbrains.kotlin.plugin.compose")
}
android {
    namespace = "com.findnext.app"
    compileSdk = 35
    defaultConfig {
        applicationId = "com.neartrack.familygps"
        minSdk = 23
        targetSdk = 35
        versionCode = 3
        versionName = "1.2"
    }
    buildTypes {
        create("phone") {
            initWith(getByName("debug"))
            isDebuggable = false
            isMinifyEnabled = true
            isShrinkResources = true
            ndk { abiFilters += "arm64-v8a" }
