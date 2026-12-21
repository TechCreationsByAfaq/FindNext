package com.findnext.app

import android.content.Intent
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.google.firebase.FirebaseApp
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

@Composable internal fun Title(text: String) {
    Text(text, fontSize = 25.sp, fontWeight = FontWeight.Bold, color = Navy)
}
@Composable internal fun Caption(text: String, modifier: Modifier = Modifier) {
    Text(text, modifier, color = InkLight, fontSize = 14.sp, lineHeight = 20.sp)
}
@Composable internal fun Primary(label: String, modifier: Modifier = Modifier,
    enabled: Boolean = true, action: () -> Unit) {
    Button(action, modifier.heightIn(min = 50.dp), enabled = enabled, shape = CardShape) { Text(label) }
}
@Composable internal fun CardBox(modifier: Modifier, content: @Composable ColumnScope.() -> Unit) {
    Surface(modifier, shape = CardShape, color = Color.White) {
        Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(12.dp), content = content)
    }
}
@Composable internal fun RoundIcon(icon: ImageVector, label: String, onClick: () -> Unit) {
    FilledTonalIconButton(onClick) { Icon(icon, label) }
}
@Composable private fun Portrait(profile: Profile) {
    val context = LocalContext.current
    val bitmap by produceState<android.graphics.Bitmap?>(null, profile.photo) {
        value = kotlinx.coroutines.withContext(kotlinx.coroutines.Dispatchers.IO) {
            profile.photo?.let { path ->
                runCatching {
                    val uri = Uri.parse(path)
                    val options = android.graphics.BitmapFactory.Options().apply { inSampleSize = 1; inJustDecodeBounds = true }
                    fun read() = context.contentResolver.openInputStream(uri)?.use {
                        android.graphics.BitmapFactory.decodeStream(it, null, options)
                    }
                    read()
                    options.inJustDecodeBounds = false
                    while (maxOf(options.outHeight, options.outWidth) / options.inSampleSize > 512)
                        options.inSampleSize *= 2
                    read()
                }.getOrNull()
            }
        }
    }
    Surface(shape = CircleShape, color = profile.color, modifier = Modifier.size(72.dp)) {
        Box(contentAlignment = Alignment.Center) {
            val image = bitmap
            if (image == null) Text(profile.initial, color = Color.White, fontSize = 28.sp)
            else Image(image.asImageBitmap(), "Profile", Modifier.fillMaxSize(),
                contentScale = androidx.compose.ui.layout.ContentScale.Crop)
        }
    }
}
@Composable internal fun ProfileScreen(profile: Profile, editing: Boolean, onName: (String) -> Unit,
    onRole: (String) -> Unit, onColor: (Int) -> Unit, onPhoto: (Uri?) -> Unit, onSave: () -> Unit) {
    val context = LocalContext.current
    val picker = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri ->
        if (uri != null) runCatching {
            context.contentResolver.takePersistableUriPermission(uri, Intent.FLAG_GRANT_READ_URI_PERMISSION)
        }.onSuccess { onPhoto(uri) }
    }
    Column(Modifier.fillMaxSize().background(Sky).safeDrawingPadding().imePadding()
        .verticalScroll(rememberScrollState()).padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(16.dp)) {
        Title(if (editing) "Edit profile" else "Create your profile")
        Portrait(profile)
        TextButton({ picker.launch(arrayOf("image/*")) }) { Text("Choose photo") }
        if (profile.photo != null) TextButton({ onPhoto(null) }) { Text("Remove photo") }
        OutlinedTextField(profile.name, { onName(it.take(48)) }, label = { Text("Name") }, singleLine = true)
        OutlinedTextField(profile.role, { onRole(it.take(32)) }, label = { Text("Family role") }, singleLine = true)
        Caption("Choose your pin color")
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            PinColors.forEachIndexed { i, color ->
                IconButton({ onColor(i) }, Modifier.background(color, CircleShape)) {
                    Icon(if (profile.colorIndex == i) Icons.Rounded.Check else Icons.Rounded.Place,
                        "Pin ${i+1}", tint = Color.White)
                }
            }
        }
        Primary("Save profile", Modifier.fillMaxWidth(), profile.name.isNotBlank() && profile.role.isNotBlank(), onSave)
    }
}

@Composable internal fun Dashboard(tab: Tab, profile: Profile, choose: (Tab) -> Unit,
    language: () -> Unit, edit: () -> Unit) {
    val context = LocalContext.current
    val configured = remember { FirebaseApp.getApps(context).any { it.name == FirebaseApp.DEFAULT_APP_NAME } }
    val token = if (configured) rememberMapboxToken() else null
    Column(Modifier.fillMaxSize().safeDrawingPadding()) {
        Row(Modifier.fillMaxWidth().padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f)) {
                Caption("FindNext")
                Title(tab.label)
            }
            RoundIcon(Icons.Rounded.Person, "Edit profile", edit)
        }
        Box(Modifier.weight(1f)) {
            if (tab == Tab.Map) UserLocationMap(token, Modifier.fillMaxSize())
            else key(tab) {
                Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)) {
                    when (tab) {
                        Tab.Map -> Unit
                        Tab.Family -> if (configured) {
                            val auth = remember { FirebaseAuth.getInstance() }
                            val db = remember { FirebaseFirestore.getInstance() }
                            val user = rememberFirebaseUser(auth)
                            FamilyAccountContent(profile, auth, db, user, rememberCircle(db, user?.uid))
                        } else CardBox(Modifier.fillMaxWidth()) {
                            Title("Family circles")
                            Caption("This build needs Firebase setup before you can sign in or join a circle.")
                        }
                        Tab.Places -> {
                            PlaceAlerts()
                            SavedPlaces()
                        }
                        Tab.Explore -> CardBox(Modifier.fillMaxWidth()) {
                            Portrait(profile)
                            Title(profile.name)
                            Caption(profile.role)
                            Primary("Edit profile", action = edit)
                            TextButton(language) { Text("Change language") }
                            Caption("Place alerts and saved addresses stay on this phone. This build does not share live location.")
                        }
                    }
                }
            }
        }
        NavigationBar(containerColor = Color.White, windowInsets = WindowInsets(0)) {
            Tab.entries.forEach { item ->
                NavigationBarItem(tab == item, { choose(item) }, icon = { Icon(item.icon, null) },
                    label = { Text(item.label) })
            }
        }
    }
}
@Composable internal fun OpenMap(label: String, uri: String) {
    val context = LocalContext.current
    Primary(label) {
        try { context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(uri))) }
        catch (_: android.content.ActivityNotFoundException) {
            android.widget.Toast.makeText(context, "Install a maps app first", android.widget.Toast.LENGTH_SHORT).show()
        }
    }
}
@Composable private fun SavedPlaces() {
    val prefs = LocalContext.current.getSharedPreferences("places", 0)
    var places by remember { mutableStateOf(prefs.getStringSet("saved", emptySet()).orEmpty().toSet()) }
    fun save(next: Set<String>) {
        places = next
        prefs.edit().putStringSet("saved", next).apply()
    }
    var address by rememberSaveable { mutableStateOf("") }
    CardBox(Modifier.fillMaxWidth()) {
        Title("Saved places")
        OutlinedTextField(address, { address = it }, label = { Text("Place or address") }, singleLine = true)
        Primary("Save place", enabled = address.isNotBlank() && address.trim() !in places) {
            save(places + address.trim())
            address = ""
        }
    }
    places.sorted().forEach { place ->
        CardBox(Modifier.fillMaxWidth()) {
            Text(place)
            OpenMap("Show on map", "geo:0,0?q=" + Uri.encode(place))
            TextButton({ save(places - place) }) { Text("Remove") }
        }
    }
}
