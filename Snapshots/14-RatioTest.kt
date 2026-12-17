package com.findnext.app

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.unit.*
import org.junit.*
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk=[35], qualifiers="w1300dp-h1300dp-mdpi")
class RatioTest {
    @get:Rule val ui=createComposeRule()
    @Test fun layouts() {
        val profile=Profile("Example","Mom",0,null)
        val sizes=listOf(320 to 480,360 to 800,412 to 915,800 to 360,768 to 1024,1024 to 768,280 to 600)
        var size by mutableStateOf(sizes.first())
        var page by mutableIntStateOf(0)
        ui.setContent {
            FindNextTheme {
To honour the JVM settings for this build a single-use Daemon process will be forked. For more on this, please refer to https://docs.gradle.org/8.10.2/userguide/gradle_daemon.html#sec:disabling_the_daemon in the Gradle documentation.
Daemon will be stopped at the end of the build 
src/main/java/com/findnext/app\SafetyFlow.kt:internal fun SafetyFlow(tab: Tab, chooseTab: (Tab) -> Unit, profile: Profile, circle: CircleState,
src/main/java/com/findnext/app\SafetyFlow.kt:    var confirmRemoval by rememberSaveable { mutableStateOf(false) }
src/main/java/com/findnext/app\SafetyFlow.kt:    val isOwner = uid != null && uid == circle.ownerUid
src/main/java/com/findnext/app\SafetyFlow.kt:    if (confirmRemoval && member != null && isOwner && circle.code != null) {
src/main/java/com/findnext/app\SafetyFlow.kt:        AlertDialog(onDismissRequest = { confirmRemoval = false },
src/main/java/com/findnext/app\SafetyFlow.kt:                    confirmRemoval = false
src/main/java/com/findnext/app\SafetyFlow.kt:            }, dismissButton = { TextButton(onClick = { confirmRemoval = false }) { Text("Cancel") } })
src/main/java/com/findnext/app\SafetyFlow.kt:                                if (isOwner) Action("Remove member", outline = true, enabled = !busy) { confirmRemoval = true }
src/main/java/com/findnext/app\SharingControls.kt:internal fun SharingControls(uid: String?, circle: String?, revoking: Boolean, status: String?,
