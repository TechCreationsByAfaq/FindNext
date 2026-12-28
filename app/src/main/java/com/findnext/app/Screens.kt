package com.findnext.app

import androidx.compose.ui.draw.clip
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
import kotlinx.coroutines.launch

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
@Composable internal fun Portrait(profile: Profile) {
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
    val expanded=remember {mutableStateOf(editing)}
    Column(Modifier.fillMaxSize().background(Ice).safeDrawingPadding().imePadding()
        .verticalScroll(rememberScrollState()).padding(20.dp), verticalArrangement=Arrangement.spacedBy(14.dp)){
        Title(if(editing)"Edit profile" else "Create your profile")
        Caption("This is how your family sees you.")
        Box(Modifier.fillMaxWidth().height(200.dp).clip(CardShape).background(Color(0xFFDCEAF8)),
            contentAlignment=Alignment.Center){
            ProfileMapPreview()
            Text("Map preview",Modifier.align(Alignment.TopEnd).padding(8.dp)
                .background(Color.White,CircleShape).padding(horizontal=10.dp,vertical=4.dp),
                color=Navy,style=MaterialTheme.typography.labelSmall)
            Column(Modifier.clickable(onClickLabel="Change profile photo or pin color") {
                expanded.value=!expanded.value
            },horizontalAlignment=Alignment.CenterHorizontally){
                Portrait(profile)
                Text(profile.name.ifBlank{"You"},Modifier.background(Navy,CircleShape).padding(horizontal=20.dp,vertical=4.dp),color=Color.White,maxLines=1)
            }
        }
        if(expanded.value){
        TextButton({ picker.launch(arrayOf("image/*")) }) { Text("Choose photo") }
        if (profile.photo != null) TextButton({ onPhoto(null) }) { Text("Remove photo") }
        Caption("Choose your pin color")
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            PinColors.forEachIndexed { i, color ->
                IconButton({ onColor(i) }, Modifier.background(color, CircleShape)) {
                    Icon(if (profile.colorIndex == i) Icons.Rounded.Check else Icons.Rounded.Place,
                        "Pin ${i+1}", tint = Color.White)
                }
            }
        }
        }
        TextField(profile.name,{onName(familyName(it))},Modifier.fillMaxWidth(),singleLine=true,label={Text("Your name")},shape=CardShape,colors=TextFieldDefaults.colors(unfocusedContainerColor=Color.White,focusedContainerColor=Color.White,unfocusedIndicatorColor=Color.Transparent))
        val showRoles = remember { mutableStateOf(false) }
        Surface(onClick={showRoles.value=true},modifier=Modifier.fillMaxWidth(),shape=CardShape,color=Color.White) {
            Column(Modifier.padding(horizontal=16.dp,vertical=10.dp)) {
                Caption("Family role")
                Text(if(profile.role.isBlank()) "Select your role" else familyRole(profile.role),color=Navy)
            }
        }
        if(showRoles.value) {
            AlertDialog(onDismissRequest={showRoles.value=false},title={Text("Family role")},
                text={
                    Column(Modifier.verticalScroll(rememberScrollState())){
                        familyRoles.forEach { role ->
                            Row(Modifier.fillMaxWidth().clickable {
                                onRole(role)
                                showRoles.value=false
                            }.heightIn(min=48.dp),verticalAlignment=Alignment.CenterVertically){
                                RadioButton(profile.role.isNotBlank() && familyRole(profile.role)==role,onClick=null)
                                Spacer(Modifier.width(12.dp))
                                Text(role)
                            }
                        }
                    }
                },
                confirmButton={TextButton({showRoles.value=false}){Text("Cancel")}})
        }
        Caption("You control when your location is shared.")
        Spacer(Modifier.weight(1f))
        Primary(if(editing)"Save profile" else "Create profile", Modifier.fillMaxWidth(), profile.name.isNotBlank() && profile.role.isNotBlank(), onSave)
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
@Composable internal fun SavedPlaces(show: (Spot) -> Unit) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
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
            key(place) {
                var searching by remember { mutableStateOf(false) }
                var missing by remember { mutableStateOf(false) }
                Primary(if (searching) "Looking up…" else "Show on map", enabled = !searching) {
                    searching = true
                    scope.launch {
                        val found = searchSpot(context, place)
                        searching = false
                        missing = found == null
                        if (found != null && place in places) show(found.copy(title = place))
                    }
                }
                if (missing) {
                    Caption("Address unavailable. Try another address or an external map.")
                    OpenMap("Open maps", "geo:0,0?q=" + Uri.encode(place))
                }
            }
            TextButton({ save(places - place) }) { Text("Remove") }
        }
    }
}
