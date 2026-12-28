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

internal data class Region(val iso: String, val name: String, val dial: String) {
    val label get() = "$name (+$dial)"
    fun number(input: String): String {
        val digits = input.filter { it in '0'..'9' }
        return if (input.trimStart().startsWith("+")) "+$digits" else "+$dial" + digits.trimStart('0')
    }
    fun mask(input: String) = "+$dial ••• ••• " + number(input).takeLast(4)
}

internal val regions = listOf(
    Region("PK","Pakistan","92"), Region("US","United States","1"),
    Region("GB","United Kingdom","44"), Region("IN","India","91"),
    Region("AE","United Arab Emirates","971"), Region("SA","Saudi Arabia","966"),
    Region("BD","Bangladesh","880"), Region("DE","Germany","49"), Region("FR","France","33")
)

@Composable
internal fun NumberEntry(region: Region, number: String, change: (String) -> Unit,
                         choose: () -> Unit, share: () -> Unit, check: () -> Unit) {
    PageFrame("Phone Tracker") {
        Hero(Icons.Outlined.PhoneAndroid, "Find a connected phone",
            "Enter a family member’s phone number to check their shared location.")
        Text("Country / region",color=Navy,fontSize=15.sp,fontWeight=FontWeight.Bold)
        Row(Modifier.fillMaxWidth().clip(CardShape).background(Color.White).border(1.dp,Color(0xFFB7D6FF),CardShape).clickable(onClick = choose)
            .padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
            CountryBadge(region.iso, false)
            Text(region.label, Modifier.weight(1f).padding(start = 12.dp), color = Navy, fontWeight = FontWeight.SemiBold)
            Icon(Icons.Outlined.ExpandMore, null, tint = Blue)
        }
        Text("Phone number",color=Navy,fontSize=15.sp,fontWeight=FontWeight.Bold)
        OutlinedTextField(number, { input -> change(input.filter { it in '0'..'9' }.take(15)) },
            prefix = { Text("+${region.dial}    ", color = Blue) }, placeholder = { Text("Enter mobile number") },
            singleLine = true, colors=fieldColors(), shape = CardShape, modifier = Modifier.fillMaxWidth().background(Color.White, CardShape),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone))
        Action("Check Location", enabled = region.number(number).length in 9..16, click = check)
        Tile("Location sharing required", "Only members who opt in appear here. Tap to share your number and location.",
            Icons.Outlined.VerifiedUser, tinted = true,click=share)
    }
}

@Composable
internal fun CountryPicker(current: String, back: () -> Unit, select: (String) -> Unit) {
    var query by rememberSaveable { mutableStateOf("") }
    var choice by rememberSaveable { mutableStateOf(current) }
    Column(Modifier.fillMaxSize().padding(horizontal=20.dp,vertical=14.dp),
        verticalArrangement=Arrangement.spacedBy(10.dp)){
        Row(verticalAlignment=Alignment.CenterVertically){
            IconButton(back,Modifier.size(36.dp)){
                Icon(Icons.Outlined.ChevronLeft,"Back",Modifier.size(30.dp),tint=Blue)
            }
            Text("Select Country",fontSize=24.sp,fontWeight=FontWeight.Bold,color=Navy)
        }
        OutlinedTextField(query, { query = it }, singleLine = true, colors=fieldColors(), shape = CardShape,
            modifier = Modifier.fillMaxWidth().background(Color.White, CardShape),
            leadingIcon = { Icon(Icons.Outlined.Search, null) }, placeholder = { Text("Search country or code") })
        val matches = regions.filter { (it.iso + " " + it.label).contains(query.trim(), true) }
        Column(Modifier.weight(1f).verticalScroll(rememberScrollState()),verticalArrangement=Arrangement.spacedBy(10.dp)){
        if (matches.isEmpty()) Note("No matching countries.")
        matches.forEach { region ->
            Row(Modifier.fillMaxWidth().heightIn(min = 54.dp).clip(RoundedCornerShape(14.dp))
                .background(if (choice == region.iso) Mist else Color.White)
                .clickable { choice = region.iso }.padding(horizontal = 14.dp),
                verticalAlignment = Alignment.CenterVertically) {
                CountryBadge(region.iso,choice==region.iso)
                Spacer(Modifier.width(12.dp))
                Text(region.name, Modifier.weight(1f), color = Navy,fontSize=14.sp, fontWeight = FontWeight.SemiBold)
                Text("+" + region.dial, color = Blue, fontWeight=FontWeight.Bold)
            }
        }
        }
        Action("Done") { select(choice) }
    }
}


@Composable
internal fun fieldColors()=OutlinedTextFieldDefaults.colors(
    unfocusedBorderColor=Color(0xFFB7D6FF),focusedBorderColor=Blue,
    unfocusedTextColor=Navy,focusedTextColor=Navy,
    unfocusedPlaceholderColor=InkLight,focusedPlaceholderColor=InkLight
)

@Composable
private fun CountryBadge(code:String, selected:Boolean) {
    Box(Modifier.size(36.dp,34.dp).background(if(selected) Color.White else Mist,RoundedCornerShape(10.dp)),
        contentAlignment=Alignment.Center) {
        Text(code,color=Blue,fontSize=11.sp,fontWeight=FontWeight.Bold)
    }
}
