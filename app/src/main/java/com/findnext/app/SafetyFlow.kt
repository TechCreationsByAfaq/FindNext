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
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await

private enum class Route {
    Map, Circle, Self, Invite, Join, Confirm, Consent, Success, Phones, Device, Member,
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
    var code by rememberSaveable(uid) { mutableStateOf("") }
    var busy by remember { mutableStateOf(false) }
    var message by remember { mutableStateOf("") }
    var country by rememberSaveable { mutableStateOf("PK") }
    var number by rememberSaveable { mutableStateOf("") }
    val region = regions.first { it.iso == country }
    val fullNumber = region.number(number)
    val others = circle.members.filter { it.uid != uid }
    val devices = locations.devices.associateBy { it.uid }
    val member = others.find { it.uid == selected }
    val device = member?.let { devices[it.uid] }?.takeIf { route != Route.Result || it.number == fullNumber }
    val nameKey = "circleDisplay:" + (circle.code ?: "local")
    var alias by remember(nameKey) { mutableStateOf(prefs.getString(nameKey, null)) }
    val family = alias ?: circle.displayName ?: if (circle.code == null || prefs.getString("createdCircle", null) == circle.code)
        profile.name + "’s Family" else "My Family"
    var editingName by rememberSaveable(nameKey) { mutableStateOf(false) }
    if (editingName && !circle.closing) {
        val sharedId = circle.code?.takeIf { uid != null && circle.ownerUid == uid }
        EditCircleName(family, sharedId, { editingName = false }) { value ->
            prefs.edit().putString(nameKey, value).apply()
            alias = value
            editingName = false
        }
    }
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
            catch (e: CircleFailure) { message = e.explanation }
            catch (_: Exception) { message = error }
            finally { busy = false }
        }
    }
    val scan = rememberInviteScanner({ message = it }) {
        code = it
        go(Route.Confirm)
    }
    fun invite() { go(Route.Invite) }
    fun openMember(id: String) { selected = id; go(Route.Member) }
    var confirm by remember(uid, circle.code, selected) { mutableStateOf(false) }
    val owner = uid != null && uid == circle.ownerUid
    var leaving by remember(uid, circle.code) { mutableStateOf(false) }
    val canLeave = uid != null && circle.ownerUid != null && !owner && connected
    if (leaving && canLeave) {
        AlertDialog(onDismissRequest = { leaving = false }, title = { Text("Leave circle?") },
            text = { Text("Your membership and shared location will be removed.") },
            dismissButton = { TextButton({ leaving = false }) { Text("Cancel") } },
            confirmButton = { TextButton({
                leaving = false
                runTask("Could not leave circle.") {
                    leaveCircle(FirebaseFirestore.getInstance(), requireNotNull(circle.code), requireNotNull(uid))
                    home(Tab.Family)
                }
            }, enabled = !busy && !sharing && !revoking) { Text("Leave") } })
    }
    if (confirm && owner && member != null && circle.code != null) {
        AlertDialog(onDismissRequest = { confirm=false }, title={Text("Remove ${member.name}?")},
            text={Text("Their shared location will be deleted. This account cannot rejoin with the same invite.")},
            dismissButton={TextButton({confirm=false}){Text("Cancel")}},
            confirmButton={TextButton({
                confirm=false
                runTask("Could not remove member.") {
                    removeMember(FirebaseFirestore.getInstance(),circle.code,member.uid)
                    selected=""
                    home(Tab.Family)
                }
            }){Text("Remove")}})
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

    }
    BackHandler(stack.size > 1 || tab != Tab.Map) { back() }
    val nav = when (route) {
        Route.Map -> Tab.Map
        Route.Circle, Route.Self, Route.Member -> Tab.Family
        Route.Phones -> if (others.isEmpty()) null else Tab.Tracker
        Route.Number, Route.Device, Route.Result, Route.Missing, Route.Pending -> Tab.Tracker
        else -> null
    }
    AppWindow(nav, ::home) {
        Box(Modifier.weight(1f)) {
            key(route) {
                when (route) {
                    Route.Map, Route.Circle -> {
                        val map = route == Route.Map
                        PageFrame(if (map) "Family Safety" else family,
                            if (map) "" else "Your private family circle", if (map) null else ::back,
                            onTitleClick = if (map) null else ({ go(Route.Self) })) {
                            Tile(family, "$summary · Private circle", Icons.Outlined.People, tinted = !map, highlighted = map,
                                click = { go(if (map) Route.Circle else Route.Self) })
                            if (map) FamilyMap(token, profile, sharing, others, devices,if(others.isEmpty()) 240 else 216)
                            Heading(if (map) "Family members" else "Members")
                            PeopleGrid(profile, others, devices.keys, sharing, { go(Route.Self) }, ::openMember, ::invite)
                            if (circle.closing) Note("This circle is being deleted. Sharing and invitations are disabled.")
                            else FamilyActions(connected,::invite){go(if(connected)Route.Sharing else Route.Join)}
                            if (map) Tile("Find My Phone", "Locate a connected phone", Icons.Outlined.PhoneAndroid) {
                                go(Route.Phones)
                            } else {
                                Heading("Circle settings")
                                Tile("Location sharing", "Manage what you share", Icons.Outlined.VerifiedUser) { go(Route.Sharing) }
                                Tile("Circle name", family, Icons.Outlined.Edit,
                                    click = if (circle.closing) null else ({ editingName = true }))
                                if (canLeave) {
                                    if (sharing || revoking) Note("Stop sharing before leaving.")
                                    Action("Leave circle", enabled = !busy && !sharing && !revoking) { leaving = true }
                                }
                                if (owner && circle.code != null && uid != null) {
                                    if (others.isNotEmpty() && !circle.closing) {
                                        Note("Open a member profile above to remove them from this circle.")
                                    }
                                    DeleteCircleControl(FirebaseFirestore.getInstance(), circle.code, uid,
                                        circle.closing, sharing || revoking, !busy) {
                                        prefs.edit().remove("createdCircle").apply()
                                        home(Tab.Family)
                                        message = "Circle deleted."
                                    }
                                }
                            }
                            locations.error?.let { Note(it) }
                            circle.error?.let { Note(it) }
                        }
                    }
                    Route.Self -> PageFrame(profile.name + " (You)", "Member profile", ::back) {
                        Tile(profile.name, if (sharing) "Location sharing on" else "Location sharing off",
                            initial = profile.initial, active = sharing, click = edit)
                        FamilyMap(token, profile, sharing, others, devices, 294)
                        Heading("Location")
                        Tile("Current location", if (sharing) "Available while sharing is on" else "Private to you", Icons.Outlined.LocationOn)
                        Spacer(Modifier.weight(1f))
                        Action("Manage Location Sharing", outline = true) { go(Route.Sharing) }
                        if (others.isNotEmpty()) Heading("Family members")
                        others.forEach { person ->
                            val visible = devices[person.uid] != null
                            Tile(person.name, if (visible) "On map" else "No current shared location",
                                initial = person.name.take(1).uppercase(), active = visible) { openMember(person.uid) }
                        }
                        locations.error?.let { Note(it) }
                    }
                    Route.Invite, Route.Join -> {
                        val inviting = route == Route.Invite
                        PageFrame(if (inviting) "Invite Members" else "Join Family",
                            if (inviting) "Invite someone to $family." else "Use the invitation sent by your family.", ::back) {
                            val id = circle.code
                            when {
                                sessionError != null && uid == null -> {
                                    Note(sessionError)
                                    Action("Try again", click = requestFamily)
                                }
                                circle.closing -> Note("This circle is being deleted.")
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
                                inviting && inviteCodeFrom(id) == null -> Note("This circle has an invalid invitation code.")
                                inviting && id != null -> {
                                    Box(Modifier.align(Alignment.CenterHorizontally).width(206.dp).clip(CardShape).border(1.dp,Line,CardShape)
                                        .background(Color.White)) { InviteQrCode(id) }
                                    Note("Scan to join this circle", true)
                                    Note("Invite code", true)
                                    Text(id, Modifier.fillMaxWidth(), color = Blue, fontSize = 21.sp,
                                        fontWeight = FontWeight.Bold, textAlign = TextAlign.Center)
                                    Action("Copy Invite Code", outline = true, icon = Icons.Outlined.ContentCopy) {
                                        context.getSystemService(ClipboardManager::class.java)
                                            .setPrimaryClip(ClipData.newPlainText("NearTrack invite", id))
                                        message = "Invite code copied."
                                    }
                                    Action("Share Invite Code", icon = Icons.Outlined.Share) {
                                        val intent = Intent(Intent.ACTION_SEND).setType("text/plain")
                                            .putExtra(Intent.EXTRA_TEXT, "Join my family in NearTrack. Open Join Family and enter this code:\n$id")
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
                                    Text("Invitation code",color=Navy,fontSize=15.sp,fontWeight=FontWeight.Bold)
                                    OutlinedTextField(code, { code = it.trim() }, singleLine = true, shape = CardShape,
                                        modifier = Modifier.fillMaxWidth().background(Color.White, CardShape),
                                        textStyle=LocalTextStyle.current.copy(textAlign=TextAlign.Center),
                                        colors=fieldColors(),placeholder = { Text("Enter 20-character code",Modifier.fillMaxWidth(),textAlign=TextAlign.Center) })
                                    Action("Continue", enabled = inviteCodeFrom(code) != null) { go(Route.Confirm) }
                                    Note("or", true)
                                    Action("Scan QR Code", outline = true, icon = Icons.Outlined.QrCodeScanner) {
                                        code = ""
                                        message = ""
                                        scan()
                                    }
                                    Note("You decide whether to share your location after accepting the family invitation.", true)
                                }
                            }
                        }
                    }
                    Route.Confirm -> PageFrame("Join Family", "Confirm the circle before joining.", ::back) {
                        Hero(Icons.Outlined.People, "Family invitation", "Check this code with the person who invited you.")
                        Tile("Invitation code", code, Icons.Outlined.QrCode)
                        Tile("Your privacy matters", "Joining does not turn on location sharing without your permission.",
                            Icons.Outlined.VerifiedUser, tinted = true)
                        Spacer(Modifier.weight(1f))
                        Action("Accept & Join", enabled = uid != null && !busy && !connected && inviteCodeFrom(code) != null) {
                            runTask("Could not join. Check the invitation code and your connection.") {
                                saveMembership(FirebaseFirestore.getInstance(), requireNotNull(uid), profile, code)
                                go(Route.Consent)
                            }
                        }
                        Action("Cancel", outline = true, click = ::back)
                    }
                    Route.Consent -> PageFrame("Location Sharing", "Choose how you want to share.", ::back) {
                        var configure by rememberSaveable { mutableStateOf(false) }
                        Hero(Icons.Outlined.LocationOn,"Share with your family?",
                            "Allow family members to see your location and find your phone when sharing is on.")
                        Tile("Location","Share only with your circle",Icons.Outlined.LocationOn)
                        Note("You can stop sharing at any time.")
                        Spacer(Modifier.weight(1f))
                        if(configure) SharingControls(uid,circle.code,revoking,sharingStatus,false,{go(Route.Success)},{changeSharing(false)})
                        else Action("Enable Location Sharing",enabled=connected && !revoking){configure=true}
                        Action("Not Now", outline = true) { go(Route.Success) }
                    }
                    Route.Success -> PageFrame("Family Joined", back = ::back) {
                        Spacer(Modifier.weight(0.45f))
                        Hero(Icons.Outlined.Check, "Welcome to the family!", "You’ve joined your family circle. Your circle is ready to view.", true)
                        Tile(family, summary, Icons.Outlined.People, tinted = true)
                        Spacer(Modifier.weight(1f))
                        Action("Go to Family Map") { home(Tab.Map) }
                    }
                    Route.Sharing -> FamilySharingScreen(
                        profile, uid, circle, family, devices.keys, sharingStatus, revoking,
                        tracker = stack.dropLast(1).lastOrNull() == Route.Number,
                        back = ::back, openFamily = { home(Tab.Family) }, stop = { changeSharing(false) }
                    )
                    Route.Phones -> PageFrame("Find My Phone", if (others.isEmpty())
                        "Find your phone with help from family." else "Connected family phones", ::back) {
                        if (others.isEmpty()) {
                            Hero(Icons.Outlined.PhoneAndroid,"Protect your phone",
                                "Connect with a family member so they can view your last shared location.")
                            Tile("Location tracking","View the last shared phone location",Icons.Outlined.LocationOn)
                            Tile("No connected members yet","Invite a family member to get started.",Icons.Outlined.People,tinted=true)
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
                                ReportMap(token, device, name, if(result) 314 else if(details) 294 else 360)
                                if (details) Heading("Shared location")
                                Tile("Last shared location", device.updateLabel(), Icons.Outlined.LocationOn)
                            } else Tile("Location unavailable", "No shared location is available for this member.", Icons.Outlined.LocationOff)
                            if (details && member != null) {
                                device?.number?.let { Note("Shared number: $it (unverified)") }
                                if (owner && !circle.closing) Action("Remove member",outline=true,enabled=!busy){confirm=true}
                                Spacer(Modifier.weight(1f))
                                Action("View Phone Location") { go(Route.Device) }
                            } else {
                                if(!result) Note("Location can be viewed only while the device permits sharing.")
                                Spacer(Modifier.weight(1f))
                                Action("Refresh Location", enabled = !busy && member != null, click = ::reload)
                            }
                        }
                    }
                    Route.Number -> NumberEntry(region, number, { number = it }, { go(Route.Countries) }, { go(Route.Sharing) }) {
                        val match = others.singleOrNull { devices[it.uid]?.number == fullNumber }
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
                            Spacer(Modifier.weight(0.45f))
                            Hero(if (pending) Icons.Outlined.People else Icons.Outlined.VerifiedUser,
                                if (pending) "Waiting for acceptance" else "Location unavailable",
                                if (pending) "Your family member needs to accept the invitation and enable sharing."
                                else "This number has no location shared with you at the moment.")
                            Tile(region.mask(number), if (pending) "No location shared yet" else "Number region: " + region.label,
                                Icons.Outlined.PhoneAndroid)
                            if (!pending) {
                                Heading("What you can do")
                                Note("Invite the person to your circle. They choose whether to include a number while sharing.")
                            } else Note("Invitation delivery is not tracked. They choose whether to include a number.")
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
        
    }
}
