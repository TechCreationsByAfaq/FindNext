package com.findnext.app

import org.junit.Assert.*
import org.junit.Test

class DashboardTest {
    @Test fun activeButtonReplacesShare() {
        assertEquals("Share Location", Phase.OFF.actionLabel())
        assertEquals("Stop Sharing", Phase.LIVE.actionLabel())
        assertEquals(listOf(Phase.LIVE), Phase.entries.filter { it.actionLabel() == "Stop Sharing" })
    }

    @Test fun noSessionWithoutCircle() {
        val state = CircleSharing(null, null, null)
        state.stop()
        assertEquals(Phase.OFF, state.phase)
    }

    @Test fun savedAreaRetainsResultNameAndCoordinateOrder() {
        val spot = parsePin("  School  ", "-33.86, 151.21", 250)!!.spot()
        assertEquals(Spot("School", -33.86, 151.21), spot)
    }
}