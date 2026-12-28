package com.findnext.app

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import android.Manifest
import android.os.Build
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import kotlinx.coroutines.delay

@OptIn(ExperimentalLayoutApi::class)
@Composable
internal fun SharingControls(uid: String?, circle: String?, revoking: Boolean, status: String?,
                             includeNumber: Boolean, onStart: () -> Unit, onStop: () -> Unit) {
    val context = LocalContext.current
    val active by LiveSharing.session.collectAsState()
    val session = active
    var duration by rememberSaveable { mutableIntStateOf(15) }
    var interval by rememberSaveable { mutableIntStateOf(30) }
    var withNumber by rememberSaveable { mutableStateOf(includeNumber) }
    var number by rememberSaveable { mutableStateOf("") }
    var warning by rememberSaveable { mutableStateOf("") }
    fun begin() {
        if (uid == null || circle == null || revoking) return
        if (locationAccuracy(context) == Accuracy.None) {
            warning = "Location permission is required to share."
            return
        }
        if (!androidx.core.app.NotificationManagerCompat.from(context).areNotificationsEnabled()) {
            warning = "Enable NearTrack notifications to keep the Stop control visible."
            return
        }
        warning = ""
        LiveSharing.start(context, LiveSession(uid, circle, interval, duration, number.takeIf { withNumber }))
        if (LiveSharing.session.value != null) {
            number = ""
            withNumber = false
            onStart()
        }
    }
    val permissions = rememberLauncherForActivityResult(ActivityResultContracts.RequestMultiplePermissions()) { begin() }
    if (session == null) {
        Heading("Share for")
        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            listOf(15 to "15 min", 60 to "1 hour", 480 to "8 hours").forEach { (min, label) ->
                FilterChip(duration == min, { duration = min }, { Text(label) })
            }
        }
        Heading("Update every")
        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            listOf(15, 30, 60).forEach { seconds ->
                FilterChip(interval == seconds, { interval = seconds }, { Text("$seconds sec") })
            }
        }
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text("Include my number", Modifier.weight(1f), color = Navy)
            Switch(withNumber, { withNumber = it })
        }
        if (withNumber) {
            OutlinedTextField(number, { number = it.filter { c -> c == '+' || c in '0'..'9' }.take(16) },
                Modifier.fillMaxWidth(), singleLine = true, label = { Text("My number with country code") },
                placeholder = { Text("+923001234567") }, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone))
            Note("Everyone in your circle can see this number and find your live location by it. Numbers are not verified.")
        }
        Note("NearTrack sends your location and phone model to your circle even when you switch apps. Stop anytime from the notification. Timing depends on GPS and connectivity.")
        if (warning.isNotBlank()) Note(warning)
        Action("Start live sharing", enabled = !revoking && uid != null && circle != null &&
            (!withNumber || number.matches(Regex("[+][1-9][0-9]{7,14}")))) {
            val required = buildList {
                if (locationAccuracy(context) == Accuracy.None) {
                    add(Manifest.permission.ACCESS_COARSE_LOCATION)
                    add(Manifest.permission.ACCESS_FINE_LOCATION)
                }
                if (Build.VERSION.SDK_INT >= 33 && !androidx.core.app.NotificationManagerCompat.from(context).areNotificationsEnabled())
                    add(Manifest.permission.POST_NOTIFICATIONS)
            }
            if (required.isEmpty()) begin() else permissions.launch(required.toTypedArray())
        }
    } else {
        var remaining by remember(session) { mutableLongStateOf(session.remaining()) }
        LaunchedEffect(session) {
            while (remaining > 0) { delay(1000); remaining = session.remaining() }
        }
        Tile("Live location on", "${(remaining + 59_999) / 60_000} min left · Every ${session.interval}s",
            Icons.Outlined.LocationOn, active = true)
        session.number?.let { Note("Your circle can see $it during this session.") }
        Action("Turn Off Location Sharing",outline=true,click=onStop)
    }
    if (revoking) Note("Sharing stopped. Waiting to delete the last report. Access expires within two minutes.")
    else status?.let { Note(it) }
}
