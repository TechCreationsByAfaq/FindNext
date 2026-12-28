package com.findnext.app

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.ChevronRight
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable internal fun ExploreScreen(
    saved: Spot?, show: (Spot) -> Unit, family: () -> Unit, location: () -> Unit,
    alerts: () -> Unit, settings: () -> Unit, pin: () -> Unit, share: () -> Unit
) {
    var options by remember { mutableStateOf(false) }
    if (options && saved != null) AlertDialog(onDismissRequest = { options = false },
        title = { Text("Pin Location") }, text = { Text("Saved pin · ${saved.title}") },
        confirmButton = { TextButton({ options = false; show(saved) }) { Text("View saved pin") } },
        dismissButton = { TextButton({ options = false; pin() }) { Text("Pin a new location") } })
    BoxWithConstraints(Modifier.fillMaxSize().background(Color(0xFFEEF5FC)), contentAlignment = Alignment.TopCenter) {
        val compact = maxHeight < 680.dp
        Column(Modifier.widthIn(max = 540.dp).fillMaxWidth().verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp, vertical = if (compact) 10.dp else 16.dp),
            verticalArrangement = Arrangement.spacedBy(if (compact) 8.dp else 11.dp)) {
            Column(Modifier.padding(start = 4.dp, bottom = if (compact) 4.dp else 9.dp)) {
                Text("Explore", color = Color(0xFF142B43), fontWeight = FontWeight.Bold,
                    fontSize = 30.sp, lineHeight = 36.sp)
                Text("Family and map tools", color = Color(0xFF647487), fontSize = 14.sp)
            }
            @Composable fun item(icon: Int, title: String, description: String, click: () -> Unit) {
                Surface(onClick = click, modifier = Modifier.fillMaxWidth().heightIn(min = if (compact) 68.dp else 74.dp),
                    shape = RoundedCornerShape(18.dp), color = Color.White,
                    border = BorderStroke(1.dp, Color(0xFFDBE5EF))) {
                    Row(Modifier.padding(horizontal = 12.dp, vertical = 9.dp),
                        horizontalArrangement = Arrangement.spacedBy(12.dp), verticalAlignment = Alignment.CenterVertically) {
                        Box(Modifier.size(46.dp).background(Color(0xFFE2EFFC), RoundedCornerShape(14.dp)),
                            contentAlignment = Alignment.Center) { Image(painterResource(icon), null) }
                        Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                            Text(title, fontSize = 16.sp, lineHeight = 20.sp, fontWeight = FontWeight.Bold, color = Color(0xFF142B43))
                            Text(description, fontSize = 11.5.sp, lineHeight = 15.sp, color = Color(0xFF647487))
                        }
                        Icon(Icons.Outlined.ChevronRight, null, tint = Color(0xFF2875C7))
                    }
                }
            }
            item(R.drawable.ex_family, "Family View", "See locations your family has shared.", family)
            item(R.drawable.ex_pin, "My Location", "View your location and coordinates.", location)
            item(R.drawable.ex_bell, "Places & Alerts", "Arrival and departure alerts.", alerts)
            item(R.drawable.ex_gear, "Settings", "Manage language, privacy and more.", settings)
            item(R.drawable.ex_plus, "Pin Location", "Save a new point on the map.") {
                if (saved == null) pin() else options = true
            }
            item(R.drawable.ex_share, "Sharing Settings", "Control who can see your location.", share)
        }
    }
}