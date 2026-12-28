package com.findnext.app

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Intent
import android.graphics.Bitmap
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Groups
import androidx.compose.material.icons.rounded.QrCodeScanner
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import com.google.firebase.FirebaseNetworkException
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseAuthWeakPasswordException
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.firestore.FirebaseFirestore


import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await

internal data class CircleMember(val uid: String, val name: String, val role: String)
internal data class CircleState(
    val ownerUid:String?=null,
    val displayName: String? = null,
    val closing: Boolean = false,
    val loaded: Boolean = false,
    val code: String? = null,
    val members: List<CircleMember> = emptyList(),
    val error: String? = null
)

@Composable
internal fun rememberFirebaseUser(auth: FirebaseAuth): FirebaseUser? {
    var user by remember(auth) { mutableStateOf(auth.currentUser) }
    DisposableEffect(auth) {
        val listener = FirebaseAuth.AuthStateListener { user = it.currentUser }
        auth.addAuthStateListener(listener)
        onDispose { auth.removeAuthStateListener(listener) }
    }
    return user
}

@Composable
internal fun rememberCircle(db: FirebaseFirestore, uid: String?): CircleState {
    var circle by remember(db, uid) { mutableStateOf(CircleState(loaded = uid == null)) }
    DisposableEffect(db, uid) {
        val registration = uid?.let {
            db.collection("findnextMemberships").document(it).addSnapshotListener { snapshot, error ->
                circle = if (error == null) CircleState(loaded = true, code = snapshot?.getString("circleId"))
                else CircleState(error = "Could not load your circle. Check your connection and try reopening the app.")
            }
        }
        onDispose { registration?.remove() }
    }
    val code = circle.code
    var members by remember(db, uid, code) { mutableStateOf(emptyList<CircleMember>()) }
    var memberError by remember(db, uid, code) { mutableStateOf<String?>(null) }
    DisposableEffect(db, uid, code) {
        val registration = code?.let {
            db.collection("findnextCircles").document(it).collection("members")
                .addSnapshotListener { snapshot, error ->
                    memberError = if (error == null) null else "Could not load circle members."
                    members = snapshot?.documents.orEmpty().mapNotNull { doc ->
                        val name = doc.getString("name") ?: return@mapNotNull null
                        CircleMember(doc.id, name, doc.getString("role").orEmpty())
                    }.sortedBy { member -> member.name.lowercase() }
                }
        }
        onDispose { registration?.remove() }
    }
    var closing by remember(db, uid, code) { mutableStateOf(false) }
    var ownerError by remember(db, uid, code) { mutableStateOf<String?>(null) }
    var sharedName by remember(db, uid, code) { mutableStateOf<String?>(null) }
    var owner by remember(db, uid, code){mutableStateOf<String?>(null)}
    DisposableEffect(db,uid,code){
        val listener=code?.let { db.collection("findnextCircles").document(it).addSnapshotListener { snap,error ->
            owner=snap?.getString("ownerUid")
            sharedName = snap?.getString("circleName")?.takeIf { it.isNotBlank() }
            closing = snap?.getBoolean("closing") == true
                ownerError = if (error == null) null else "Could not load circle owner."
         } }
        onDispose { listener?.remove() }
    }
    return circle.copy(displayName = sharedName, closing = closing, ownerUid=owner,members = members, error = circle.error ?: memberError ?: ownerError)
}

internal class CircleFailure(val explanation:String, cause:Throwable?=null):Exception(explanation,cause)

internal suspend fun saveMembership(
    db: FirebaseFirestore,
    uid: String,
    profile: Profile,
    inviteCode: String?
): String {
    val fields = memberFields(profile.name,profile.role)
    val circles = db.collection("findnextCircles")
    val circle = if (inviteCode == null) circles.document()
        else circles.document(requireNotNull(inviteCodeFrom(inviteCode)))
    val membership = db.collection("findnextMemberships").document(uid)
    val member = circle.collection("members").document(uid)
    val stage = java.util.concurrent.atomic.AtomicReference("membership lookup")
    try {
    db.runTransaction { transaction ->
        stage.set("membership lookup")
        if(transaction.get(membership).exists()) throw CircleFailure("You already belong to a circle.")
        stage.set(if(inviteCode==null) "circle creation" else "joining the circle")
        if (inviteCode == null) transaction.set(circle, mapOf("ownerUid" to uid))
        transaction.set(membership, mapOf("circleId" to circle.id))
        transaction.set(member, fields)
        Unit
    }.await()
    } catch(e:kotlinx.coroutines.CancellationException){ throw e }
    catch(e:Exception) {
        val causes=generateSequence<Throwable>(e){it.cause}.take(8).toList()
        causes.filterIsInstance<CircleFailure>().firstOrNull()?.let{throw it}
        val code=causes.filterIsInstance<com.google.firebase.firestore.FirebaseFirestoreException>()
            .firstOrNull()?.code?.name ?: e.javaClass.simpleName
        android.util.Log.w("FindNextCircle","Failed at ${stage.get()}: $code")
        val hint=when(code){
            "PERMISSION_DENIED" -> "Firestore denied this request. Check circle access rules."
            "UNAUTHENTICATED" -> "Sign in again and retry."
            "UNAVAILABLE","DEADLINE_EXCEEDED" -> "Firestore is temporarily unreachable. Please retry."
            "RESOURCE_EXHAUSTED" -> "Firestore has reached a usage limit."
            else -> "Unable to complete this request."
        }
        throw CircleFailure("${stage.get().replaceFirstChar{it.uppercase()}} failed ($code). $hint",e)
    }
    return circle.id
}

@Composable
internal fun FamilyAccountContent(
    profile: Profile,
    auth: FirebaseAuth,
    db: FirebaseFirestore,
    user: FirebaseUser?,
    circle: CircleState, sharing: Boolean
) {
    val scope = rememberCoroutineScope()
    val context = LocalContext.current
    var busy by remember { mutableStateOf(false) }
    var feedback by remember { mutableStateOf<String?>(null) }
    var joinCode by rememberSaveable(user?.uid) { mutableStateOf("") }

    val scan = rememberInviteScanner({ feedback = it }) {
        joinCode = it
        feedback = "Invite code scanned. Tap Join circle to continue."
    }

    fun submit(failureMessage: String, action: suspend () -> Unit) {
        if (busy) return
        busy = true
        feedback = null
        scope.launch {
            try {
                action()
            } catch (cancelled: CancellationException) {
                throw cancelled
            } catch (_: FirebaseNetworkException) {
                feedback = "Check your connection and try again."
            } catch (_: FirebaseAuthWeakPasswordException) {
                feedback = "Choose a password that meets the project's password policy."
            } catch (_: Exception) {
                feedback = failureMessage
            } finally {
                busy = false
            }
        }
    }

    Surface(Modifier.fillMaxWidth(), color = Blue, shape = CardShape) {
        Row(Modifier.padding(17.dp), verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(15.dp)) {
            Icon(Icons.Rounded.Groups, null, Modifier.size(46.dp), tint = Color.White)
            Text("Family circle", color = Color.White, fontWeight = FontWeight.ExtraBold)
        }
    }

    if (user == null) {
        var creating by rememberSaveable { mutableStateOf(false) }
        var email by rememberSaveable { mutableStateOf("") }
        var password by remember { mutableStateOf("") }
        CardBox(Modifier.fillMaxWidth()) {
            Text(if (creating) "Create an account" else "Sign in to your circle", fontWeight = FontWeight.Bold)
            OutlinedTextField(email, { email = it }, Modifier.fillMaxWidth(), label = { Text("Email") },
                singleLine = true, enabled = !busy, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email))
            OutlinedTextField(password, { password = it }, Modifier.fillMaxWidth(), label = { Text("Password") },
                singleLine = true, enabled = !busy, visualTransformation = PasswordVisualTransformation(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password))
            Spacer(Modifier.height(12.dp))
            Primary(if (creating) "Create account" else "Sign in", Modifier.fillMaxWidth(),
                enabled = !busy && email.isNotBlank() && password.isNotEmpty()) {
                submit(if (creating) "Could not create the account. Check your email and password."
                    else "Could not sign in. Check your email and password.") {
                    if (creating) auth.createUserWithEmailAndPassword(email.trim(), password).await()
                    else auth.signInWithEmailAndPassword(email.trim(), password).await()
                    password = ""
                }
            }
            TextButton(onClick = { creating = !creating; password = ""; feedback = null }, enabled = !busy) {
                Text(if (creating) "Use an existing account" else "Create an account")
            }
            if (!creating) {
                TextButton(enabled = !busy && email.isNotBlank(), onClick = {
                    submit("Could not send the reset request. Check your email and try again.") {
                        auth.sendPasswordResetEmail(email.trim()).await()
                        feedback = "If an account exists for that email, check your inbox for a reset link."
                    }
                }) { Text("Reset password") }
            }
        }
    } else {
        Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
            Caption(user.email.orEmpty(), Modifier.weight(1f))
            TextButton(onClick = { auth.signOut(); feedback = null }, enabled = !busy && !sharing) { Text("Sign out") }
        }
        val code = circle.code
        when {
            code != null -> {
                if (circle.closing) Caption("This circle is being deleted. Invitations and sharing are disabled.")
                else CardBox(Modifier.fillMaxWidth()) {
                    Text("Invite code", fontWeight = FontWeight.Bold)
                    Text(code)
                    inviteCodeFrom(code)?.let { InviteQrCode(it) }
                    Caption("Show the QR code or share the invite code with someone you want to join.")
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        TextButton(onClick = {
                            context.getSystemService(ClipboardManager::class.java)
                                .setPrimaryClip(ClipData.newPlainText("NearTrack invite code", code))
                            feedback = "Invite code copied."
                        }) { Text("Copy code") }
                        TextButton(onClick = {
                            val intent = Intent(Intent.ACTION_SEND).setType("text/plain")
                                .putExtra(Intent.EXTRA_TEXT, "Join my NearTrack circle with this code: $code")
                            context.startActivity(Intent.createChooser(intent, "Share invite code"))
                        }) { Text("Share code") }
                    }
                }
                Text("Members", fontWeight = FontWeight.Bold)
                circle.members.forEach { member ->
                    CardBox(Modifier.fillMaxWidth()) {
                        Text(if (member.uid == user.uid) "${member.name} (You)" else member.name,
                            fontWeight = FontWeight.Bold)
                        Caption(member.role)
                        if (circle.ownerUid == user.uid && member.uid != user.uid && !circle.closing) {
                            var remove by remember(code, member.uid) { mutableStateOf(false) }
                            TextButton({ remove = true }, enabled = !busy) { Text("Remove member") }
                            if (remove) AlertDialog(
                                onDismissRequest = { remove = false },
                                title = { Text("Remove ${member.name}?") },
                                text = { Text("Their shared location will be deleted. This account cannot rejoin with the same invite.") },
                                dismissButton = { TextButton({ remove = false }) { Text("Cancel") } },
                                confirmButton = { TextButton({
                                    remove = false
                                    submit("Could not remove member.") { removeMember(db, code, member.uid) }
                                }, enabled = !busy) { Text("Remove") } })
                        }
                    }
                }
                if (circle.ownerUid == user.uid) {
                    DeleteCircleControl(db, code, user.uid, circle.closing, sharing, !busy) {
                        feedback = "Circle deleted."
                    }
                }
            }
            circle.loaded -> {
                Primary("Create circle", Modifier.fillMaxWidth(), enabled = !busy) {
                    submit("Could not create a circle. Check your connection and try again.") {
                        saveMembership(db, user.uid, profile, null)
                    }
                }
                CardBox(Modifier.fillMaxWidth()) {
                    val validCode = inviteCodeFrom(joinCode)
                    OutlinedTextField(joinCode, { joinCode = it.trim() }, Modifier.fillMaxWidth(),
                        label = { Text("Invite code") }, singleLine = true, enabled = !busy)
                    Spacer(Modifier.height(8.dp))
                    Primary("Join circle", Modifier.fillMaxWidth(),
                        enabled = !busy && validCode != null) {
                        val invite = validCode ?: return@Primary
                        submit("Could not join. Check the invite code or your current membership.") {
                            saveMembership(db, user.uid, profile, invite)
                        }
                    }
                    OutlinedButton(
                        onClick = { feedback = null; joinCode = ""; scan() },
                        modifier = Modifier.fillMaxWidth().padding(top = 8.dp),
                        enabled = !busy
                    ) {
                        Icon(Icons.Rounded.QrCodeScanner, null, Modifier.size(20.dp))
                        Spacer(Modifier.width(8.dp))
                        Text("Scan QR code")
                    }
                }
            }
            circle.error == null -> CircularProgressIndicator()
        }
        circle.error?.let { Caption(it) }
    }
    if (busy) LinearProgressIndicator(Modifier.fillMaxWidth())
    feedback?.let { Caption(it) }
}

@Composable
internal fun InviteQrCode(code: String) {
    val image = remember(code) {
        val matrix = inviteMatrix(code)
        val pixels = IntArray(matrix.width * matrix.height) { index ->
            if (matrix[index % matrix.width, index / matrix.width]) android.graphics.Color.BLACK
            else android.graphics.Color.WHITE
        }
        Bitmap.createBitmap(pixels, matrix.width, matrix.height, Bitmap.Config.ARGB_8888).asImageBitmap()
    }
    Box(Modifier.fillMaxWidth().padding(vertical = 12.dp), contentAlignment = Alignment.Center) {
        Image(image, "Family circle invite QR code", Modifier.size(184.dp))
    }
}


internal suspend fun removeMember(db: FirebaseFirestore, circle: String, uid: String) {
    val doc = db.collection("findnextCircles").document(circle)
    db.batch()
        .delete(db.collection("findnextMemberships").document(uid))
        .delete(doc.collection("members").document(uid))
        .delete(doc.collection("locations").document(uid))
        .delete(doc.collection("signals").document(uid))
        .set(doc.collection("removed").document(uid), mapOf("at" to com.google.firebase.firestore.FieldValue.serverTimestamp()))
        .commit().await()
}
