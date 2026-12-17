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
import android.content.ClipData
import android.content.ClipboardManager
import android.content.Intent
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import com.google.firebase.firestore.FirebaseFirestore
import com.google.mlkit.vision.barcode.common.Barcode
import com.google.mlkit.vision.codescanner.GmsBarcodeScannerOptions
import com.google.mlkit.vision.codescanner.GmsBarcodeScanning
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await

private enum class Route {
    Map, Circle, Self, Invite, Join, Scan, Confirm, Consent, Success, Phones, Device, Member,
    Sharing, Number, Countries, Result, Missing, Pending
}

@Composable
internal fun SafetyFlow(tab: Tab, chooseTab: (Tab) -> Unit, profile: Profile, circle: CircleState,
    uid: String?, token: String?, locations: FamilyLocations, sharing: Boolean, revoking: Boolean,
    sharingStatus: String?, changeSharing: (Boolean) -> Unit, refresh: suspend () -> Unit,
    edit: () -> Unit, sessionError: String?, requestFamily: () -> Unit) {
    val context = LocalContext.current
    val prefs = remember { context.getSharedPreferences("findnext", android.content.Context.MODE_PRIVATE) }
    val scope = rememberCoroutineScope()
    val root = when (tab) {
        Tab.Family -> Route.Circle
        Tab.Tracker -> Route.Number
        else -> Route.Map
    }
    var stack by rememberSaveable(tab) { mutableStateOf(listOf(root)) }
    val route = stack.last()
    var selected by rememberSaveable { mutableStateOf("") }
    var code by rememberSaveable { mutableStateOf("") }
    var busy by remember { mutableStateOf(false) }
    var message by remember { mutableStateOf("") }
    var country by rememberSaveable { mutableStateOf("PK") }
    var number by rememberSaveable { mutableStateOf("") }
    val region = regions.first { it.iso == country }
    val fullNumber = region.number(number)
    val others = circle.members.filter { it.uid != uid }
    val devices = locations.devices.associateBy { it.uid }
    val member = others.find { it.uid == selected }
    val device = member?.let { devices[it.uid] }
    val family = if (circle.code == null || prefs.getString("createdCircle", null) == circle.code)
        profile.name + "’s Family" else "My Family"
    val count = others.size + 1
    val summary = if (count == 1) "1 member" else "$count members"
    val connected = circle.code != null
    fun go(next: Route) { message = ""; stack = stack + next }
    fun home(target: Tab) {
        message = ""
        stack = listOf(root)
        chooseTab(target)
    }
    fun back() {
        if (busy) return
        message = ""
        when {
            route == Route.Success || route == Route.Consent -> home(Tab.Map)
            route == Route.Pending -> home(Tab.Tracker)
            stack.size > 1 -> stack = stack.dropLast(1)
            else -> home(Tab.Map)
        }
    }
    fun runTask(error: String, work: suspend () -> Unit) {
        if (busy) return
        busy = true
        message = ""
        scope.launch {
            try { work() }
            catch (cancel: CancellationException) { throw cancel }
            catch (_: Exception) { message = error }
            finally { busy = false }
        }
    }
    fun scan() {
        runTask("Scanner unavailable. Enter the code instead.") {
            val options = GmsBarcodeScannerOptions.Builder().setBarcodeFormats(Barcode.FORMAT_QR_CODE)
                .enableAutoZoom().build()
            val result = GmsBarcodeScanning.getClient(context, options).startScan().await()
            val value = inviteCodeFrom(result.rawValue)
            if (value == null) message = "This QR code is not a FindNext invitation."
            else {
                code = value
                stack = stack.dropLast(1) + Route.Confirm
            }
        }
    }
    fun invite() { go(Route.Invite) }
    fun openMember(id: String) { selected = id; go(Route.Member) }
    fun enable() {
        if (!connected || revoking) return
        changeSharing(true)
        if (route == Route.Consent) go(Route.Success)
    }
    val permissions = rememberLauncherForActivityResult(ActivityResultContracts.RequestMultiplePermissions()) {
        if (locationAccuracy(context) != Accuracy.None) enable()
        else message = "Location permission was declined. Sharing remains off."
    }
    fun askSharing() {
        if (locationAccuracy(context) != Accuracy.None) enable()
        else permissions.launch(arrayOf(Manifest.permission.ACCESS_FINE_LOCATION, Manifest.permission.ACCESS_COARSE_LOCATION))
    }
    fun reload() {
        val last = device?.updatedAt
        runTask("Could not refresh. Check your connection.") {
            refresh()
            message = if (last == null) "Checked for a shared location." else "Checked for updates. Times reflect the last device report."
        }
    }
    LaunchedEffect(route) {
        if (route in listOf(Route.Invite, Route.Join, Route.Circle)) requestFamily()
        if (route == Route.Scan) scan()
    }
    BackHandler(stack.size > 1 || tab != Tab.Map) { back() }
    val nav = when (route) {
        Route.Map -> Tab.Map
        Route.Circle, Route.Self, Route.Member -> Tab.Family
        Route.Phones -> if (others.isEmpty()) null else Tab.Tracker
        Route.Number, Route.Device, Route.Result -> Tab.Tracker
        else -> null
    }
    Column(Modifier.fillMaxSize().background(Color(0xFFF1F7FD)).safeDrawingPadding().imePadding()) {
        Box(Modifier.weight(1f)) {
            key(route) {
                when (route) {
                    Route.Map, Route.Circle -> {
                        val map = route == Route.Map
                        PageFrame(if (map) "Family Safety" else family,
                            if (map) "" else "Your private family circle", if (map) null else ::back) {
                            Tile(family, "$summary · Private circle", Icons.Outlined.People, tinted = !map,
                                click = if (map) ({ go(Route.Circle) }) else null)
                            if (map) FamilyMap(token, profile, sharing, others, devices)
                            Heading(if (map) "Family members" else "Members")
                            PeopleGrid(profile, others, devices.keys, sharing, { go(Route.Self) }, ::openMember, ::invite)
                            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                                Action("Invite Members", Modifier.weight(1f), icon = Icons.Outlined.PersonAdd, click = ::invite)
                                Action(if (connected) "Sharing" else "Join Family", Modifier.weight(1f), true) {
                                    go(if (connected) Route.Sharing else Route.Join)
                                }
                            }
                            if (map) Tile("Find My Phone", "Locate a connected phone", Icons.Outlined.PhoneAndroid) {
                                go(Route.Phones)
                            } else {
                                Heading("Circle settings")
                                Tile("Location sharing", "Manage what you share", Icons.Outlined.VerifiedUser) { go(Route.Sharing) }
                                Tile("Circle name", family, Icons.Outlined.MyLocation)
                            }
                            circle.error?.let { Note(it) }
                        }
                    }
                    Route.Self -> PageFrame(profile.name + " (You)", "Member profile", ::back) {
                        Tile(profile.name, if (sharing) "Location sharing on" else "Location sharing off",
                            initial = profile.initial, active = sharing, click = edit)
                        FamilyMap(token, profile, sharing, emptyList(), emptyMap(), 294)
                        Heading("Location")
                        Tile("Current location", if (sharing) "Shared with your circle" else "Private to you", Icons.Outlined.LocationOn)
                        Action("Manage Location Sharing", outline = true) { go(Route.Sharing) }
                    }
                    Route.Invite, Route.Join -> {
                        val inviting = route == Route.Invite
                        PageFrame(if (inviting) "Invite Members" else "Join Family",
                            if (inviting) "Invite someone to $family." else "Use the invitation sent by your family.", ::back) {
                            val id = circle.code
                            when {
                                sessionError != null -> {
                                    Note(sessionError)
                                    Action("Try again", click = requestFamily)
                                }
                                circle.error != null -> Note(circle.error)
                                uid == null || !circle.loaded -> LinearProgressIndicator(Modifier.fillMaxWidth())
                                inviting && id == null -> {
                                    Hero(Icons.Outlined.People, "Create your circle", "Create a private circle to generate your invite code.")
                                    Action("Create circle", enabled = !busy) {
                                        runTask("Could not create your circle. Check your connection.") {
                                            val created = saveMembership(FirebaseFirestore.getInstance(), uid, profile, null)
                                            prefs.edit().putString("createdCircle", created).apply()
                                        }
                                    }
                                }
                                inviting && id != null -> {
                                    Box(Modifier.align(Alignment.CenterHorizontally).width(208.dp).clip(CardShape)
                                        .background(Color.White)) { InviteQrCode(id) }
                                    Note("Invite code", true)
                                    Text(id, Modifier.fillMaxWidth(), color = Blue, fontSize = 20.sp,
                                        fontWeight = FontWeight.Bold, textAlign = TextAlign.Center)
                                    Action("Copy Invite Code", outline = true, icon = Icons.Outlined.ContentCopy) {
                                        context.getSystemService(ClipboardManager::class.java)
                                            .setPrimaryClip(ClipData.newPlainText("FindNext invite", id))
                                        message = "Invite code copied."
                                    }
                                    Action("Share Invite Code", icon = Icons.Outlined.Share) {
                                        val intent = Intent(Intent.ACTION_SEND).setType("text/plain")
                                            .putExtra(Intent.EXTRA_TEXT, "Join my family in FindNext. Open Join Family and enter this code:\n$id")
                                        context.startActivity(Intent.createChooser(intent, "Share invitation"))
                                    }
                                    Note("Ask your family member to scan this QR or enter the code on their own phone.", true)
                                    Spacer(Modifier.weight(1f))
                                    if (Route.Missing in stack && Route.Pending !in stack) {
                                        Action("I sent the invitation") { stack = listOf(Route.Number, Route.Pending) }
                                    }
                                    Action("Done", outline = true, click = ::back)
                                }
                                connected -> Note("You already belong to a circle.")
                                else -> {
                                    Hero(Icons.Outlined.People, "Connect with your family", "Enter the invitation code or scan the QR from the person who invited you.")
                                    Heading("Invitation code")
                                    OutlinedTextField(code, { code = it.trim() }, singleLine = true, shape = CardShape,
                                        modifier = Modifier.fillMaxWidth().background(Color.White, CardShape),
                                        placeholder = { Text("Enter 20-character code") })
                                    Action("Continue", enabled = inviteCodeFrom(code) != null) { go(Route.Confirm) }
                                    Note("or", true)
                                    Action("Scan QR Code", outline = true, icon = Icons.Outlined.QrCodeScanner) { go(Route.Scan) }
                                    Note("You decide whether to share your location after accepting the family invitation.", true)
                                }
                            }
                        }
                    }
                    Route.Scan -> PageFrame("Scan QR Code", "Point your camera at the invitation QR.", ::back) {
                        Box(Modifier.fillMaxWidth().weight(1f).heightIn(min = 220.dp).background(Navy, CardShape),
                            contentAlignment = Alignment.Center) {
                            Icon(Icons.Outlined.QrCodeScanner, null, Modifier.size(146.dp), tint = Color.White)
                        }
                        Action("Open camera", enabled = !busy, click = ::scan)
                        Action("Enter Code Instead", outline = true, click = ::back)
                    }
                    Route.Confirm -> PageFrame("Join Family", "Confirm the circle before joining.", ::back) {
                        Hero(Icons.Outlined.People, "Family invitation", "Check this code with the person who invited you.")
                        Tile("Invitation code", code, Icons.Outlined.QrCode)
                        Tile("Your privacy matters", "Joining does not turn on location sharing without your permission.",
                            Icons.Outlined.VerifiedUser, tinted = true)
                        Spacer(Modifier.weight(1f))
                        Action("Accept & Join", enabled = uid != null && !busy && !connected) {
                            runTask("Could not join. Check the invitation code and your connection.") {
                                saveMembership(FirebaseFirestore.getInstance(), requireNotNull(uid), profile, code)
                                go(Route.Consent)
                            }
                        }
                        Action("Cancel", outline = true, click = ::back)
                    }
                    Route.Consent -> PageFrame("Location Sharing", "Choose how you want to share.", ::back) {
                        Hero(Icons.Outlined.LocationOn, "Share with your family?",
                            "Allow family members to see your location and find your phone when sharing is on.")
                        Tile("Location", "Share only with your circle", Icons.Outlined.LocationOn)
                        Note("You can stop sharing at any time.")
                        Spacer(Modifier.weight(1f))
                        Action("Enable Location Sharing", enabled = connected && !revoking, click = ::askSharing)
                        Action("Not Now", outline = true) { go(Route.Success) }
                    }
                    Route.Success -> PageFrame("Family Joined", back = ::back) {
                        Hero(Icons.Outlined.Check, "Welcome to the family!", "You’ve joined your family circle. Your circle is ready to view.", true)
                        Tile(family, summary, Icons.Outlined.People, tinted = true)
                        Spacer(Modifier.weight(1f))
                        Action("Go to Family Map") { home(Tab.Map) }
                    }
                    Route.Sharing -> PageFrame("Location Sharing", "Manage sharing in $family.", ::back) {
                        Row(Modifier.fillMaxWidth().background(Color.White, CardShape).padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Outlined.LocationOn, null, tint = Blue)
                            Column(Modifier.weight(1f).padding(horizontal = 12.dp)) {
                                Heading("Location sharing")
                                Note(if (sharing) "Currently on" else "Currently off")
                            }
                            Switch(sharing, { if (it) askSharing() else changeSharing(false) }, enabled = connected && !revoking)
                        }
                        Tile("Only your circle can see", "Turn sharing off at any time. Your last location is removed when the device connects.",
                            Icons.Outlined.VerifiedUser, tinted = true)
                        sharingStatus?.let { Note(it) }
                        Spacer(Modifier.weight(1f))
                        if (!connected) Action("Join Family") { go(Route.Join) }
                        else Action(if (sharing) "Turn Off Location Sharing" else "Enable Location Sharing",
                            outline = true, enabled = !revoking) { if (sharing) changeSharing(false) else askSharing() }
                        Action("Done", click = ::back)
                    }
                    Route.Phones -> PageFrame("Find My Phone", if (others.isEmpty())
                        "Find your phone with help from family." else "Connected family phones", ::back) {
                        if (others.isEmpty()) {
                            Hero(Icons.Outlined.PhoneAndroid, "Protect your phone",
                                "Connect with a family member so they can view your last shared location.")
                            Tile("Location tracking", "View the last shared phone location", Icons.Outlined.LocationOn)
                            Tile("No connected members yet", "Invite a family member to get started.", Icons.Outlined.People, tinted = true)
                            Spacer(Modifier.weight(1f))
                            Action("Invite Members", click = ::invite)
                        } else {
                            Tile(family, summary, Icons.Outlined.People, tinted = true)
                            Heading("Connected devices")
                            others.forEach { person ->
                                val available = person.uid in devices
                                Tile(person.name + "’s Phone", if (available) "Location sharing on" else "Location unavailable",
                                    Icons.Outlined.PhoneAndroid, active = available) {
                                    selected = person.uid
                                    go(Route.Device)
                                }
                            }
                            Tile(profile.name + "’s Phone (You)", "Your connected device", Icons.Outlined.PhoneAndroid) { go(Route.Self) }
                            Note("Only phones sharing location in your circle can be located. Availability may change.")
                            Spacer(Modifier.weight(1f))
                            Action("Invite Another Member", outline = true, click = ::invite)
                        }
                    }
                    Route.Member, Route.Device, Route.Result -> {
                        val result = route == Route.Result
                        val details = route == Route.Member
                        val name = member?.name ?: "Family member"
                        PageFrame(when {
                            result -> "Location Result"
                            details -> name
                            else -> "$name’s Phone"
                        }, when {
                            result -> "Connected family member"
                            details -> "Family member profile"
                            else -> "Shared device location"
                        }, ::back) {
                            if (details || result) Tile(name, (if (result) region.mask(number) + " · " else "") +
                                if (device != null) "Location sharing on" else "Location unavailable",
                                initial = name.take(1).uppercase(), active = device != null)
                            if (device != null) {
                                ReportMap(token, device, name, if (details || result) 294 else 360)
                                if (details) Heading("Shared location")
                                Tile("Last shared location", device.updateLabel(), Icons.Outlined.LocationOn)
                            } else Tile("Location unavailable", "No shared location is available for this member.", Icons.Outlined.LocationOff)
                            if (details && member != null) {
                                PhoneAssociation(member.uid)
                                Action("View Phone Location", outline = true) { go(Route.Device) }
                            } else {
                                Note("Location can be viewed only while the device permits sharing.")
                                Spacer(Modifier.weight(1f))
                                Action("Refresh Location", enabled = !busy && member != null, click = ::reload)
                            }
                        }
                    }
                    Route.Number -> NumberEntry(region, number, { number = it }, { go(Route.Countries) }) {
                        val match = others.singleOrNull { prefs.getString("number."+it.uid, null) == fullNumber }
                        if (match != null && match.uid in devices) {
                            selected = match.uid
                            go(Route.Result)
                        } else go(Route.Missing)
                    }
                    Route.Countries -> CountryPicker(country, ::back) {
                        country = it
                        back()
                    }
                    Route.Missing, Route.Pending -> {
                        val pending = route == Route.Pending
                        PageFrame(if (pending) "Invitation Pending" else "Location Result", back = ::back) {
                            Hero(if (pending) Icons.Outlined.People else Icons.Outlined.VerifiedUser,
                                if (pending) "Waiting for acceptance" else "Location unavailable",
                                if (pending) "Your family member needs to accept the invitation and enable sharing."
                                else "This number has no location shared with you at the moment.")
                            Tile(region.mask(number), if (pending) "No location shared yet" else "Number region: " + region.label,
                                Icons.Outlined.PhoneAndroid)
                            if (!pending) {
                                Heading("What you can do")
                                Note("Invite the person to your circle. For an existing member, link their number in their profile. They must enable sharing.")
                            } else Note("Invitation delivery is not tracked. Link their number after they join.")
                            Spacer(Modifier.weight(1f))
                            Action(if (pending) "View Invite QR / Code" else "Invite to Family", outline = pending, click = ::invite)
                            Action(if (pending) "Back to Phone Tracker" else "Try Another Number", outline = !pending) {
                                number = ""
                                home(Tab.Tracker)
                            }
                        }
                    }
                }
            }
        }
        if (busy) LinearProgressIndicator(Modifier.fillMaxWidth())
        if (message.isNotBlank()) Text(message, Modifier.fillMaxWidth().padding(12.dp), color = Navy, fontSize = 14.sp)
        if (nav != null) DashboardNavigation(nav, ::home)
    }
}
