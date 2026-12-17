package com.findnext.app

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

internal val Accent = Color(0xFF337CD3)
internal val Mist = Color(0xFFE4EFFF)
internal val Green = Color(0xFF098765)
internal val Line = Color(0xFFDCE9F9)

@Composable
internal fun PageFrame(title: String, hint: String = "", back: (() -> Unit)? = null,
                       content: @Composable ColumnScope.() -> Unit) {
    BoxWithConstraints(Modifier.fillMaxSize().padding(horizontal = 20.dp)) {
        Column(Modifier.fillMaxWidth().verticalScroll(rememberScrollState()).heightIn(min = maxHeight)
            .padding(top = 16.dp, bottom = 20.dp), verticalArrangement = Arrangement.spacedBy(if (maxHeight < 740.dp) 9.dp else 13.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                if (back != null) IconButton(onClick = back, modifier = Modifier.size(40.dp)) {
                    Icon(Icons.Outlined.ChevronLeft, "Back", Modifier.size(32.dp), tint = Blue)
                }
                Text(title, color = Navy, fontWeight = FontWeight.Bold,
                    fontSize = if (back == null) 28.sp else 24.sp, lineHeight = 31.sp)
            }
            if (hint.isNotEmpty()) Note(hint)
            content()
        }
    }
}

@Composable
internal fun Note(value: String, center: Boolean = false, color: Color = InkLight) {
    Text(value, Modifier.fillMaxWidth(), color, 13.sp, lineHeight = 19.sp,
> internal fun Primary(label: String, modifier: Modifier = Modifier, icon: ImageVector? = null,
                       enabled: Boolean = true, action: () -> Unit) {
      Button(onClick = action, modifier = modifier.heightIn(min = 52.dp), enabled = enabled,
          shape = RoundedCornerShape(24.dp), elevation = ButtonDefaults.buttonElevation(defaultElevation = 3.dp)) {
          if (icon != null) {
              Icon(icon, null, Modifier.size(18.dp))
              Spacer(Modifier.width(9.dp))
          }
          Text(label, fontWeight = FontWeight.Bold)
      }
  }
  @Composable
  internal fun RoundIcon(icon: ImageVector, label: String, onClick: () -> Unit) {


