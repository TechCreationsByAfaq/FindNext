package com.findnext.app

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Close
import androidx.compose.material.icons.outlined.Edit
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await

internal fun limitCircleName(value: String): String {
    val line = value.replace(Regex("[\\r\\n\\t]+"), " ")
    return line.substring(0, line.offsetByCodePoints(0, minOf(30, line.codePointCount(0, line.length))))
}

@Composable
internal fun EditCircleName(initial: String, sharedId: String?, dismiss: () -> Unit,
    save: (String?) -> Unit) {
    var text by rememberSaveable { mutableStateOf(limitCircleName(initial)) }
    var busy by remember { mutableStateOf(false) }
    var failed by remember { mutableStateOf(false) }
    val scope = rememberCoroutineScope()
    val ink = Color(0xFF142B42)
    val blue = Color(0xFF317AC8)
    val muted = Color(0xFF607589)
    val name = text.trim()
    val allowed = name.isNotBlank() && !busy
    fun submit() {
        if (!allowed) return
        if (sharedId == null) { save(name); return }
        busy = true
        failed = false
        scope.launch {
            try {
                val db = FirebaseFirestore.getInstance()
                val ref = db.collection("findnextCircles").document(sharedId)
                db.runTransaction { transaction ->
                    val current = transaction.get(ref)
                    val uid = com.google.firebase.auth.FirebaseAuth.getInstance().currentUser?.uid
                    check(uid != null && current.getString("ownerUid") == uid && current.getBoolean("closing") != true)
                    transaction.update(ref, "circleName", name)
                    Unit
                }.await()
                save(null)
            } catch (e: CancellationException) { throw e }
            catch (_: Exception) { failed = true }
            finally { busy = false }
        }
    }
    Dialog(onDismissRequest = { if (!busy) dismiss() }) {
        Surface(Modifier.widthIn(max = 320.dp).fillMaxWidth(), color = Color.White,
            shape = RoundedCornerShape(24.dp)) {
            Column(Modifier.verticalScroll(rememberScrollState()).padding(20.dp)) {
                Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween) {
                    Box(Modifier.size(44.dp).background(Color(0xFFE5F0FC), CircleShape), contentAlignment = Alignment.Center) {
                        Icon(Icons.Outlined.Edit, null, tint = blue)
                    }
                    IconButton(dismiss, enabled = !busy) { Icon(Icons.Outlined.Close, "Close", tint = muted) }
                }
                Spacer(Modifier.height(6.dp))
                Text("Edit Circle Name", fontWeight = FontWeight.Bold, fontSize = 22.sp, color = ink)
                Spacer(Modifier.height(4.dp))
                Text(if (sharedId != null) "Give your family circle a name that everyone can recognize."
                    else "Choose a name for your circle on this phone.",
                    fontSize = 13.sp, lineHeight = 18.sp, color = muted)
                Spacer(Modifier.height(12.dp))
                Text("Circle name", fontWeight = FontWeight.SemiBold, fontSize = 13.sp, color = ink)
                Spacer(Modifier.height(6.dp))
                OutlinedTextField(text, { text = limitCircleName(it); failed = false },
                    Modifier.fillMaxWidth(), singleLine = true, enabled = !busy,
                    shape = RoundedCornerShape(12.dp),
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done),
                    keyboardActions = KeyboardActions(onDone = { submit() }),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = blue, unfocusedBorderColor = blue,
                        focusedContainerColor = Color(0xFFF7FBFF), unfocusedContainerColor = Color(0xFFF7FBFF)))
                Text("${text.codePointCount(0, text.length)}/30", Modifier.align(Alignment.End),
                    color = muted, fontSize = 11.sp)
                if (failed) {
                    Text("Could not update the shared name. Check your connection and circle permissions.", color = ink)
                    TextButton({ save(name) }, enabled = allowed) { Text("Save on this phone only") }
                }
                Spacer(Modifier.height(6.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    OutlinedButton(dismiss, Modifier.weight(1f), enabled = !busy, shape = RoundedCornerShape(11.dp),
                        border = BorderStroke(1.dp, Color(0xFFB8CEE3))) { Text("Cancel", color = blue) }
                    Button({ submit() }, Modifier.weight(1f), enabled = allowed, shape = RoundedCornerShape(11.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = blue)) {
                        Text(if (busy) "Saving…" else "Save", fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}
