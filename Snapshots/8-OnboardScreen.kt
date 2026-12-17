package com.findnext.app

import android.content.Intent
import android.net.Uri
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.PagerState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.semantics.Role
@Composable
internal fun OnboardScreen(pagerState: PagerState, onFinish: () -> Unit) {
    val scope = rememberCoroutineScope()
    val activePage = pagerState.settledPage
    val lastPage = activePage == pagerState.pageCount - 1
    val sidePadding = 24.dp
    Column(Modifier.fillMaxSize().background(Sky).safeDrawingPadding()) {
        Box(Modifier.weight(1f).fillMaxWidth()) {
            HorizontalPager(
                state = pagerState,
                modifier = Modifier.fillMaxSize(),
                beyondViewportPageCount = pagerState.pageCount - 1
            ) { index ->
                OnboardSlide(index)
            }
            Box(
                Modifier.align(Alignment.TopEnd).padding(top = 4.dp, end = 16.dp)
                    .size(width = 58.dp, height = 48.dp)
                    .clip(CircleShape)
                    .clickable(role = Role.Button, onClick = onFinish),
                contentAlignment = Alignment.Center
            ) {
                Surface(Modifier.fillMaxWidth().height(32.dp), shape = CircleShape, color = Color.White) {
                    Box(contentAlignment = Alignment.Center) {
                        Text("Skip", color = Navy, fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
                    }
                }
            }
        }
        Row(
            Modifier.fillMaxWidth().background(Color.White).padding(horizontal = sidePadding, vertical = 20.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Dots(activePage, pagerState.pageCount)
            Primary(if (lastPage) "Get Started" else "Next", Modifier.widthIn(min = 132.dp)) {
                if (!pagerState.isScrollInProgress) {
                    if (lastPage) onFinish()
                    else scope.launch {
                        pagerState.animateScrollToPage(activePage + 1, animationSpec = onboardingPageAnimation)
                    }
                }
            }
        }
    }
}

@Composable
private fun OnboardSlide(index: Int) {
    val artwork = when (index) {
        0 -> R.drawable.onboard_map
        1 -> R.drawable.onboard_tracker
        else -> R.drawable.onboard_circle
    }
    val title = when (index) {
        0 -> "See where your family is"
        1 -> "Find My Lost Phone"
        else -> "Your family circle"
    }
    val description = when (index) {
        0 -> "Keep the people you trust together in one circle."
        1 -> "See the last location a family device chose to share."
        else -> "Everyone stays in control. Stop sharing whenever you want."
    }
    Column(Modifier.fillMaxSize()) {
        Box(Modifier.weight(1f).fillMaxWidth()) {
            Image(painterResource(artwork),
                null, Modifier.fillMaxSize(), contentScale = ContentScale.Fit)
        }
        Surface(Modifier.fillMaxWidth(), color = Color.White) {
            Column(Modifier.padding(start = 24.dp, end = 24.dp, top = 22.dp)) {
                Text(title, Modifier.fillMaxWidth(), color = Navy, fontWeight = FontWeight.ExtraBold,
                    fontSize = 26.sp, lineHeight = 30.sp, minLines = 2, textAlign = TextAlign.Center)
                Spacer(Modifier.height(10.dp))
                Text(description, Modifier.fillMaxWidth(), color = InkLight, fontSize = 14.sp,
                    lineHeight = 20.sp, minLines = 2, textAlign = TextAlign.Center)
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
internal fun ProfileScreen(profile: Profile, editing: Boolean, onName: (String) -> Unit,
                           onRole: (String) -> Unit, onColor: (Int) -> Unit,
                           onPhoto: (Uri?) -> Unit, onSave: () -> Unit) {
    val context = LocalContext.current
    val photoPicker = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri ->
        if (uri != null) {
            runCatching {
                context.contentResolver.takePersistableUriPermission(uri, Intent.FLAG_GRANT_READ_URI_PERMISSION)
            }.onSuccess { onPhoto(uri) }
        }
    }
    Column(Modifier.fillMaxSize().background(Ice).safeDrawingPadding().imePadding()
        .verticalScroll(rememberScrollState()).padding(20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Title(if (editing) "Edit your profile" else "Create your profile")
        Caption("This is how your family sees you on the map.")
        DummyMap(Modifier.fillMaxWidth().height(170.dp).clip(CardShape), profile, "Live preview")
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(13.dp)) {

sdk.dir=E:/Codex/2026-10-14/do-x20/work/local-toolchain/android-sdk
True


