package dev.vibe.watchsim.ui

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.DrawScope
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.LetterSpacing
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import dev.vibe.watchsim.ui.theme.Accent
import dev.vibe.watchsim.ui.theme.AccentAmbient
import dev.vibe.watchsim.ui.theme.CardBg
import dev.vibe.watchsim.ui.theme.TextPrimary
import dev.vibe.watchsim.ui.theme.TextSecondary
import dev.vibe.watchsim.ui.theme.TickAmbient
import dev.vibe.watchsim.ui.theme.TickColor
import kotlinx.coroutines.delay
import kotlinx.coroutines.isActive
import java.time.ZonedDateTime
import java.time.format.DateTimeFormatter
import kotlin.math.min

@Composable
fun WatchFaceScreen(ambient: Boolean, onOpenLauncher: () -> Unit, modifier: Modifier = Modifier) {
    var now by remember { mutableStateOf(ZonedDateTime.now()) }

    LaunchedEffect(ambient) {
        while (isActive) {
            now = ZonedDateTime.now()
            delay(if (ambient) msUntilNextMinute() else 1_000L)
        }
    }

    val accent = if (ambient) AccentAmbient else Accent
    val tick = if (ambient) TickAmbient else TickColor

    Column(
        modifier = modifier
            .fillMaxSize()
            .clickable(onClick = onOpenLauncher),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(Modifier.height(30.dp))
        Box(
            modifier = Modifier
                .fillMaxWidth(0.78f)
                .aspectRatio(1f),
            contentAlignment = Alignment.Center
        ) {
            AnalogClock(now = now, ambient = ambient, accent = accent, tickColor = tick)
        }
        Spacer(Modifier.height(16.dp))
        Text(
            text = now.format(DateTimeFormatter.ofPattern("EEE, MMM d")).uppercase(),
            color = if (ambient) TextSecondary else TextPrimary,
            fontSize = 12.sp,
            fontWeight = FontWeight.Medium,
            letterSpacing = LetterSpacing(0.08.sp)
        )
        Spacer(Modifier.height(12.dp))
        ComplicationRow(ambient = ambient)
    }
}

@Composable
private fun AnalogClock(now: ZonedDateTime, ambient: Boolean, accent: Color, tickColor: Color) {
    Canvas(modifier = Modifier.fillMaxSize()) {
        val radius = min(size.width, size.height) / 2f
        val c = center
        for (i in 0 until 60) {
            val major = i % 5 == 0
            if (ambient && !major) continue
            rotate(degrees = i * 6f, pivot = c) {
                drawLine(
                    color = tickColor,
                    start = Offset(c.x, c.y - radius * (if (major) 0.84f else 0.89f)),
                    end = Offset(c.x, c.y - radius * 0.95f),
                    strokeWidth = radius * (if (major) 0.022f else 0.010f),
                    cap = StrokeCap.Round
                )
            }
        }
        val hourAngle = (now.hour % 12 + now.minute / 60f) * 30f
        val minuteAngle = (now.minute + now.second / 60f) * 6f
        val secondAngle = (now.second + now.nano / 1e9f) * 6f
        drawHand(c, radius, hourAngle, radius * 0.46f, Color.White, radius * 0.038f)
        drawHand(c, radius, minuteAngle, radius * 0.68f, Color.White, radius * 0.026f)
        if (!ambient) drawHand(c, radius, secondAngle, radius * 0.76f, accent, radius * 0.012f)
        drawCircle(color = accent, radius = radius * 0.032f, center = c)
    }
}

private fun DrawScope.drawHand(
    center: Offset,
    radius: Float,
    angleDeg: Float,
    length: Float,
    color: Color,
    width: Float
) {
    rotate(degrees = angleDeg, pivot = center) {
        drawLine(
            color = color,
            start = Offset(center.x, center.y + radius * 0.10f),
            end = Offset(center.x, center.y - length),
            strokeWidth = width,
            cap = StrokeCap.Round
        )
    }
}

@Composable
private fun ComplicationRow(ambient: Boolean) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Complication(text = "❤ 72", ambient = ambient)
        Spacer(Modifier.width(10.dp))
        Complication(text = "🔋 84%", ambient = ambient)
    }
}

@Composable
private fun Complication(text: String, ambient: Boolean) {
    Text(
        text = text,
        color = if (ambient) TextSecondary else TextPrimary,
        fontSize = 12.sp,
        fontWeight = FontWeight.SemiBold,
        modifier = Modifier
            .clip(RoundedCornerShape(50))
            .background(if (ambient) Color.Transparent else CardBg)
            .padding(horizontal = 12.dp, vertical = 6.dp)
    )
}

private fun msUntilNextMinute(): Long {
    val now = ZonedDateTime.now()
    return 60_000L - (now.second * 1_000L + now.nano / 1_000_000L)
}
