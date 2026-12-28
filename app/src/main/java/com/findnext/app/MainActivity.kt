package com.findnext.app

import android.content.Context
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ExitToApp
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseAuthException
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.tasks.await

internal val Blue = Color(0xFF2168C7)
internal val Navy = Color(0xFF142B49)
internal val InkLight = Color(0xFF536780)
internal val Ice = Color(0xFFF1F7FD)
internal val Pale = Color(0xFFDCEBFA)
internal val Amber = Color(0xFFF09B22)
internal val Violet = Color(0xFF8959F1)
internal val Teal = Color(0xFF008CA8)
internal val Coral = Color(0xFFE34A43)
internal val PinColors = listOf(Blue, Amber, Violet, Coral, Teal)
internal val CardShape = RoundedCornerShape(20.dp)
internal val Sky = Brush.verticalGradient(listOf(Color(0xFF84BCF8), Ice, Ice))

internal enum class Page { Splash, Language, Onboarding, Profile, Dashboard }
internal enum class Tab(val label: String, val icon: ImageVector) {
    Map("Map", Icons.Rounded.Map), Family("Family", Icons.Rounded.People),
    Tracker("Phone Tracker", Icons.Rounded.PhoneAndroid), Places("Places", Icons.Rounded.Notifications), Explore("Explore", Icons.Rounded.Visibility)
}
internal enum class Tool { Location, Settings, PrivacyPolicy }
internal data class Profile(val name: String, val role: String, val colorIndex: Int, val photo: String?) {
    val color get() = PinColors.getOrElse(colorIndex) { Blue }
    val initial get() = name.firstOrNull()?.uppercase() ?: "?"
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            statusBarStyle = androidx.activity.SystemBarStyle.light(android.graphics.Color.TRANSPARENT, android.graphics.Color.DKGRAY),
            navigationBarStyle = androidx.activity.SystemBarStyle.light(android.graphics.Color.rgb(241,247,253), android.graphics.Color.DKGRAY)
        )
        setContent {
            FindNextTheme {
                FindNextApp(getSharedPreferences("findnext", Context.MODE_PRIVATE), ::finish)
            }
        }
    }
}

@Composable
internal fun FindNextTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = lightColorScheme(
            primary = Blue, onPrimary = Color.White, background = Ice, onBackground = Navy,
            surface = Color.White, onSurface = Navy, onSurfaceVariant = InkLight,
            secondaryContainer = Pale, onSecondaryContainer = Navy
        ),
        content = content
    )
}

@Composable
private fun FindNextApp(prefs: android.content.SharedPreferences, onExit: () -> Unit) {
    val initialName = prefs.getString("name", null)
    var page by rememberSaveable { mutableStateOf(Page.Splash) }
    var tab by rememberSaveable { mutableStateOf(Tab.Map) }
    var tool by rememberSaveable { mutableStateOf<Tool?>(null) }
    var onboarding by rememberSaveable { mutableIntStateOf(0) }
    val scope = rememberCoroutineScope()
    var language by rememberSaveable { mutableStateOf(prefs.getString("language", "en") ?: "en") }
    var draftLanguage by rememberSaveable { mutableStateOf(language) }
    var name by rememberSaveable { mutableStateOf(initialName.orEmpty()) }
    var role by rememberSaveable { mutableStateOf(prefs.getString("role", "").orEmpty()) }
    var color by rememberSaveable { mutableIntStateOf(prefs.getInt("pin", 0)) }
    var photo by rememberSaveable { mutableStateOf(prefs.getString("photo", null)) }
    var exit by rememberSaveable { mutableStateOf(false) }
    val profile = Profile(name, role, color, photo)
    LaunchedEffect(page) {
        if (page == Page.Splash) {
            withFrameNanos { }
            delay(1150)
            page = when {
                initialName != null -> Page.Dashboard
                prefs.contains("language") -> Page.Onboarding
                else -> Page.Language
            }
        }
    }

    BackHandler(enabled = page != Page.Splash) {
        when (page) {
            Page.Language -> if (prefs.contains("name")) page = Page.Dashboard else exit = true
            Page.Onboarding -> if (onboarding > 0) {
                onboarding--
            } else {
                page = Page.Language
            }
            Page.Profile -> {
                if (prefs.contains("name")) {
                    name = prefs.getString("name", "").orEmpty()
                    role = prefs.getString("role", "").orEmpty()
                    color = prefs.getInt("pin", 0)
                    photo = prefs.getString("photo", null)
                    page = Page.Dashboard
                } else {
                    page = Page.Onboarding
                }
            }
            Page.Dashboard -> when {
                tool == Tool.PrivacyPolicy -> tool = Tool.Settings
                tool != null -> tool = null
                tab != Tab.Map -> tab = Tab.Map
                else -> exit = true
            }
            Page.Splash -> Unit
        }
    }

    Box(Modifier.fillMaxSize().background(if (page == Page.Dashboard) Ice else Color(0xFFE1EFFC))) {
        when (page) {
            Page.Splash -> SplashScreen()
            Page.Language -> LanguageScreen(draftLanguage, prefs.contains("name"),
                onSelect = { draftLanguage = it },
                onBack = { page = Page.Dashboard },
                onSave = {
                    language = draftLanguage
                    prefs.edit().putString("language", language).apply()
                    page = if (prefs.contains("name")) Page.Dashboard else Page.Onboarding
                })
            Page.Onboarding -> OnboardScreen(onboarding, { page = Page.Profile }) { if (onboarding < 2) onboarding++ else page = Page.Profile }
            Page.Profile -> ProfileScreen(profile, prefs.contains("name"),
                onName = { name = it }, onRole = { role = it }, onColor = { color = it },
                onPhoto = { photo = it?.toString() }, onSave = {
                    name = familyName(name.trim()).trimEnd()
                    role = familyRole(role)
                    prefs.edit().putString("name", name).putString("role", role).putInt("pin", color)
                        .putString("photo", photo).apply()
                    page = Page.Dashboard
                })

            Page.Dashboard -> Dashboard(tab, profile, { tab = it },
                { draftLanguage = language; page = Page.Language }, { page = Page.Profile })
        }
    }
    if (exit) AlertDialog(onDismissRequest = { exit = false }, title = { Text("Exit NearTrack?") }, text={Text("Are you sure you want to close the app?")},
        confirmButton = { TextButton(onClick = onExit) { Text("Exit") } },
        dismissButton = { TextButton(onClick = { exit = false }) { Text("Stay") } })
}
