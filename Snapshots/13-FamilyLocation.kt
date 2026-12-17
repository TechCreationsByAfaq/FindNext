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

internal data class FamilyLocation(val uid: String, val device: String, val point: Point, val updatedAt: Long, val number: String? = null, val expiresAt: Long = 0) {
    fun updateLabel(): String = DateUtils.getRelativeTimeSpanString(
        updatedAt, System.currentTimeMillis(), DateUtils.MINUTE_IN_MILLIS
    ).toString()
}

internal data class FamilyLocations(val devices: List<FamilyLocation> = emptyList(), val error: Boolean = false)

private fun FirebaseFirestore.circleLocations(circle: String) =
    collection("findnextCircles").document(circle).collection("locations")

private val refreshRequests = kotlinx.coroutines.flow.MutableStateFlow(0L)


w: file:///E:/Apps/FindNext-Location-Android/FindNext/app/src/main/java/com/findnext/app/MapboxMap.kt:328:70 'fun 
cameraForCoordinates(coordinates: List<Point>, coordinatesPadding: EdgeInsets?, bearing: Double?, pitch: Double?): 
CameraOptions' is deprecated. Deprecated.


