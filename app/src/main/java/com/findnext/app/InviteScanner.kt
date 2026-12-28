package com.findnext.app

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.provider.Settings
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.platform.LocalContext
import androidx.core.content.ContextCompat
import com.journeyapps.barcodescanner.ScanContract
import com.journeyapps.barcodescanner.ScanOptions

@Composable
internal fun rememberInviteScanner(onError: (String) -> Unit, onCode: (String) -> Unit): () -> Unit {
    val context = LocalContext.current
    var denied by remember { mutableStateOf(false) }
    val scanner = rememberLauncherForActivityResult(ScanContract()) { result ->
        val raw = result.contents ?: return@rememberLauncherForActivityResult
        val code = inviteCodeFrom(raw)
        if (code == null) onError("This QR code is not a NearTrack invitation.")
        else onCode(code)
    }
    fun openCamera() {
        try {
            scanner.launch(ScanOptions()
                .setDesiredBarcodeFormats(ScanOptions.QR_CODE)
                .setPrompt("Center the family invitation QR code in the frame")
                .setOrientationLocked(false)
                .setBeepEnabled(false))
        } catch (_: RuntimeException) {
            onError("Could not open the camera. Enter the invitation code instead.")
        }
    }
    val permission = rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission()) { granted ->
        if (granted) openCamera() else denied = true
    }
    if (denied) AlertDialog(
        onDismissRequest = { denied = false },
        title = { Text("Camera access is off") },
        text = { Text("Allow Camera under Permissions in NearTrack settings, then tap Scan again. You can also enter the invitation code manually.") },
        dismissButton = { TextButton({ denied = false }) { Text("Enter manually") } },
        confirmButton = { TextButton({
            denied = false
            context.startActivity(Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS,
                Uri.fromParts("package", context.packageName, null)))
        }) { Text("Open settings") } }
    )
    return {
        if (ContextCompat.checkSelfPermission(context, Manifest.permission.CAMERA) == PackageManager.PERMISSION_GRANTED)
            openCamera()
        else permission.launch(Manifest.permission.CAMERA)
    }
}
