package com.findnext.app

import android.graphics.Bitmap
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.unit.dp
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.firestore.FirebaseFirestore
import com.google.zxing.BarcodeFormat
import com.google.zxing.qrcode.QRCodeWriter
import kotlinx.coroutines.tasks.await

internal data class CircleMember(val uid: String, val name: String, val role: String)
private val inviteCodePattern = Regex("[A-Za-z0-9]{20}")

internal fun inviteCodeFrom(text: String?): String? =
    text?.trim()?.takeIf(inviteCodePattern::matches)

internal data class CircleState(
