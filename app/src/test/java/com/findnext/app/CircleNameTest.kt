package com.findnext.app

import org.junit.Assert.assertEquals
import org.junit.Test

class CircleNameTest {
    @Test fun preservesExistingName() {
        assertEquals("Afaq’s Family", limitCircleName("Afaq’s Family"))
    }
    @Test fun maxLengthWithEmoji() {
        val full = "A".repeat(29) + "🌍"
        assertEquals(full, limitCircleName(full + "extra"))
    }
    @Test fun pastedNameUsesOneLine() {
        assertEquals("My Family", limitCircleName("My\r\nFamily"))
        assertEquals("", limitCircleName("   ").trim())
    }
}