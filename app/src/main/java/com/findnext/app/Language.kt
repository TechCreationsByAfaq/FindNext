package com.findnext.app

import android.content.Intent
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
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
    Column(Modifier.fillMaxSize().background(Sky).safeDrawingPadding().padding(horizontal = 20.dp)) {
        Spacer(Modifier.height(12.dp))
        if (canGoBack) RoundIcon(Icons.AutoMirrored.Rounded.ArrowBack, "Back", onBack)
        Spacer(Modifier.height(10.dp))
        Box(Modifier.size(56.dp).background(Color.White, CircleShape), contentAlignment = Alignment.Center) {
            Icon(Icons.Rounded.Language, null, Modifier.size(28.dp), tint = Blue)
        }
        Spacer(Modifier.height(12.dp))
        Title(language.title)
        Caption("You can change this anytime from the map.")
        Spacer(Modifier.height(16.dp))
        Column(Modifier.weight(1f).verticalScroll(rememberScrollState()).selectableGroup(),
            verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Languages.forEach { item ->
                val selected = item.code == code
                Row(Modifier.fillMaxWidth().heightIn(min = 56.dp).clip(CardShape)
                    .background(if (selected) Pale else Color.White)
                    .border(1.dp, if (selected) Blue else Color.White, CardShape)
                    .selectable(selected = selected, role = Role.RadioButton, onClick = { onSelect(item.code) })
                    .padding(horizontal = 16.dp, vertical = 8.dp), verticalAlignment = Alignment.CenterVertically) {
                    Column(Modifier.weight(1f)) {
                        Text(item.nativeName, color = Navy, fontWeight = FontWeight.Bold)
                        if (item.nativeName != item.name) Caption(item.name)
                    }
                    RadioButton(selected, onClick = null, modifier = Modifier.size(24.dp))
                }
            }
        }
        Primary(language.continueLabel, Modifier.fillMaxWidth().padding(vertical = 14.dp), action = onSave)
    }
}

@Composable
internal fun SplashScreen() {
    Column(Modifier.fillMaxSize().safeDrawingPadding(), horizontalAlignment = Alignment.CenterHorizontally) {
        Spacer(Modifier.weight(1f))
        Image(painterResource(R.drawable.splash_art), null, Modifier.fillMaxWidth(.76f).aspectRatio(1f))
        Spacer(Modifier.height(38.dp))
        Title("FindNext")
        Caption("Family, always close")
        Spacer(Modifier.weight(1f))
        Dots(0, 3)
        Spacer(Modifier.height(32.dp))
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
    val first = index == 0
    Column(Modifier.fillMaxSize().background(Sky).safeDrawingPadding()) {
        Box(Modifier.weight(1f).fillMaxWidth()) {
            Image(painterResource(if (first) R.drawable.onboard_map else R.drawable.onboard_circle),
                null, Modifier.fillMaxSize(), contentScale = ContentScale.Fit)
            if (first) {
                FilledTonalButton(onSkip, Modifier.align(Alignment.TopEnd).padding(14.dp),
                    colors = ButtonDefaults.filledTonalButtonColors(containerColor = Color.White)) { Text("Skip") }
            }
        }
        Surface(Modifier.fillMaxWidth(), shape = RoundedCornerShape(topStart = 30.dp, topEnd = 30.dp),
            color = Color.White, shadowElevation = 5.dp) {
            Column(Modifier.padding(start = 24.dp, end = 24.dp, top = 25.dp, bottom = 21.dp)) {
                Title(if (first) "See where your family is" else "Your family circle")
                Spacer(Modifier.height(10.dp))
                Caption(if (first) "Home, school and office: see everyone on one clear map."
                    else "Everyone stays in control. Stop sharing whenever you want.")
                Spacer(Modifier.height(25.dp))
                if (first) {
                    Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween) {
                        Dots(0, 2)
                        Primary("Next", action = next)
                    }
                } else {
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Center) { Dots(1, 2) }
                    Spacer(Modifier.height(13.dp))
                    Primary("Get Started", Modifier.fillMaxWidth(), action = next)
                }
            }
        }
    }
}

