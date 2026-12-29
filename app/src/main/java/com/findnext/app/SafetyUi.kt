package com.findnext.app

import android.content.ClipData
import android.content.ClipboardManager
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.LiveRegionMode
import androidx.compose.ui.semantics.liveRegion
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

internal val Accent = Color(0xFF347CD6)
internal val Mist = Color(0xFFE4F0FF)
internal val Green = Color(0xFF16866A)
internal val Line = Color(0xFFE2EAF4)

@Composable
internal fun PageFrame(title: String, hint: String = "", back: (() -> Unit)? = null,
                       onTitleClick: (() -> Unit)? = null,
                       onSettings: (() -> Unit)? = null,
                       content: @Composable ColumnScope.() -> Unit) {
    BoxWithConstraints(Modifier.fillMaxSize().padding(horizontal = 20.dp)) {
        val gap = if(maxHeight < 665.dp) 10.dp else 14.dp
        Column(Modifier.fillMaxWidth().verticalScroll(rememberScrollState()).heightIn(min = maxHeight)
            .padding(top = 14.dp, bottom = 16.dp), verticalArrangement = Arrangement.spacedBy(gap)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                if (back != null) IconButton(onClick = back, modifier = Modifier.size(36.dp)) {
                    Icon(Icons.Outlined.ChevronLeft, "Back", Modifier.size(30.dp), tint = Blue)
                }
                Text(title, modifier = if (onSettings != null) Modifier.weight(1f) else if (onTitleClick == null) Modifier else Modifier
                    .weight(1f).heightIn(min = 48.dp).clickable(
                        role = androidx.compose.ui.semantics.Role.Button,
                        onClickLabel = "Open my family profile", onClick = onTitleClick
                    ).wrapContentHeight(), color = Navy, fontWeight = FontWeight.Bold,
                    fontSize = if (back == null) 28.sp else 24.sp, lineHeight = 31.sp)
                if (onSettings != null) {
                    IconButton(onClick = onSettings, modifier = Modifier.size(48.dp)) {
                        Box(Modifier.size(40.dp).background(Mist, CircleShape)
                            .border(1.dp, Blue.copy(alpha = 0.16f), CircleShape),
                            contentAlignment = Alignment.Center) {
                            Icon(Icons.Outlined.Settings, "Settings", Modifier.size(25.dp), tint = Blue)
                        }
                    }
                }
            }
            if (hint.isNotEmpty()) Note(hint)
            content()
        }
    }
}

@Composable
internal fun Note(value: String, center: Boolean = false, color: Color = InkLight) {
    Text(value, Modifier.fillMaxWidth(), color, 13.sp, lineHeight = 19.sp,
        textAlign = if (center) TextAlign.Center else TextAlign.Start)
}

@Composable
internal fun Heading(value: String) {
    Text(value, color = Navy, fontSize = 18.sp, fontWeight = FontWeight.Bold)
}

@Composable
internal fun CopyInviteCode(code: String, compact: Boolean = false) {
    val context = LocalContext.current
    var copied by rememberSaveable(code) { mutableStateOf(false) }
    val tint = if (copied) Green else Blue
    TextButton(
        onClick = {
            context.getSystemService(ClipboardManager::class.java)
                .setPrimaryClip(ClipData.newPlainText("NearTrack invite code", code))
            copied = true
        },
        modifier = (if (compact) Modifier else Modifier.fillMaxWidth().heightIn(min = 52.dp))
            .semantics { liveRegion = LiveRegionMode.Polite },
        shape = RoundedCornerShape(16.dp),
        border = if (compact) null else BorderStroke(1.dp, if (copied) Green else Color(0xFFB7D6FF)),
        colors = ButtonDefaults.textButtonColors(contentColor = tint, containerColor = when {
            copied -> Color(0xFFE6F8EF)
            compact -> Color.Transparent
            else -> Color.White
        })
    ) {
        Icon(if (copied) Icons.Outlined.Check else Icons.Outlined.ContentCopy, null, Modifier.size(20.dp))
        Spacer(Modifier.width(5.dp))
        Text(if (copied) "Copied" else if (compact) "Copy code" else "Copy Invite Code", fontSize = 14.sp, fontWeight = FontWeight.SemiBold)
    }
}

@Composable
internal fun Action(label: String, modifier: Modifier = Modifier, outline: Boolean = false,
                    enabled: Boolean = true, icon: ImageVector? = null, click: () -> Unit) {
    Button(click, modifier.fillMaxWidth().heightIn(min = 52.dp), enabled = enabled,
        shape = RoundedCornerShape(16.dp), contentPadding = PaddingValues(6.dp, 9.dp),
        border = if (outline) BorderStroke(1.dp, Color(0xFFB7D6FF)) else null,
        colors = ButtonDefaults.buttonColors(containerColor = if (outline) Color.White else Accent,
            contentColor = if (outline) Blue else Color.White)) {
        if (icon != null) {
            Icon(icon, null, Modifier.size(20.dp))
            Spacer(Modifier.width(5.dp))
        }
        Text(label, fontSize = 14.sp, lineHeight = 17.sp, fontWeight = FontWeight.SemiBold,
            textAlign = TextAlign.Center)
    }
}

@Composable
internal fun Tile(title: String, detail: String, icon: ImageVector? = null, initial: String? = null,
                  tinted: Boolean = false, active: Boolean = false, highlighted: Boolean = false, click: (() -> Unit)? = null) {
    Row(Modifier.fillMaxWidth().heightIn(min = 66.dp).clip(CardShape)
        .background(if (tinted) Mist else Color.White).border(1.dp, if(highlighted) Color(0xFF83B5F2) else if(tinted) Mist else Line, CardShape)
        .then(if (click == null) Modifier else Modifier.clickable(onClick = click))
        .padding(horizontal=14.dp, vertical=if(highlighted) 9.dp else 12.dp), verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp)) {
        if (icon != null || initial != null) Box(Modifier.size(46.dp)
            .background(Mist, if (initial == null) RoundedCornerShape(15.dp) else CircleShape),
            contentAlignment = Alignment.Center) {
            if (icon != null) Icon(icon, null, Modifier.size(if (tinted) 34.dp else 27.dp), tint = Blue)
            else Text(initial.orEmpty(), color = Blue, fontWeight = FontWeight.Bold)
        }
        Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(3.dp)) {
            Text(title, color = Navy, fontWeight = FontWeight.Bold, fontSize = if(highlighted) 17.sp else 15.sp,lineHeight=19.sp)
            if(detail.isNotEmpty()) Text(detail, color = if (active) Green else InkLight, fontSize = 12.sp, lineHeight = 16.sp)
        }
        if (click != null) Icon(Icons.Outlined.ChevronRight, null, tint = Blue)
    }
}

@Composable
internal fun Hero(icon: ImageVector, title: String, caption: String, success: Boolean = false) {
    Column(Modifier.fillMaxWidth().padding(vertical = 14.dp), horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Box(Modifier.size(if(success) 116.dp else 100.dp).background(if (success) Color(0xFFDDF4EA) else Mist,
            if (success) CircleShape else RoundedCornerShape(31.dp)), contentAlignment = Alignment.Center) {
            Icon(icon, null, Modifier.size(51.dp), tint = if (success) Green else Blue)
        }
        Text(title, fontSize = 21.sp, color = Navy, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center)
        Box(Modifier.padding(horizontal=24.dp)){Note(caption, true)}
    }
}

@Composable
internal fun PeopleGrid(profile: Profile, others: List<CircleMember>, active: Set<String>, sharing: Boolean,
                        self: () -> Unit, member: (String) -> Unit, invite: () -> Unit) {
    val items = listOf(CircleMember("", profile.name + " (You)", profile.role)) + others + listOf(null)
    items.chunked(4).forEach { group ->
        Row(Modifier.fillMaxWidth()) {
            group.forEach { person ->
                val mine = person?.uid == ""
                Column(Modifier.weight(1f).clip(RoundedCornerShape(6.dp)).clickable {
                    when {
                        person == null -> invite()
                        mine -> self()
                        else -> member(person.uid)
                    }
                }, horizontalAlignment = Alignment.CenterHorizontally) {
                    Box(Modifier.size(52.dp).background(if (person == null) Color.White else Mist, CircleShape)
                        .border(1.dp, if (person == null) Color.Transparent else Line, CircleShape),
                        contentAlignment = Alignment.Center) {
                        if (person == null) {
                            Canvas(Modifier.fillMaxSize()){
                                drawCircle(Color(0xFF83B5F2),radius=size.minDimension/2-1.dp.toPx(),
                                    style=androidx.compose.ui.graphics.drawscope.Stroke(width=1.dp.toPx(),
                                        pathEffect=androidx.compose.ui.graphics.PathEffect.dashPathEffect(floatArrayOf(4.dp.toPx(),3.dp.toPx()))))
                            }
                            Icon(Icons.Outlined.Add,null,tint=Blue)
                        }
                        else if (mine && profile.photo != null) Portrait(profile)
                        else Text(person.name.take(1).uppercase(), color = Blue, fontSize = 19.sp)
                        if (if (mine) sharing else person?.uid in active)
                            Box(Modifier.align(Alignment.BottomEnd).size(15.dp).background(Green,CircleShape)
                                .border(2.dp, Color.White, CircleShape))
                    }
                    Text(person?.name ?: "Add member", color = if (person == null) Blue else Navy,
                        modifier=Modifier.padding(top=4.dp,start=2.dp,end=2.dp),textAlign=TextAlign.Center,fontWeight=FontWeight.SemiBold,fontSize = 11.sp, lineHeight=14.sp,maxLines = 2, overflow = TextOverflow.Ellipsis)
                }
            }
            if (group.size < 4) Spacer(Modifier.weight((4-group.size).toFloat()))
        }
    }
}

internal fun Modifier.previewClip() = clip(CardShape).background(Color(0xFFDEEBF7))

@Composable
internal fun SharingBadge(sharing: Boolean) {
    Row(Modifier.padding(12.dp).background(Color.White, CircleShape).padding(9.dp, 4.dp),
        verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
        Box(Modifier.size(8.dp).background(if (sharing) Green else InkLight, CircleShape))
        Text(if (sharing) "Sharing on" else "Sharing off", color = Navy, fontSize = 11.sp, lineHeight = 16.sp)
    }
}

@Composable
@OptIn(ExperimentalMaterial3Api::class)
internal fun FamilyMap(token: String?, profile: Profile, sharing: Boolean, others: List<CircleMember>,
                       devices: Map<String, FamilyLocation>, height: Int = 240,
                       openProfile: ((String?) -> Unit)? = null) {
    // Keep the selected identities stable as incoming reports move the pins.
    var selected by remember { mutableStateOf<List<String?>>(emptyList()) }
    val visible = selected.filter { id -> id == null || others.any { it.uid == id } }
    if (visible.isNotEmpty() && openProfile != null) {
        ModalBottomSheet(onDismissRequest = { selected = emptyList() },
            containerColor = Color.White, sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)) {
            Column(Modifier.fillMaxWidth().verticalScroll(rememberScrollState())
                .padding(horizontal = 22.dp).padding(bottom = 24.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)) {
                if (visible.size > 1) Heading("People at this location")
                visible.forEach { id ->
                    val self = id == null
                    val name = if (self) profile.name + " (You)" else others.first { it.uid == id }.name
                    val report = id?.let { devices[it] }
                    val active = if (self) sharing else report != null
                    Row(verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(14.dp)) {
                        Box(Modifier.size(56.dp).background(Mist, CircleShape), contentAlignment = Alignment.Center) {
                            Text(name.take(1).uppercase(), color = Blue, fontSize = 24.sp, fontWeight = FontWeight.Bold)
                        }
                        Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Text(name, color = Navy, fontSize = 21.sp, fontWeight = FontWeight.Bold)
                            Text(when {
                                active -> "Location sharing on"
                                self -> "Location sharing off"
                                else -> "Location unavailable"
                            }, color = if (active) Green else InkLight, fontSize = 14.sp)
                        }
                    }
                    if (report != null) {
                        Row(verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            Icon(Icons.Outlined.Schedule, null, tint = Blue)
                            Text("Updated " + report.updateLabel(), color = InkLight, fontSize = 15.sp)
                        }
                    }
                    Action(if (self) "View my profile" else "View profile") {
                        selected = emptyList()
                        openProfile(id)
                    }
                }
            }
        }
    }
    val pins = others.mapNotNull { person ->
        devices[person.uid]?.point?.let { it to Profile(person.name, person.role, 0, null) }
    }.groupBy({ it.first }, { it.second }).mapValues { (_, people) ->
        people.first().copy(name = people.joinToString(" · ") { it.name })
    }
    BoxWithConstraints(Modifier.fillMaxWidth()) {
      val mapHeight=(maxWidth * (height / 350f)).coerceIn(174.dp,height.dp)
      Box(Modifier.fillMaxWidth().height(mapHeight).previewClip()) {
        UserLocationMap(token, Modifier.matchParentSize(),
            dashboardProfile = profile.copy(name = profile.name + " (You)"), familyPins = pins,
            onPerson = if (openProfile == null) null else { point, includeSelf ->
                selected = buildList<String?> {
                    if (includeSelf) add(null)
                    others.filter { devices[it.uid]?.point == point }.forEach { add(it.uid) }
                }
            })
        SharingBadge(sharing)
      }
    }
}

@Composable
internal fun FamilyActions(connected: Boolean, invite: () -> Unit, secondary: () -> Unit) {
    BoxWithConstraints(Modifier.fillMaxWidth()) {
        val label = if (connected) "Sharing" else "Join Family"
        if (maxWidth.value < 310f * androidx.compose.ui.platform.LocalDensity.current.fontScale) {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Action("Invite Members", icon = Icons.Outlined.PersonAdd, click = invite)
                Action(label, outline = true, click = secondary)
            }
        } else {
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                Action("Invite Members", Modifier.weight(1f), icon = Icons.Outlined.PersonAdd, click = invite)
                Action(label, Modifier.weight(1f), true, click = secondary)
            }
        }
    }
}

@Composable
internal fun ScanFrame(modifier:Modifier) {
    Box(modifier.fillMaxWidth().clip(RoundedCornerShape(24.dp)).background(Color(0xFF23384B)),contentAlignment=Alignment.Center){
        Box(Modifier.fillMaxWidth(.72f).aspectRatio(1f).clip(CardShape).background(Color(0xFF354E65)),contentAlignment=Alignment.Center){
            Canvas(Modifier.fillMaxSize().padding(18.dp)){
                val edge=20.dp.toPx()
                val tint=Color(0xFF85C2FD)
                for(x in listOf(0f,size.width)) for(y in listOf(0f,size.height)){
                    val start=androidx.compose.ui.geometry.Offset(x,y)
                    drawLine(tint,start,start.copy(x=x+if(x==0f)edge else -edge),4.dp.toPx())
                    drawLine(tint,start,start.copy(y=y+if(y==0f)edge else -edge),4.dp.toPx())
                }
                drawLine(tint,center.copy(x=4f),center.copy(x=size.width-4f),1.dp.toPx())
            }
            Text("Open camera to scan",Modifier.padding(top=40.dp),color=Color.White,fontSize=13.sp)
        }
    }
}
