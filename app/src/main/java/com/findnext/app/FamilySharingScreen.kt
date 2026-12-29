package com.findnext.app

import android.content.Intent
import android.net.Uri
import androidx.compose.ui.draw.clip
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog

internal enum class SharingRole { ADMIN, MEMBER, UNCONNECTED, LOADING, CLOSING }
internal fun sharingRole(uid: String?, circle: CircleState): SharingRole = when {
    circle.closing -> SharingRole.CLOSING
    uid == null -> SharingRole.UNCONNECTED
    !circle.loaded || (circle.code != null && circle.ownerUid == null) -> SharingRole.LOADING
    circle.code == null -> SharingRole.UNCONNECTED
    uid == circle.ownerUid -> SharingRole.ADMIN
    else -> SharingRole.MEMBER
}
internal fun SharingRole.canStart() = this == SharingRole.ADMIN || this == SharingRole.MEMBER

private val SharingInk = Color(0xFF142B49)
private val SharingBlue = Color(0xFF2168C7)
private val SharingMuted = Color(0xFF61758D)
private val SharingPale = Color(0xFFE4F0FF)

internal fun SharingRole.badge() = when (this) {
    SharingRole.ADMIN -> "Admin"
    SharingRole.MEMBER -> "Member"
    SharingRole.CLOSING -> "Closing"
    SharingRole.LOADING -> "Loading"
    SharingRole.UNCONNECTED -> "Guest"
}

@Composable private fun ShareTitle(value: String, size: Int = 16) {
    Text(value, color = SharingInk, fontWeight = FontWeight.Bold, fontSize = size.sp, lineHeight = (size+4).sp)
}
@Composable private fun ShareDetail(value: String, color: Color = SharingMuted, size: Int = 13) {
    Text(value, color = color, fontSize = size.sp, lineHeight = (size+5).sp)
}
@Composable private fun ShareCard(height: Int, tint: Boolean = false, click: (() -> Unit)? = null,
    content: @Composable RowScope.() -> Unit) {
    val shape = RoundedCornerShape(20.dp)
    Row(Modifier.fillMaxWidth().heightIn(min = height.dp).clip(shape)
        .background(if (tint) SharingPale else Color.White)
        .then(if (tint) Modifier else Modifier.border(1.dp, Color(0xFFDCE8F5), shape))
        .then(if (click == null) Modifier else Modifier.clickable(onClick = click))
        .padding(horizontal = 14.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp),
        content = content)
}
@Composable private fun ShareGlyph(id: Int, width: Int) {
    Box(Modifier.size(width.dp).background(SharingPale, RoundedCornerShape(14.dp)),
        contentAlignment = Alignment.Center) {
        Image(androidx.compose.ui.res.painterResource(id), null, Modifier.size((width / 2).dp))
    }
}

@Composable internal fun FamilySharingScreen(
    profile: Profile, uid: String?, circle: CircleState, family: String, reports: Set<String>,
    status: String?, revoking: Boolean, tracker: Boolean = false,
    back: () -> Unit, openFamily: () -> Unit, stop: () -> Unit
) {
    val context = LocalContext.current
    val role = sharingRole(uid, circle)
    val session by LiveSharing.session.collectAsState()
    val current = session
    val active = current != null
    val live = active && current?.uid == uid && current?.circle == circle.code
    var setup by rememberSaveable(uid, circle.code) { mutableStateOf(tracker) }
    var roster by rememberSaveable(uid, circle.code) { mutableStateOf(false) }
    var join by rememberSaveable { mutableStateOf(false) }
    val admin = role == SharingRole.ADMIN
    val canStart = role.canStart() && !revoking && !active
    fun toggle() {
        when {
            active -> stop()
            canStart -> setup = true
            role == SharingRole.UNCONNECTED -> join = true
        }
    }
    if (join && role == SharingRole.UNCONNECTED) {
        AlertDialog(onDismissRequest = { join = false }, title = { Text("Connect your family") },
            text = { Text("Join or create a private circle before sharing your location.") },
            confirmButton = { TextButton({ join = false; openFamily() }) { Text("Open Family") } },
            dismissButton = { TextButton({ join = false }) { Text("Cancel") } })
    }
    if (setup && canStart) Dialog(onDismissRequest = { setup = false }) {
        Surface(shape = RoundedCornerShape(22.dp), color = Color.White) {
            Column(Modifier.fillMaxWidth().verticalScroll(rememberScrollState()).padding(18.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)) {
                ShareTitle("Share with $family")
                SharingControls(uid, circle.code, revoking, status, tracker, { setup = false }, stop)
                TextButton({ setup = false }) { Text("Cancel") }
            }
        }
    }
    if (roster && role.canStart()) AlertDialog(onDismissRequest = { roster = false },
        title = { Text(family) },
        text = {
            Column(Modifier.verticalScroll(rememberScrollState()), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text(if (admin) "You manage this circle. Members control their own location sharing."
                    else "These circle members can see your location when you share.")
                circle.members.forEach { member ->
                    val person = member.name + if (member.uid == uid) " (You)" else ""
                    val label = if (member.uid == circle.ownerUid) "Admin" else "Member"
                    Column {
                        Text(person, fontWeight = FontWeight.Bold)
                        Text(when {
                            !admin -> label
                            member.uid == uid -> if (live) "Admin · Sharing on" else "Admin · Sharing off"
                            member.uid in reports -> "Current location available"
                            else -> "No current location report"
                        }, color = SharingMuted, fontSize = 13.sp)
                        if (admin && member.uid != uid && member.uid !in reports) {
                            TextButton({
                                val message = "Hi ${member.name}, would you like to share your location with $family? " +
                                    "In NearTrack, open Map > Settings > Location Sharing and choose how long to share."
                                val send = Intent(Intent.ACTION_SEND).setType("text/plain")
                                    .putExtra(Intent.EXTRA_TEXT, message)
                                try { context.startActivity(Intent.createChooser(send, "Request sharing from ${member.name}")) }
                                catch (_: android.content.ActivityNotFoundException) {
                                    android.widget.Toast.makeText(context, "No messaging app available.", android.widget.Toast.LENGTH_SHORT).show()
                                }
                            }) { Text("Request sharing") }
                        }
                    }
                }
                if (circle.members.isEmpty()) Text("Member list unavailable.")
            }
        }, confirmButton = { TextButton({ roster = false }) { Text("Done") } })
    val others = circle.members.filter { it.uid != uid }
    val available = others.filter { it.uid in reports }
    val enabled = active || canStart || (!revoking && role == SharingRole.UNCONNECTED)
    val access: () -> Unit = { if (role.canStart()) roster = true else if (role == SharingRole.UNCONNECTED) openFamily() }
    BoxWithConstraints(Modifier.fillMaxSize().background(Color(0xFFF1F7FD))) {
        val compact = maxHeight < 765.dp
        Column(Modifier.align(Alignment.TopCenter).widthIn(max = 520.dp).fillMaxWidth()
            .verticalScroll(rememberScrollState()).heightIn(min = maxHeight)
            .padding(horizontal = 20.dp, vertical = if (compact) 12.dp else 18.dp),
            verticalArrangement = Arrangement.spacedBy(if (compact) 12.dp else 16.dp)) {
            Column(verticalArrangement = Arrangement.spacedBy(7.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    IconButton(back, Modifier.size(24.dp)) {
                        Icon(Icons.Outlined.ChevronLeft, "Back", tint = SharingBlue)
                    }
                    ShareTitle("Manage Location Sharing", 21)
                }
                ShareDetail("Control who can see your location.", size = 14)
            }
            ShareCard(if (compact) 78 else 86, tint = true) {
                Box(Modifier.size(56.dp).background(Color(0xFFD5E8FC), CircleShape), contentAlignment = Alignment.Center) {
                    if (profile.photo != null) Portrait(profile)
                    else Text(profile.initial, color = SharingBlue, fontSize = 23.sp, fontWeight = FontWeight.Bold)
                }
                Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    ShareTitle(profile.name + " (You)", 19)
                    val statusColor = if (live) Green else SharingMuted
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        Box(Modifier.size(8.dp).background(statusColor, CircleShape))
                        ShareDetail(when {
                            revoking -> "Stopping sharing"
                            live -> "Sharing location"
                            active -> "Other session active"
                            else -> "Sharing off"
                        }, statusColor)
                    }
                }
                Text(role.badge(), Modifier.align(Alignment.Top).background(Color(0xFFD5E8FC), CircleShape)
                    .padding(horizontal = 12.dp, vertical = 5.dp), color = SharingBlue,
                    fontWeight = FontWeight.Bold, fontSize = 12.sp)
            }
            ShareCard(if (compact) 88 else 96, click = if (enabled) ::toggle else null) {
                ShareGlyph(R.drawable.share_location, 48)
                Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                    ShareTitle("Location Sharing", 17)
                    ShareDetail("Share your live location with your family circle.")
                }
                Switch(active, { toggle() }, enabled = enabled,
                    colors = SwitchDefaults.colors(checkedTrackColor = Color(0xFF347BD3),
                        uncheckedTrackColor = Color(0xFFB8C7D6), uncheckedThumbColor = Color.White,
                        uncheckedBorderColor = Color.Transparent))
            }
            if (active && current != null) {
                var remaining by remember(current) { mutableLongStateOf(current.remaining()) }
                LaunchedEffect(current) {
                    while (remaining > 0) { kotlinx.coroutines.delay(1000); remaining = current.remaining() }
                }
                Note("${(remaining + 59999) / 60000} min left · Every ${current.interval}s" +
                    if (current.number == null) "" else " · Includes your number")
            }
            status?.takeIf { it.isNotBlank() }?.let { Note(it) }
            ShareCard(if (compact) 82 else 88, click = if (role.canStart() || role == SharingRole.UNCONNECTED) access else null) {
                ShareGlyph(R.drawable.share_family, 54)
                Column(Modifier.weight(1f)) {
                    ShareTitle("Share With", 18)
                    ShareDetail(family)
                    ShareDetail(when (role) {
                        SharingRole.UNCONNECTED -> "Join or create a circle"
                        SharingRole.LOADING -> circle.error ?: "Loading circle…"
                        SharingRole.CLOSING -> "Circle is being deleted"
                        else -> "Your private family circle"
                    })
                }
                Icon(Icons.Outlined.ChevronRight, null, tint = SharingBlue)
            }
            ShareCard(if (compact) 112 else 124, click = if (admin) access else null) {
                Column(Modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    if (admin) {
                        ShareTitle("Family sharing status")
                        ShareDetail(when {
                            others.isEmpty() -> "No other members yet"
                            available.isEmpty() -> "No current shared locations"
                            available.size == 1 -> available.first().name + " • Sharing location"
                            else -> "${available.size} of ${others.size} sharing location"
                        }, if (available.isEmpty()) SharingMuted else Green)
                        ShareDetail("View members and request location sharing.", size = 12)
                        Text("View family members  ›", color = SharingBlue, fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
                    } else {
                        ShareTitle("Your sharing permissions")
                        ShareDetail("$family • ${role.badge()}")
                        ShareDetail("You control your own location sharing.", size = 12)
                        Text(if (role == SharingRole.MEMBER) "Your admin cannot turn sharing on for you."
                            else "Only you can turn on your location sharing.",
                            color = SharingBlue, fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
                    }
                }
            }
            ShareCard(if (compact) 90 else 100, tint = true) {
                Image(androidx.compose.ui.res.painterResource(R.drawable.share_privacy), null,
                    Modifier.size(28.dp).align(Alignment.Top))
                Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                    ShareTitle("Your location stays private", 15)
                    ShareDetail("Only your family circle can see it.\nStop sharing at any time.")
                }
            }
            Button(back, Modifier.fillMaxWidth().heightIn(min = 52.dp), shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF347BD3))) {
                Text("Done", fontWeight = FontWeight.Bold, fontSize = 16.sp)
            }
        }
    }
}
