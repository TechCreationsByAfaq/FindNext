package com.findnext.app

import android.content.Context
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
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
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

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
internal enum class Tool { FamilyView, Nearby, Location }
internal data class Profile(val name: String, val role: String, val colorIndex: Int, val photo: String?) {
    val color get() = PinColors.getOrElse(colorIndex) { Blue }
    val initial get() = name.firstOrNull()?.uppercase() ?: "?"
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MaterialTheme(colorScheme = lightColorScheme(
                primary = Blue, onPrimary = Color.White, background = Ice, onBackground = Navy,
                surface = Color.White, onSurface = Navy, onSurfaceVariant = InkLight,
                secondaryContainer = Pale, onSecondaryContainer = Navy
            )) {
                FindNextApp(getSharedPreferences("findnext", Context.MODE_PRIVATE), ::finish)
            }
        }
    }
}

@Composable
private fun FindNextApp(prefs: android.content.SharedPreferences, onExit: () -> Unit) {
    val initialName = prefs.getString("name", null)
    var page by rememberSaveable { mutableStateOf(Page.Splash) }
    var tab by rememberSaveable { mutableStateOf(Tab.Map) }
    var tool by rememberSaveable { mutableStateOf<Tool?>(null) }
    var onboarding by rememberSaveable { mutableIntStateOf(0) }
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
    val circle = rememberCircle(firestore, user?.uid)
    val mapboxToken = rememberMapboxToken()
    val profile = Profile(name, role, color, photo)
    val selectedLanguage = Languages.firstOrNull { it.code == language } ?: Languages.first()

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
            Page.Onboarding -> if (onboarding > 0) onboarding-- else page = Page.Language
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
            Page.Onboarding -> OnboardScreen(onboarding, onSkip = { page = Page.Profile }) {
                if (onboarding == 0) onboarding++ else page = Page.Profile
            }
            Page.Profile -> ProfileScreen(profile, prefs.contains("name"),
                onName = { name = it }, onRole = { role = it }, onColor = { color = it },
                onPhoto = { photo = it?.toString() }, onSave = {
                    name = name.trim()
                    prefs.edit().putString("name", name).putString("role", role).putInt("pin", color)
                        .putString("photo", photo).apply()
                    page = Page.Dashboard
                })
            Page.Dashboard -> Dashboard(tab, tool, profile, selectedLanguage, sharing, mapboxToken, circle,
                familyContent = { FamilyAccountContent(profile, auth, firestore, user, circle) },
                chooseTab = { tab = it; tool = null },
                chooseTool = { tool = it },
                changeLanguage = { draftLanguage = language; page = Page.Language },
                editProfile = { page = Page.Profile },
                onSharingChanged = {
                    sharing = it
                    prefs.edit().putBoolean("sharing", it).apply()
                })
                        Tab.Family -> ScreenColumn("Family", "Bring your family together in one circle") {
                            familyContent()
                        }
                        Tab.Places -> PlacesScreen()
                        Tab.Explore -> ExploreScreen { chooseTool(it) }
                    }
                }
            }
        }
        Surface(Modifier.padding(horizontal = 10.dp, vertical = 6.dp), shape = RoundedNav,
            color = Color.White, shadowElevation = 3.dp) {
            NavigationBar(containerColor = Color.White, windowInsets = WindowInsets(0, 0, 0, 0),
                modifier = Modifier.height(68.dp)) {
                Tab.entries.forEach { entry ->
                    NavigationBarItem(tab == entry, { chooseTab(entry) },
                        icon = { Icon(entry.icon, null, Modifier.size(21.dp)) },
                        label = { Text(entry.label, fontSize = 11.sp, fontWeight = FontWeight.SemiBold) },
                        colors = NavigationBarItemDefaults.colors(indicatorColor = Pale, selectedIconColor = Blue))
                }
            }
        }
    }
}

private val RoundedNav = androidx.compose.foundation.shape.RoundedCornerShape(26.dp)

@Composable
private fun MapDashboard(profile: Profile, language: Language, sharing: Boolean, mapboxToken: String?,
                         circle: CircleState, changeLanguage: () -> Unit, editProfile: () -> Unit,
                         openFamily: () -> Unit) {
    Column(Modifier.fillMaxSize()) {
        Box(Modifier.weight(1f).fillMaxWidth()) {
            if (mapboxToken == null) {
                DummyMap(Modifier.matchParentSize(), profile)
                Surface(Modifier.align(Alignment.BottomStart).padding(12.dp), shape = CircleShape) {
                    Caption("Demo map", Modifier.padding(horizontal = 10.dp, vertical = 4.dp))
                }
            } else {
                UserLocationMap(mapboxToken, Modifier.matchParentSize())
            }
            Row(Modifier.fillMaxWidth().padding(14.dp), verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Surface(Modifier.weight(1f), shape = CircleShape, color = Color.White, shadowElevation = 2.dp) {
                    Row(Modifier.padding(horizontal = 12.dp, vertical = 13.dp), verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Rounded.People, null, Modifier.size(17.dp), tint = Blue)
                        Text("My Family", Modifier.weight(1f).padding(horizontal = 8.dp), fontWeight = FontWeight.Bold,
                            maxLines = 1, overflow = TextOverflow.Ellipsis)
                        if (circle.members.isNotEmpty()) Caption(circle.members.size.toString())
                    }
                }
                RoundIcon(Icons.Rounded.Language, "Language: ${language.name}", changeLanguage)
            }
        }
        Surface(shape = RoundedNav, color = Color.White, shadowElevation = 3.dp) {
            Column(Modifier.fillMaxWidth().padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Box(Modifier.align(Alignment.CenterHorizontally).size(36.dp, 4.dp).background(Pale, CircleShape))
                Text("My Family", color = Navy, fontWeight = FontWeight.ExtraBold)
                CardBox(Modifier.fillMaxWidth(), Pale) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        Avatar(profile.initial, profile.color, photo = profile.photo)
                        Column(Modifier.weight(1f)) {
                            Text("${profile.name} (You)", fontWeight = FontWeight.Bold, maxLines = 1, overflow = TextOverflow.Ellipsis)
                            Caption(if (sharing) "Sharing on Â· Demo" else "Sharing off")
                        }
                        RoundIcon(Icons.Rounded.Edit, "Edit profile", editProfile)
                    }
                }
                Primary(if (circle.code == null) "Open family circle" else "Invite members",
                    Modifier.fillMaxWidth(), Icons.Rounded.PersonAdd, action = openFamily)
            }
        }
    }
}

@Composable
private fun ScreenColumn(title: String, subtitle: String, back: (() -> Unit)? = null,
                         body: @Composable ColumnScope.() -> Unit) {
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
