package com.findnext.app

import android.content.Intent
import android.net.Uri
import android.os.Build
import android.provider.Settings
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.ChevronLeft
import androidx.compose.material.icons.outlined.ChevronRight
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser

private val CompactSettings = staticCompositionLocalOf { false }
private val SettingsInk = Color(0xFF142D45)
private val SettingsBlue = Color(0xFF2875C7)
private val SettingsRed = Color(0xFFD64545)

@Composable private fun SectionLabel(title: String) {
    Text(title, Modifier.padding(start = 4.dp, top = if (CompactSettings.current) 4.dp else 10.dp, bottom = 2.dp),
        color = Color(0xFF62768A), fontSize = 10.sp, lineHeight = 13.sp,
        fontWeight = FontWeight.SemiBold)
}

@Composable private fun Preference(icon: Int, title: String, detail: String? = null,
    warning: Boolean = false, open: () -> Unit) {
    val shape = RoundedCornerShape(15.dp)
    Row(Modifier.fillMaxWidth().heightIn(min = if (CompactSettings.current) { if (detail == null) 40.dp else 50.dp } else if (detail == null) 43.dp else 54.dp)
        .background(Color.White, shape).border(1.dp, Color(0xFFDFE7EF), shape)
        .clickable(role = androidx.compose.ui.semantics.Role.Button, onClick = open)
        .padding(horizontal = 10.dp, vertical = if (CompactSettings.current) 4.dp else 5.dp),
        verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(11.dp)) {
        Box(Modifier.size(32.dp).background(if (warning) Color(0xFFFDECEC) else Color(0xFFE4F0FC),
            RoundedCornerShape(10.dp)), contentAlignment = Alignment.Center) {
            Image(painterResource(icon), null, Modifier.size(24.dp))
        }
        Column(Modifier.weight(1f)) {
            Text(title, color = if (warning) SettingsRed else SettingsInk, fontSize = 14.sp,
                lineHeight = 18.sp, fontWeight = FontWeight.SemiBold)
            if (detail != null) Text(detail, color = Color(0xFF667789), fontSize = 11.sp, lineHeight = 16.sp)
        }
        if (!warning) Icon(Icons.Outlined.ChevronRight, null, Modifier.size(20.dp), tint = SettingsBlue)
    }
}

@Composable internal fun NearTrackSettings(
    auth: FirebaseAuth?, user: FirebaseUser?, sharing: Boolean, back: () -> Unit,
    profile: () -> Unit, language: () -> Unit, share: () -> Unit, account: () -> Unit,
    privacy: () -> Unit, send: (String) -> Unit
) {
    val context = LocalContext.current
    val code = context.getSharedPreferences("findnext", 0).getString("language", "en")
    val languageName = Languages.firstOrNull { it.code == code }?.name ?: "English"
    val link = "https://play.google.com/store/apps/details?id=${context.packageName}"
    var dialog by rememberSaveable { mutableStateOf("") }
    fun launch(intent: Intent) {
        try { context.startActivity(intent) }
        catch (_: android.content.ActivityNotFoundException) { dialog = "Unavailable" }
        catch (_: SecurityException) { dialog = "Unavailable" }
    }
    fun permissions() = launch(Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS,
        Uri.parse("package:" + context.packageName)))
    BoxWithConstraints(Modifier.fillMaxSize().background(Color(0xFFF0F6FC)).safeDrawingPadding(),
        contentAlignment = Alignment.TopCenter) {
        val compact = maxHeight < 790.dp
        CompositionLocalProvider(CompactSettings provides compact) {
        Column(Modifier.widthIn(max = 520.dp).fillMaxWidth().verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp, vertical = if (compact) 5.dp else 8.dp),
            verticalArrangement = Arrangement.spacedBy(if (compact) 4.dp else 6.dp)) {
            Row(Modifier.heightIn(min = 42.dp), verticalAlignment = Alignment.CenterVertically) {
                IconButton(back, Modifier.size(24.dp)) {
                    Icon(Icons.Outlined.ChevronLeft, "Back", tint = SettingsBlue)
                }
                Text("Settings", color = SettingsInk, fontSize = 25.sp,
                    lineHeight = 31.sp, fontWeight = FontWeight.Bold)
            }
            SectionLabel("ACCOUNT")
            Preference(R.drawable.pref_profile, "Profile", "Manage your personal information", open = profile)
            Preference(R.drawable.pref_language, "Language", languageName, open = language)
            SectionLabel("PRIVACY & PREFERENCES")
            Preference(R.drawable.pref_location_sharing, "Location Sharing", "Manage your location visibility", open = share)
            Preference(R.drawable.pref_privacy_and_permissions, "Privacy & Permissions", "Manage app permissions") { permissions() }
            Preference(R.drawable.pref_notifications, "Notifications", "Manage alerts and notifications") {
                if (Build.VERSION.SDK_INT >= 26) launch(Intent(Settings.ACTION_APP_NOTIFICATION_SETTINGS)
                    .putExtra(Settings.EXTRA_APP_PACKAGE, context.packageName)) else permissions()
            }
            SectionLabel("SUPPORT & ABOUT")
            Preference(R.drawable.pref_premium, "Premium") { dialog = "Premium" }
            Preference(R.drawable.pref_help_and_support, "Help & Support") { dialog = "Help & Support" }
            Preference(R.drawable.pref_rate_us, "Rate Us") { launch(Intent(Intent.ACTION_VIEW, Uri.parse(link))) }
            Preference(R.drawable.pref_share_app, "Share App") { send("NearTrack\n$link") }
            Preference(R.drawable.pref_privacy_policy, "Privacy Policy", open = privacy)
            Preference(R.drawable.pref_terms_and_conditions, "Terms & Conditions") { dialog = "Terms & Conditions" }
            Spacer(Modifier.height(1.dp))
            Preference(R.drawable.pref_sign_out, if (user == null) "Sign In" else "Sign Out", warning = user != null) {
                if (user == null) account() else dialog = "Sign Out"
            }
        }
    }
    }
    if (dialog.isNotEmpty()) {
        val signOut = dialog == "Sign Out"
        val blocked = signOut && sharing
        val help = dialog == "Help & Support"
        AlertDialog(onDismissRequest = { dialog = "" }, containerColor = Color.White,
            title = { Text(dialog, color = SettingsInk) },
            text = {
                Text(when {
                    blocked -> "Stop location sharing before signing out."
                    signOut && user?.isAnonymous == true -> "This is a guest account. Signing out may permanently remove your access to this family circle. Continue?"
                    signOut -> "Sign out of your NearTrack family account on this device?"
                    help -> "To invite someone, open Family and choose Invite Members. If the map is missing your location, check Privacy & Permissions. For place alerts, check Notifications and background location access."
                    dialog == "Premium" -> "Premium plans are unavailable in this version."
                    dialog == "Terms & Conditions" -> "Terms and conditions have not been published for this version."
                    else -> "This device could not open the requested app."
                })
            },
            confirmButton = {
                TextButton({
                    dialog = ""
                    when {
                        blocked -> share()
                        signOut -> if (auth?.currentUser?.uid == user?.uid && !sharing) auth?.signOut()
                        help -> account()
                    }
                }) { Text(when {
                    blocked -> "Location Sharing"
                    signOut -> "Sign Out"
                    help -> "Family account"
                    else -> "OK"
                }) }
            },
            dismissButton = {
                if (signOut || help) TextButton({ dialog = "" }) { Text(if (help) "Close" else "Cancel") }
            })
    }
}