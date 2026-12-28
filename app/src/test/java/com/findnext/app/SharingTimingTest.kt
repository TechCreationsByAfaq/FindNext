package com.findnext.app

import org.junit.Assert.*
import org.junit.Test

class SharingTimingTest {
    @Test fun acceptsFixAtNinetySeconds() {
        assertTrue(recentLocation(91_000_000_000L, 1_000_000_000L))
    }
    @Test fun rejectsStaleAndFutureFixes() {
        assertFalse(recentLocation(91_000_000_001L, 1_000_000_000L))
        assertFalse(recentLocation(1L, 2L))
    }
    @Test fun intervalIncludesTimeSpentSending() {
        assertEquals(25_000L, nextUpdateDelay(30, 5000))
        assertEquals(1000L, nextUpdateDelay(15, 21_000))
    }
}
