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

internal val Blue = Color(0xFF206DCF)
internal val Navy = Color(0xFF112A4D)
internal val InkLight = Color(0xFF506680)
internal val Ice = Color(0xFFEFF6FC)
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
    Places("Places", Icons.Rounded.Notifications), Explore("Explore", Icons.Rounded.Visibility)
}
internal enum class Tool { Location, Settings, PrivacyPolicy }
internal data class Profile(val name: String, val role: String, val colorIndex: Int, val photo: String?) {
    val color get() = PinColors.getOrElse(colorIndex) { Blue }
    val initial get() = name.firstOrNull()?.uppercase() ?: "?"
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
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
    val onboarding = rememberPagerState(pageCount = { 2 })
    val scope = rememberCoroutineScope()
    var language by rememberSaveable { mutableStateOf(prefs.getString("language", "en") ?: "en") }
    var draftLanguage by rememberSaveable { mutableStateOf(language) }
    var name by rememberSaveable { mutableStateOf(initialName.orEmpty()) }
    var role by rememberSaveable { mutableStateOf(prefs.getString("role", "").orEmpty()) }
    var color by rememberSaveable { mutableIntStateOf(prefs.getInt("pin", 0)) }
    var photo by rememberSaveable { mutableStateOf(prefs.getString("photo", null)) }
    var exit by rememberSaveable { mutableStateOf(false) }
    var sharing by rememberSaveable { mutableStateOf(prefs.getBoolean("sharing", false)) }
    val auth = remember { FirebaseAuth.getInstance() }
    val firestore = remember { FirebaseFirestore.getInstance() }
    val user = rememberFirebaseUser(auth)
    var familyRequested by rememberSaveable { mutableStateOf(tab == Tab.Family) }
    var familySessionAttempt by remember { mutableIntStateOf(0) }
    var familySessionError by remember { mutableStateOf<String?>(null) }
    val circle = rememberCircle(firestore, user?.uid)
    val mapboxToken = rememberMapboxToken()
    val profile = Profile(name, role, color, photo)
    val selectedLanguage = Languages.firstOrNull { it.code == language } ?: Languages.first()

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
            } else {
                "Could not connect to Family. Check your connection and try again."
            }
        }
    }

    LaunchedEffect(page) {
        if (page == Page.Splash) {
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
            Page.Onboarding -> if (onboarding.currentPage > 0) {
                scope.launch { onboarding.animateScrollToPage(0) }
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
            Page.Onboarding -> OnboardScreen(onboarding, onFinish = { page = Page.Profile })
            Page.Profile -> ProfileScreen(profile, prefs.contains("name"),
                onName = { name = it }, onRole = { role = it }, onColor = { color = it },
                onPhoto = { photo = it?.toString() }, onSave = {
                    name = name.trim()
                    prefs.edit().putString("name", name).putString("role", role).putInt("pin", color)
                        .putString("photo", photo).apply()
                    page = Page.Dashboard
                })
            Page.Dashboard -> Dashboard(tab, tool, profile, selectedLanguage, sharing, mapboxToken, circle,
                familyContent = {
                    FamilyCircleContent(profile, firestore, user, circle, familySessionError) {
                        familySessionError = null
                        familySessionAttempt++
                    }
                },
                chooseTab = {
                    if (it == Tab.Family) familyRequested = true
                    tab = it
                    tool = null
                },
                chooseTool = { tool = it },
                changeLanguage = { draftLanguage = language; page = Page.Language },
                editProfile = { page = Page.Profile },
                onSharingChanged = {
                    sharing = it
                    prefs.edit().putBoolean("sharing", it).apply()
                })
        }
    }
    if (exit) {
        BrandedDialog(Icons.AutoMirrored.Rounded.ExitToApp, "Exit FindNext?",
            "Are you sure you want to close the app?", "Exit", "Stay",
            confirm = { exit = false; onExit() }, dismiss = { exit = false })
    }

}

@Composable
internal fun Title(text: String, modifier: Modifier = Modifier) {
    Text(text, modifier, color = Navy, fontSize = 27.sp, lineHeight = 31.sp, fontWeight = FontWeight.ExtraBold)
}
@Composable
internal fun Caption(text: String, modifier: Modifier = Modifier) {
    Text(text, modifier, color = InkLight, fontSize = 13.sp, lineHeight = 18.sp)
}
@Composable
internal fun Primary(label: String, modifier: Modifier = Modifier, icon: ImageVector? = null,
                     enabled: Boolean = true, action: () -> Unit) {
    Button(onClick = action, modifier = modifier.heightIn(min = 52.dp), enabled = enabled,
        shape = RoundedCornerShape(24.dp), elevation = ButtonDefaults.buttonElevation(defaultElevation = 3.dp)) {
        if (icon != null) {
            Icon(icon, null, Modifier.size(18.dp))
# FindNext

Native Android app built with Kotlin, Jetpack Compose and Material 3. The Android application ID is `com.neartrack.familygps`, which matches the supplied Firebase configuration. The Kotlin namespace is `com.findnext.app`.

## Run locally

Open the extracted `FindNext` folder in Android Studio. Use JDK 17 or newer, install Android SDK Platform 35, sync Gradle and run the `app` configuration. The debug build supports Android 6.0 and newer. On Windows, run `gradlew.bat :app:assembleDebug` to build from the command line. On macOS and Linux, run `./gradlew :app:assembleDebug`.

## Firebase setup

1. In the Firebase project used by the app, enable the **Anonymous** provider in **Authentication â†’ Sign-in method**. FindNext opens a Firebase session automatically when someone opens the Family tab.
2. Create the default Cloud Firestore database if needed. Add the `findnextMemberships` and `findnextCircles` rules from `firestore.rules`. If the project already has rules, merge the functions and match blocks into the existing rules instead of replacing unrelated rules. Check for broad wildcard grants that could also match these collections. Publish the merged rules.
3. In **Remote Config â†’ Parameters**, publish a string parameter named `mapbox_token` with a Mapbox public token starting with `pk.`. The app fetches and activates the parameter on startup, reuses the last activated value and falls back to the demo map if no public token is available. Remote Config uses its normal fetch cache, so edits can take time to reach an existing install.

The app uses Firestore for one family circle per account. Create a circle from the Family tab and share its invite code. On another device, open Family and scan the invite QR code or enter the code, then tap Join circle. Anonymous membership is tied to the local Firebase session, so clearing app storage or reinstalling may require a new invitation. Members can view the circle roster. The rules make memberships immutable and restrict roster reads to members. The code is reusable, so share it with intended members only.

The primary Map tab loads Mapbox around the device location after the user grants foreground location permission. It takes one location fix, draws one blue marker, and updates on request via the recenter button. The app accepts approximate location and uses a wider zoom for it. The location fix is held in memory and is used on the primary Map tab only. Live GPS sharing remains a demo feature. Geofence alerts are not active. The on-device profile name and role are uploaded when joining or creating a circle. Profile edits and the language selection remain local to the device.
