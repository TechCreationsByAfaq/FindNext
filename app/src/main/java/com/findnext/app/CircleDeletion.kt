package com.findnext.app

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.selection.toggleable
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.google.firebase.firestore.FieldValue
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.Source
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await
import kotlinx.coroutines.withTimeoutOrNull

// Lock first so no new members can appear after the server roster is read.
// Keep the owner's membership until the final commit so cleanup can be resumed.
private suspend fun deleteFamilyCircle(db: FirebaseFirestore, id: String, uid: String) {
    val circle = db.collection("findnextCircles").document(id)
    db.runTransaction { tx ->
        val current = tx.get(circle)
        check(current.getString("ownerUid") == uid)
        if (current.getBoolean("closing") != true) tx.update(circle, "closing", true)
        Unit
    }.await()
    val members = circle.collection("members").get(Source.SERVER).await()
    for (member in members.documents) {
        if (member.id != uid) leaveCircle(db, id, member.id)
    }
    val blocks = circle.collection("removed").get(Source.SERVER).await()
    for (chunk in blocks.documents.chunked(15)) {
        val batch = db.batch()
        chunk.forEach { batch.delete(it.reference) }
        batch.commit().await()
    }
    // Avoid a local, unconfirmed membership removal dismissing the progress dialog.
    db.runTransaction { tx ->
        check(tx.get(circle).getBoolean("closing") == true)
        tx.delete(db.collection("findnextMemberships").document(uid))
        for (path in listOf("members", "locations", "signals")) tx.delete(circle.collection(path).document(uid))
        tx.delete(circle)
        tx.set(db.collection("findnextRetired").document(id), mapOf("at" to FieldValue.serverTimestamp()))
        Unit
    }.await()
}

@Composable
internal fun DeleteCircleControl(db: FirebaseFirestore, id: String, uid: String,
    closing: Boolean, sharing: Boolean, enabled: Boolean, onDeleted: () -> Unit) {
    val scope = rememberCoroutineScope()
    var show by remember(id, uid) { mutableStateOf(false) }
    var confirmed by remember(id, uid) { mutableStateOf(false) }
    var running by remember(id, uid) { mutableStateOf(false) }
    var error by remember(id, uid) { mutableStateOf<String?>(null) }
    val red = Color(0xFFB3261E)
    if (closing) Text("Deletion started. Finish deleting to release all memberships.")
    if (sharing) Text("Stop location sharing before deleting this circle.")
    OutlinedButton({
        confirmed = false
        show = true
    }, Modifier.fillMaxWidth(), enabled = enabled && !running && !sharing,
        colors = ButtonDefaults.outlinedButtonColors(contentColor = red)) {
        Text(if (closing) "Finish deleting circle" else "Delete circle")
    }
    error?.let { Text(it, color = red) }
    if (show) AlertDialog(
        onDismissRequest = { if (!running) show = false },
        title = { Text(if (closing) "Finish deleting circle?" else "Delete this circle?") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text("Everyone will lose access. All memberships and shared locations will be deleted. The invite code and QR will stop working. Accounts and personal profiles will stay intact.")
                if (running) {
                    LinearProgressIndicator(Modifier.fillMaxWidth())
                    Text("Deleting circle… Keep NearTrack open.")
                } else {
                    Row(Modifier.fillMaxWidth().toggleable(confirmed) { confirmed = it },
                        verticalAlignment = Alignment.CenterVertically) {
                        Checkbox(confirmed, onCheckedChange = null)
                        Spacer(Modifier.width(12.dp))
                        Text("I understand this cannot be undone.")
                    }
                }
            }
        },
        dismissButton = { TextButton({ show = false }, enabled = !running) { Text("Cancel") } },
        confirmButton = {
            Button({
                running = true
                error = null
                scope.launch {
                    try {
                        val done = withTimeoutOrNull(60000L) { deleteFamilyCircle(db, id, uid) }
                        if (done == null) error = "Deletion is taking longer than expected. Check your connection and retry."
                        else onDeleted()
                    } catch (e: CancellationException) { throw e }
                    catch (_: Exception) {
                        error = "Could not finish deletion. Check your connection and owner permissions, then retry."
                    } finally {
                        show = false
                        running = false
                    }
                }
            }, enabled = confirmed && enabled && !sharing && !running,
                colors = ButtonDefaults.buttonColors(containerColor = red)) { Text("Delete circle") }
        }
    )
}
