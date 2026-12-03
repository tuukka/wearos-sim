package dev.vibe.watchsim.ui

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import dev.vibe.watchsim.ui.theme.Accent
import dev.vibe.watchsim.ui.theme.AccentAmbient
import dev.vibe.watchsim.ui.theme.CardBg
import dev.vibe.watchsim.ui.theme.TextPrimary
import dev.vibe.watchsim.ui.theme.TextSecondary
import kotlinx.coroutines.delay
import kotlinx.coroutines.isActive
import java.util.Locale

@Composable
fun WorkoutScreen(ambient: Boolean, onFinish: () -> Unit, modifier: Modifier = Modifier) {
    var running by remember { mutableStateOf(true) }
    var seconds by remember { mutableIntStateOf(0) }

    LaunchedEffect(running) {
        while (running && isActive) {
            delay(1_000L)
            seconds++
        }
    }

    val accent = if (ambient) AccentAmbient else Accent
    val ringProgress = (seconds % 60) / 60f
    val km = seconds * 2.8f / 3600f

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 30.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(Modifier.height(40.dp))
        Text(
            text = if (running) "RUNNING" else "PAUSED",
            color = accent,
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold
        )
        Spacer(Modifier.height(14.dp))
        Box(contentAlignment = Alignment.Center) {
            Canvas(modifier = Modifier.size(130.dp)) {
                val stroke = 10.dp.toPx()
                drawArc(
                    color = Color(0x22FFFFFF),
                    startAngle = -90f,
                    sweepAngle = 360f,
                    useCenter = false,
                    style = Stroke(stroke, cap = StrokeCap.Round)
                )
                drawArc(
                    color = accent,
                    startAngle = -90f,
                    sweepAngle = 360f * ringProgress,
                    useCenter = false,
                    style = Stroke(stroke, cap = StrokeCap.Round)
                )
            }
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                val minutes = seconds / 60
                val secs = seconds % 60
                Text(
                    text = String.format(Locale.US, "%02d:%02d", minutes, secs),
                    color = TextPrimary,
                    fontSize = 26.sp,
                    fontWeight = FontWeight.Bold
                )
                Spacer(Modifier.height(2.dp))
                Text(
                    text = String.format(Locale.US, "%.2f km", km),
                    color = TextSecondary,
                    fontSize = 12.sp
                )
            }
        }
        Spacer(Modifier.height(22.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            RoundButton(text = if (running) "⏸" else "▶") { running = !running }
            Spacer(Modifier.width(18.dp))
            RoundButton(text = "⏹", onClick = onFinish)
        }
    }
}

@Composable
private fun RoundButton(text: String, onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .size(48.dp)
            .clip(CircleShape)
            .background(CardBg)
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        Text(text = text, fontSize = 18.sp)
    }
}
