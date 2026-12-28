package com.findnext.app
import org.junit.Assert.*
import org.junit.Test

class SharingRoleTest {
    private val circle = CircleState(ownerUid = "a", code = "circle", loaded = true)
    @Test fun adminCanShareSelf() {
        assertEquals(SharingRole.ADMIN, sharingRole("a", circle))
        assertTrue(sharingRole("a", circle).canStart())
    }
    @Test fun memberCanShareSelf() {
        assertEquals(SharingRole.MEMBER, sharingRole("b", circle))
        assertTrue(sharingRole("b", circle).canStart())
    }
    @Test fun noSharingDuringDeletionOrWhileLoading() {
        assertFalse(sharingRole("a", circle.copy(closing = true)).canStart())
        assertFalse(sharingRole("b", circle.copy(ownerUid = null)).canStart())
        assertFalse(sharingRole("a", circle.copy(loaded = false)).canStart())
    }
    @Test fun noSharingWithoutMembershipOrIdentity() {
        assertFalse(sharingRole(null, circle).canStart())
        assertFalse(sharingRole("a", circle.copy(code = null)).canStart())
    }
}