package com.findnext.app

import com.google.zxing.BarcodeFormat
import com.google.zxing.qrcode.QRCodeWriter

private val inviteCodePattern = Regex("[A-Za-z0-9]{20}")

internal fun inviteCodeFrom(text: String?): String? =
    text?.trim()?.takeIf(inviteCodePattern::matches)

internal fun inviteMatrix(code: String) =
    QRCodeWriter().encode(requireNotNull(inviteCodeFrom(code)), BarcodeFormat.QR_CODE, 256, 256)
