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
                         choose: () -> Unit, check: () -> Unit) {
    PageFrame("Phone Tracker") {
        Hero(Icons.Outlined.PhoneAndroid, "Find a connected phone",
            "Enter a family member’s phone number to check their shared location.")
        Heading("Country / region")
        Row(Modifier.fillMaxWidth().clip(CardShape).background(Color.White).clickable(onClick = choose)
            .padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
            Text(region.iso, Modifier.background(Mist, RoundedCornerShape(10.dp)).padding(8.dp), color = Blue)
            Text(region.label, Modifier.weight(1f).padding(start = 12.dp), color = Navy, fontWeight = FontWeight.SemiBold)
            Icon(Icons.Outlined.ExpandMore, null, tint = Blue)
        }
        Heading("Phone number")
        OutlinedTextField(number, { input -> change(input.filter { it in '0'..'9' }.take(15)) },
            prefix = { Text("+${region.dial}    ", color = Blue) }, placeholder = { Text("Enter mobile number") },
            singleLine = true, shape = CardShape, modifier = Modifier.fillMaxWidth().background(Color.White, CardShape),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone))
        Action("Check Location", enabled = region.number(number).length in 9..16, click = check)
        Tile("Location sharing required", "Only linked members who allow sharing can be located. Link a number in their member profile.",
            Icons.Outlined.VerifiedUser, tinted = true)
    }
}

@Composable
internal fun CountryPicker(current: String, back: () -> Unit, select: (String) -> Unit) {
    var query by rememberSaveable { mutableStateOf("") }
    var choice by rememberSaveable { mutableStateOf(current) }
    PageFrame("Select Country", back = back) {
        OutlinedTextField(query, { query = it }, singleLine = true, shape = CardShape,
            modifier = Modifier.fillMaxWidth().background(Color.White, CardShape),
            leadingIcon = { Icon(Icons.Outlined.Search, null) }, placeholder = { Text("Search country or code") })
        val matches = regions.filter { (it.iso + " " + it.label).contains(query.trim(), true) }
        if (matches.isEmpty()) Note("No matching countries.")
        matches.forEach { region ->
            Row(Modifier.fillMaxWidth().heightIn(min = 50.dp).clip(RoundedCornerShape(14.dp))
                .background(if (choice == region.iso) Mist else Color.White)
                .clickable { choice = region.iso }.padding(horizontal = 14.dp),
                verticalAlignment = Alignment.CenterVertically) {
                Text(region.iso, Modifier.width(46.dp), color = Blue, fontWeight = FontWeight.Bold)
                Text(region.name, Modifier.weight(1f), color = Navy, fontWeight = FontWeight.SemiBold)
                Text("+" + region.dial, color = Blue)
            }
        }
        Action("Done") { select(choice) }
    }
}

@Composable
internal fun PhoneAssociation(uid: String) {
    val context = LocalContext.current
    val prefs = remember { context.getSharedPreferences("findnext", android.content.Context.MODE_PRIVATE) }
    val key = "number.$uid"
    var linked by remember(uid) { mutableStateOf(prefs.getString(key, null)) }
    var editing by rememberSaveable(uid) { mutableStateOf(false) }
    var input by rememberSaveable(uid) { mutableStateOf("") }
    TextButton(onClick = { input = linked ?: "+"; editing = true }) {
        Text(linked?.let { "Edit linked number ••• " + it.takeLast(4) } ?: "Link phone number")
    }
    if (editing) {
        val valid = input.matches(Regex("\\+[1-9][0-9]{7,14}"))
        AlertDialog(onDismissRequest = { editing = false }, title = { Text("Link phone number") },
            text = {
                Column {
                    Note("Saved on this phone only. This is a personal label and does not verify the number or grant access.")
                    OutlinedTextField(input, { input = it.filter { c -> c == '+' || c in '0'..'9' }.take(16) },
                        singleLine = true, label = { Text("Number with country code") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone))
                    if (linked != null) TextButton(onClick = {
                        prefs.edit().remove(key).apply()
                        linked = null
                        editing = false
                    }) { Text("Unlink") }
                }
            },
            confirmButton = { TextButton(enabled = valid, onClick = {
                prefs.edit().putString(key, input).apply()
                linked = input
                editing = false
            }) { Text("Save") } },
            dismissButton = { TextButton(onClick = { editing = false }) { Text("Cancel") } })
    }
}
