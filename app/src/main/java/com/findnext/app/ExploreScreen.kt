package com.findnext.app

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.*
import androidx.compose.ui.graphics.*
import androidx.compose.ui.graphics.drawscope.*
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val ink = Color(0xFF081B40)
private val ocean = Color(0xFF096BCD)
private val secondaryInk = Color(0xFF455571)
internal enum class Art { Hero, Location, House, Star, Add }

@Composable
internal fun ExploreScreen(location: () -> Unit, alerts: () -> Unit, saved: () -> Unit, pin: () -> Unit) {
    BoxWithConstraints(Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        val width = maxWidth.coerceAtMost(540.dp)
        val dense = width.value / LocalDensity.current.fontScale < 350
        val scale = (width.value / 400f).coerceIn(.86f, 1.12f)
        Column(Modifier.width(width).verticalScroll(rememberScrollState())
            .padding(horizontal = 12.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy((14 * scale).dp)) {
            Box(Modifier.fillMaxWidth(), contentAlignment = Alignment.CenterStart) {
                Illustration(Art.Hero, Modifier.align(Alignment.CenterEnd)
                    .fillMaxWidth(if (dense) .32f else .53f).aspectRatio(2.35f))
                Column(Modifier.fillMaxWidth(if (dense) .68f else .54f).padding(start = 10.dp)) {
                    Text("Explore", color = ink, fontWeight = FontWeight.Bold,
                        fontSize = (33 * scale).sp, lineHeight = (41 * scale).sp)
                    Text("Family and map tools", color = secondaryInk, fontSize = (15 * scale).sp)
                }
            }
            @Composable fun item(art: Art, icon: Int?, title: String, description: String, click: () -> Unit) {
                Surface(onClick = click, modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(21.dp), color = Color(0xFFFCFDFF),
                    border = BorderStroke(1.3.dp, Color(0xFFC7E1FC))) {
                    Row(Modifier.heightIn(min = (98 * scale).dp).padding(horizontal = (12 * scale).dp, vertical = 12.dp),
                        verticalAlignment = Alignment.CenterVertically) {
                        Box(Modifier.size((51 * scale).dp).background(Color(0xFFDDEEFF), RoundedCornerShape(15.dp)),
                            contentAlignment = Alignment.Center) {
                            val size = Modifier.size((29 * scale).dp)
                            if (icon == null) Icon(Icons.Outlined.BookmarkBorder, null, size, tint = ocean)
                            else Icon(painterResource(icon), null, size, tint = ocean)
                        }
                        Spacer(Modifier.width((10 * scale).dp))
                        Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                            Text(title, fontSize = (19 * scale).sp, lineHeight = (23 * scale).sp,
                                fontWeight = FontWeight.Bold, color = ink)
                            Text(description, fontSize = (13 * scale).sp, lineHeight = (17 * scale).sp, color = secondaryInk)
                        }
                        if (!dense) Illustration(art, Modifier.width((99 * scale).dp).aspectRatio(1.45f))
                        Spacer(Modifier.width((9 * scale).dp))
                        Icon(Icons.Outlined.ChevronRight, null, Modifier.size(24.dp), tint = ocean)
                    }
                }
            }
            item(Art.Location, R.drawable.ex_pin, "My Location", "View your current location and coordinates", location)
            item(Art.House, R.drawable.ex_bell, "Places & Alerts", "Arrival and departure alerts for your key places", alerts)
            item(Art.Star, null, "Saved Places", "View and manage your saved locations", saved)
            item(Art.Add, R.drawable.ex_plus, "Pin Location", "Save a new point on the map for quick access", pin)
        }
    }
}

@Composable
internal fun Illustration(art: Art, modifier: Modifier) {
    Canvas(modifier) {
        val hero = art == Art.Hero
        val sky = Color(0xFFB9DEFF)
        val mint = Color(0xFFAAE5CC)
        val white = Color.White
        val blue = Brush.verticalGradient(listOf(Color(0xFF1686F4), ocean), 5f, 46f)
        withTransform({ scale(size.width / (if (hero) 235f else 100f), size.height / (if (hero) 100f else 69f), Offset.Zero) }) {
            fun shape(vararg points: Int) = Path().apply {
                moveTo(points[0].toFloat(), points[1].toFloat())
                for (i in 2 until points.size step 2) lineTo(points[i].toFloat(), points[i+1].toFloat())
                close()
            }
            fun oval(x: Float, y: Float, w: Float, h: Float, c: Color) =
                drawOval(c, Offset(x-w/2,y-h/2), Size(w,h))
            fun rect(x: Float, y: Float, w: Float, h: Float, r: Float, c: Color) =
                drawRoundRect(c, Offset(x,y), Size(w,h), CornerRadius(r))
            if (art == Art.House) {
                val trim = Color(0xFF3769A2)
                for (x in listOf(9f,16f,23f,79f,85f,92f))
                    drawCircle(Color(0xFF8DD9B9), 7f, Offset(x, if (x == 16f || x == 85f) 54f else 59f))
                val house = shape(27,42,49,23,71,42,71,65,27,65)
                drawPath(house,white)
                drawPath(house,trim,style=Stroke(2.5f))
                val roof = Path().apply { moveTo(23f,43f); lineTo(49f,22f); lineTo(75f,43f) }
                drawPath(roof,trim,style=Stroke(6f,cap=StrokeCap.Round,join=StrokeJoin.Round))
                drawPath(roof,Color(0xFF54ACFF),style=Stroke(3f,cap=StrokeCap.Round))
                rect(36f,48f,10f,16f,1f,Color(0xFF81BAEA))
                rect(53f,48f,10f,10f,2f,Color(0xFF81BAEA))
                rect(46f,35f,6f,7f,2f,sky)
                rect(59f,4f,35f,30f,15f,white)
                rect(61f,5f,32f,27f,13f,ocean)
                rect(72f,12f,10f,11f,5f,white)
                rect(70f,21f,14f,2f,1f,white)
                drawCircle(white, 1.5f, Offset(77f,25f))
                return@withTransform
            }
            if (hero) {
                val map = Path().apply {
                    moveTo(0f,100f); lineTo(47f,35f); quadraticBezierTo(69f,2f,92f,2f)
                    lineTo(215f,0f); quadraticBezierTo(235f,0f,235f,20f)
                    lineTo(235f,80f); quadraticBezierTo(235f,100f,215f,100f); close()
                }
                clipPath(map) {
                    drawRect(Brush.verticalGradient(listOf(Color(0xFFDDEFFF),Color(0xFFD3E9FB)),0f,100f))
                    drawPath(shape(57,68,110,68,105,100,41,100),mint.copy(alpha=.6f))
                    for (x in listOf(66f,110f,165f,207f))
                        drawLine(white,Offset(x,0f),Offset(x-if(x==66f) 24f else 5f,100f),5f)
                    for (y in listOf(36f,72f)) drawLine(white,Offset(0f,y),Offset(235f,y-15f),5f)
                    drawRect(Brush.horizontalGradient(listOf(Color(0xFFF1F7FD),Color.Transparent),0f,105f))
                }
            } else {
                val paper = when (art) {
                    Art.Location -> shape(3,59,15,27,41,29,57,31,83,27,97,60,78,57,55,64,27,59)
                    Art.Star -> shape(4,59,19,24,94,28,80,64,36,59)
                    else -> shape(3,58,22,25,97,26,82,64,38,59)
                }
                drawPath(paper,sky,style=Stroke(6f,join=StrokeJoin.Round))
                drawPath(paper,Brush.linearGradient(listOf(Color(0xFFE6F4FF),sky),Offset(12f,25f),Offset(65f,60f)))
                clipPath(paper) {
                    drawPath(when(art) {
                        Art.Location -> shape(12,28,34,28,32,42,8,45)
                        Art.Star -> shape(36,43,90,45,83,65,24,61)
                        else -> shape(73,25,98,26,91,46,65,44)
                    }, mint)
                    for (x in listOf(35f,68f))
                        drawLine(white,Offset(x,24f),Offset(x+if(art==Art.Location) (x-53f)*.32f else -14f,65f),3f)
                    drawLine(white,Offset(4f,42f),Offset(97f,46f),3f)
                }
                drawPath(paper,white,style=Stroke(2.5f,join=StrokeJoin.Round))
            }
            translate(if(hero) 144f else 51f, if(hero) 11f else 4f) {
                val factor = when (art) { Art.Hero -> 1.38f; Art.Location -> .95f; else -> 1.1f }
                scale(factor,factor,Offset.Zero) {
                    if (art != Art.Star) {
                        val w = if(hero) 68f else 27f
                        oval(0f,36f,w+4,w*.46f+3,white.copy(alpha=.9f))
                        oval(0f,36f,w,w*.46f,sky)
                        oval(0f,36f,w*.55f,w*.23f,Color(0xFF81C6FF))
                        oval(0f,36f,11f,4f,Color(0xFF439EED))
                    }
                    val pin = Path().apply {
                        moveTo(0f,36f); cubicTo(-4f,31f,-14f,19f,-14f,13f)
                        cubicTo(-14f,-5f,14f,-5f,14f,13f)
                        cubicTo(14f,19f,4f,31f,0f,36f)
                    }
                    drawPath(pin,white,style=Stroke(2f))
                    drawPath(pin,blue)
                    if (art == Art.Star) drawPath(shape(0,5,2,10,8,11,4,15,5,20,0,17,-5,20,-4,15,-8,11,-2,10),white)
                    else drawCircle(white,if(art==Art.Add) 9f else 6f,Offset(0f,13f))
                    if (art == Art.Add) {
                        rect(-5f,12f,10f,2f,1f,ocean)
                        rect(-1f,8f,2f,10f,1f,ocean)
                    }
                }
            }
        }
    }
}
