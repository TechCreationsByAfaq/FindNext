package com.findnext.app

import org.junit.Test
import org.junit.Assert.*

class TrackerTest {
    private val pk = regions.first { it.iso == "PK" }
    @Test fun localNumberDropsTrunkPrefix() {
        assertEquals("+923001234567", pk.number("0300 123-4567"))
    }
    @Test fun internationalInputKeepsItsCountry() {
        assertEquals("+12025550123", pk.number("+1 (202) 555-0123"))
    }
    @Test fun resultMasksSubscriberNumber() {
        val label = pk.mask("03001234567")
        assertTrue(label.endsWith("4567"))
        assertFalse(label.contains("300"))
    }
}
