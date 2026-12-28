package com.findnext.app

import com.google.zxing.*
import com.google.zxing.common.HybridBinarizer
import com.google.zxing.qrcode.QRCodeReader
import org.junit.Assert.*
import org.junit.Test

class InviteCodeTest {
    private val code = "AaBbCcDdEe0123456789"

    @Test fun roundTrip() {
        val matrix = inviteMatrix(code)
        val pixels = IntArray(matrix.width * matrix.height) {
            if (matrix[it % matrix.width, it / matrix.width]) 0xff000000.toInt() else -1
        }
        val source = RGBLuminanceSource(matrix.width, matrix.height, pixels)
        val scan = QRCodeReader().decode(BinaryBitmap(HybridBinarizer(source)))
        assertEquals(code, inviteCodeFrom(scan.text))
        assertEquals(code, inviteCodeFrom(" $code\n"))
    }

    @Test fun rejectInvalidInvites() {
        for (value in listOf(null, "", code.drop(1), code + "0", "https://example.org/$code",
            "/" + code.drop(1), "é" + code.drop(1))) assertNull(inviteCodeFrom(value))
    }
}
