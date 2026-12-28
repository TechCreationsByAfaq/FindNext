package com.findnext.app

internal val familyRoles = listOf("Mom", "Dad", "Son", "Daughter", "Grandparent", "Other")
internal const val FAMILY_NAME_LIMIT = 40

internal fun familyName(value: String): String =
    value.take(FAMILY_NAME_LIMIT).dropLastWhile { it.isHighSurrogate() }

// Earlier profiles allowed arbitrary roles. Preserve the original local preference
// until the profile is edited, and send only the supported category to Firestore.
internal fun familyRole(value: String): String =
    familyRoles.firstOrNull { it.equals(value.trim(), ignoreCase = true) } ?: "Other"

internal fun memberFields(name: String, role: String): Map<String,String> {
    val displayName = familyName(name.trim()).trimEnd()
    require(displayName.isNotBlank()) { "Enter your name before joining a circle." }
    return mapOf("name" to displayName, "role" to familyRole(role))
}
