package com.findnext.app

import org.junit.Assert.*
import org.junit.Test

class PlaceAlertsTest {
    private val pin = Pin("Home", 24.8, 67.0, 250)
    @Test fun validCoordinatesAreTrimmedAndStartDisabled() {
        val saved = parsePin(" Home ", " 24.8, 67 ", 250)!!
        assertEquals(pin.copy(id = saved.id), saved)
        assertNotNull(parsePin("Edge", "-90, 180", 150))
    }
    @Test fun rejectsInvalidAreas() {
        listOf("NaN,0", "1,Infinity", "91,0", "0,-181", "1", "1,2,3", "x,y").forEach {
            assertNull(parsePin("Home", it, 250))
        }
        assertNull(parsePin(" ", "1,2", 250))
        assertNull(parsePin("Home", "1,2", 0))
    }
    @Test fun offMeansNoEvents() {
        assertSame(pin, pin.transition(true, 100))
    }
    @Test fun suppressDuplicatesAndOlderEvents() {
        val arrived = pin.copy(enabled = true).transition(true, 100)
        assertEquals(true, arrived.arrived)
        assertSame(arrived, arrived.transition(true, 200))
        assertSame(arrived, arrived.transition(false, 90))
        assertEquals(arrived.copy(arrived = false, time = 300), arrived.transition(false, 300))
    }
    @Test fun onlyMatchingEnabledAreasProduceArrivalAndDepartureMessages() {
        val home = pin.copy(enabled = true)
        val other = home.copy(id = "school", name = "School")
        val disabled = pin.copy(id = "off")
        val hits = listOf(home.id, home.id, disabled.id, "removed")
        val arrival = areaChanges(listOf(home, other, disabled), hits, true, 100).single()
        assertEquals("Arrived at Home", arrival.alertText())
        assertTrue(areaChanges(listOf(arrival), hits, true, 101).isEmpty())
        val exit = areaChanges(listOf(arrival), hits, false, 102).single()
        assertEquals("Left Home", exit.alertText())
        assertEquals("Arrived at Home", areaChanges(listOf(exit), hits, true, 103).single().alertText())
    }
    @Test fun radiusLimitsMatchTheEditor() {
        assertNull(parsePin("Home", "24,67", 149))
        assertNotNull(parsePin("Home", "24,67", 1000))
        assertNull(parsePin("Home", "24,67", 1001))
    }
}
