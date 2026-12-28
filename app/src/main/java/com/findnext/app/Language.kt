package com.findnext.app

import android.content.Intent
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.core.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.text.font.FontWeight

internal data class Language(val code: String, val name: String, val nativeName: String,
                             val title: String, val continueLabel: String)
internal val Languages = listOf(
    Language("en", "English", "English", "Choose your language", "Continue"),
    Language("nl","Dutch","Nederlands","Kies je taal","Doorgaan"),
    Language("ur", "Urdu", "اردو", "اپنی زبان منتخب کریں", "جاری رکھیں"),
    Language("ar", "Arabic", "العربية", "اختر لغتك", "متابعة"),
    Language("hi", "Hindi", "हिन्दी", "अपनी भाषा चुनें", "जारी रखें"),
    Language("bn", "Bengali", "বাংলা", "আপনার ভাষা বেছে নিন", "চালিয়ে যান"),
    Language("es", "Spanish", "Español", "Elige tu idioma", "Continuar"),
    Language("fr", "French", "Français", "Choisissez votre langue", "Continuer"),
    Language("de", "German", "Deutsch", "Wähle deine Sprache", "Weiter"),
    Language("pt", "Portuguese", "Português", "Escolha seu idioma", "Continuar"),
    Language("tr", "Turkish", "Türkçe", "Dilinizi seçin", "Devam et"),
    Language("id", "Indonesian", "Bahasa Indonesia", "Pilih bahasa Anda", "Lanjutkan"),
    Language("ms", "Malay", "Bahasa Melayu", "Pilih bahasa anda", "Teruskan"),
    Language("zh", "Chinese (Simplified)", "简体中文", "选择你的语言", "继续"),
    Language("ja", "Japanese", "日本語", "言語を選択", "続ける"),
    Language("ko", "Korean", "한국어", "언어를 선택하세요", "계속")
)

@Composable
internal fun LanguageScreen(code: String, canGoBack: Boolean, onSelect: (String) -> Unit,
                            onBack: () -> Unit, onSave: () -> Unit) {
    val language = Languages.first { it.code == code }
    Column(Modifier.fillMaxSize().background(Ice).safeDrawingPadding().padding(horizontal = 20.dp)) {
        Spacer(Modifier.height(12.dp))
        if (canGoBack) RoundIcon(Icons.AutoMirrored.Rounded.ArrowBack, "Back", onBack)
        Spacer(Modifier.height(10.dp))
        Title(language.title)
        Caption("Select the language you prefer to use.")
        Spacer(Modifier.height(16.dp))
        Column(Modifier.weight(1f).verticalScroll(rememberScrollState()).selectableGroup(),
            verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Languages.sortedBy { listOf("en","ar","bn","hi","es","fr","nl").indexOf(it.code).let { i->if(i<0) 7 else i } }.forEach { item ->
                val selected = item.code == code
                Row(Modifier.fillMaxWidth().heightIn(min = 56.dp).clip(CardShape)
                    .background(if (selected) Pale else Color.White)
                    .border(1.dp, if (selected) Blue else Color.White, CardShape)
                    .selectable(selected = selected, role = Role.RadioButton, onClick = { onSelect(item.code) })
                    .padding(horizontal = 16.dp, vertical = 8.dp), verticalAlignment = Alignment.CenterVertically) {
                    Box(Modifier.size(40.dp).background(if(selected) Blue else Pale,RoundedCornerShape(12.dp)),contentAlignment=Alignment.Center){
                        Text(item.code.uppercase(),color=if(selected)Color.White else Blue,fontWeight=FontWeight.Bold)
                    }
                    Spacer(Modifier.width(12.dp))
                    Column(Modifier.weight(1f)) {
                        Text(item.nativeName, color = Navy, fontWeight = FontWeight.Bold)
                        if (item.nativeName != item.name) Caption(item.name)
                    }
                    RadioButton(selected, onClick = null, modifier = Modifier.size(24.dp))
                }
            }
        }
        Primary(language.continueLabel, Modifier.fillMaxWidth().padding(vertical = 14.dp), action = onSave)
        Caption("You can change your language later.",Modifier.align(Alignment.CenterHorizontally).padding(bottom=10.dp))
    }
}

@Composable
internal fun SplashScreen() {
    val gradient = androidx.compose.ui.graphics.Brush.verticalGradient(
        listOf(Color(0xFFE3F1FF), Color(0xFFF3F8FE))
    )
    BoxWithConstraints(Modifier.fillMaxSize().background(gradient), contentAlignment = Alignment.Center) {
        val width = minOf(maxWidth, maxHeight * (390f / 844f))
        Box(Modifier.width(width).aspectRatio(390f / 844f)) {
            Image(
                painterResource(R.drawable.splash_brand),
                contentDescription = "NearTrack. Family, always close.",
                modifier = Modifier.matchParentSize()
            )
            LoadingDots(Modifier.matchParentSize())
        }
    }
}

@Composable
private fun LoadingDots(modifier: Modifier) {
    val elapsed = rememberInfiniteTransition(label = "Splash loading").animateFloat(
        initialValue = 0f, targetValue = 575f,
        animationSpec = infiniteRepeatable(
            animation = tween(575, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "Cumulative loading dots"
    )
    Canvas(modifier.semantics { contentDescription = "Loading" }) {
        val scale = size.width / 390f
        repeat(3) { index ->
            val progress = ((elapsed.value - index * 180f) / 115f).coerceIn(0f, 1f)
            val landed = LinearOutSlowInEasing.transform(progress)
            drawCircle(
                color = Color(0xFF1F6FD6),
                radius = 6f * scale,
                center = androidx.compose.ui.geometry.Offset(
                    (172f + 22f * index) * scale, (738f - 8f * (1f - landed)) * scale
                ),
                alpha = landed
            )
        }
    }
}

@Composable
private fun Dots(active: Int, size: Int) {
    Row(horizontalArrangement = Arrangement.spacedBy(5.dp)) {
        repeat(size) { index ->
            Box(Modifier.size(if (index == active) 24.dp else 8.dp, 8.dp)
                .background(if (index == active) Blue else Color(0xFFCADCED), CircleShape))
        }
    }
}

@Composable
internal fun OnboardScreen(index: Int, onSkip: () -> Unit, next: () -> Unit) {
    val art=listOf(R.drawable.onboard_map,R.drawable.onboard_tracker,R.drawable.onboard_circle)
    val titles=listOf("See where your family is","Find My Lost Phone","Your family circle")
    val captions=listOf("Home, school and office: everyone live on one clear map.","Add family to your circle and locate a lost phone from their device.","Everyone stays in control. Stop sharing whenever you want.")
    Column(Modifier.fillMaxSize().background(androidx.compose.ui.graphics.Brush.verticalGradient(listOf(Color(0xFFD8E9FF),Color.White,Color.White))).safeDrawingPadding()){
        Box(Modifier.weight(1f).fillMaxWidth()){
            Image(painterResource(art[index]),null,Modifier.fillMaxSize(),contentScale=ContentScale.Fit)
            FilledTonalButton(onSkip,Modifier.align(Alignment.TopEnd).padding(16.dp),colors=ButtonDefaults.filledTonalButtonColors(containerColor=Color.White)){Text("Skip")}
        }
        Column(Modifier.fillMaxWidth().padding(22.dp),horizontalAlignment=Alignment.CenterHorizontally){
            Text(titles[index],style=MaterialTheme.typography.headlineSmall,fontWeight=FontWeight.Bold,color=Navy,textAlign=androidx.compose.ui.text.style.TextAlign.Center)
            Text(captions[index],Modifier.padding(vertical=12.dp,horizontal=20.dp),color=InkLight,textAlign=androidx.compose.ui.text.style.TextAlign.Center)
            Row(Modifier.fillMaxWidth().padding(top=18.dp),horizontalArrangement=Arrangement.SpaceBetween,verticalAlignment=Alignment.CenterVertically){
                Dots(index,3)
                Primary(if(index==2)"Get Started" else "Next  →",action=next)
            }
        }
    }
}
