package com.findnext.app
import org.junit.Assert.*
import org.junit.Test

class FamilyProfileTest {
    @Test fun originalFailureUsesAllowedFields() {
        assertEquals(mapOf("name" to "FindNextTest","role" to "Other"),
            memberFields("FindNextTest","Tester"))
    }
    @Test fun supportedRolesHaveExactCase() {
        val roles=listOf("Mom","Dad","Son","Daughter","Grandparent","Other")
        assertEquals(roles, familyRoles)
        roles.forEach { assertEquals(it, familyRole(" "+it.lowercase()+" ")) }
    }
    @Test fun oldLongNamesAreBounded() {
        assertEquals("x".repeat(40),memberFields("x".repeat(48),"Mom")["name"])
        assertEquals("x".repeat(39),familyName("x".repeat(39)+"\uD83D\uDE00"))
    }
    @Test(expected=IllegalArgumentException::class)
    fun blankNameCannotBeSent() { memberFields("   ","Dad") }
}
