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
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.Dp

private val destinations = listOf(Tab.Map, Tab.Family, Tab.Tracker, Tab.Explore)

internal fun Dp.pageInset() = when {
    this < 350.dp -> 12.dp
    this < 600.dp -> 20.dp
    else -> 28.dp
}

@Composable
internal fun AppWindow(tab: Tab?, choose: (Tab) -> Unit, content: @Composable ColumnScope.() -> Unit) {
    val keyboard = WindowInsets.ime.getBottom(LocalDensity.current) > 0
    BoxWithConstraints(Modifier.fillMaxSize().background(Color(0xFFF1F7FD)).safeDrawingPadding().imePadding()) {
        val rail = maxWidth >= 600.dp && maxWidth > maxHeight
        val show = tab != null && !keyboard
        Row(Modifier.fillMaxSize(), verticalAlignment = Alignment.CenterVertically) {
            if (show && rail) {
                Surface(Modifier.padding(8.dp).width(62.dp), shape = RoundedCornerShape(30.dp),
                    color = Color.White, border = BorderStroke(1.dp, Line)) {
                    Column(Modifier.verticalScroll(rememberScrollState()).selectableGroup().padding(5.dp),
                        verticalArrangement = Arrangement.spacedBy(5.dp)) {
                        destinations.forEach { item ->
                            NavItem(item, tab == item, true, Modifier.fillMaxWidth(), choose)
                        }
                    }
                }
            }
            Column(Modifier.weight(1f).fillMaxHeight(), horizontalAlignment = Alignment.CenterHorizontally) {
                content()
                if (show && !rail) BottomTabs(requireNotNull(tab), choose)
            }
        }
    }
}

@Composable
private fun BottomTabs(tab: Tab, choose: (Tab) -> Unit) {
    BoxWithConstraints(Modifier.widthIn(max = 580.dp).fillMaxWidth()) {
        val compact = maxWidth < 340.dp || LocalDensity.current.fontScale > 1.35f
        val inset = if (compact) 6.dp else 12.dp
        Surface(Modifier.fillMaxWidth().padding(horizontal = inset).padding(bottom = inset),
            shape = CircleShape, color = Color.White, shadowElevation = 2.dp,
            border = BorderStroke(1.dp, Line)) {
            Row(Modifier.selectableGroup().padding(5.dp), verticalAlignment = Alignment.CenterVertically) {
                destinations.forEach { item ->
                    NavItem(item, tab == item, compact, Modifier.weight(if (!compact && item == Tab.Tracker) 1.22f else 1f), choose)
                }
            }
        }
    }
}

@Composable
private fun NavItem(item: Tab, selected: Boolean, compact: Boolean, modifier: Modifier, choose: (Tab) -> Unit) {
    val tint = if (selected) Color(0xFF206CF2) else InkLight
    Column(modifier.heightIn(min = if (compact) 48.dp else 58.dp).clip(CircleShape)
        .background(if (selected) Mist else Color.Transparent)
        .selectable(selected, role = Role.Tab) { choose(item) },
        verticalArrangement = Arrangement.Center, horizontalAlignment = Alignment.CenterHorizontally) {
        val icon = when (item) {
            Tab.Map -> Icons.Outlined.Map
            Tab.Family -> Icons.Outlined.People
            Tab.Tracker -> Icons.Outlined.PhoneAndroid
            else -> Icons.Outlined.Explore
        }
        Icon(icon, if (compact) item.label else null, Modifier.size(24.dp), tint = tint)
        if (!compact) {
            Spacer(Modifier.height(4.dp))
            Text(item.label, color = tint, fontSize = 11.sp, lineHeight = 14.sp,
                fontWeight = FontWeight.Bold, textAlign = TextAlign.Center)
        }
    }
}
