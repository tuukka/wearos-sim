package dev.vibe.watchsim.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.wear.compose.foundation.lazy.ScalingLazyColumn
import androidx.wear.compose.foundation.lazy.items
import androidx.wear.compose.material.Button
import androidx.wear.compose.material.ListHeader
import androidx.wear.compose.material.Scaffold
import androidx.wear.compose.material.TimeText
import androidx.wear.compose.material.Vignette
import androidx.wear.compose.material.VignettePosition
import dev.vibe.watchsim.ui.theme.TextPrimary
import dev.vibe.watchsim.ui.theme.TextSecondary

private data class AppEntry(val label: String, val icon: String)

private val apps = listOf(
    AppEntry("Fit", "💪"),
    AppEntry("Alarms", "⏰"),
    AppEntry("Music", "🎵"),
    AppEntry("Mail", "✉️"),
    AppEntry("Maps", "🗺️"),
    AppEntry("Chat", "💬"),
    AppEntry("Weather", "⛅"),
    AppEntry("Settings", "⚙️")
)

@Composable
fun AppLauncherScreen(ambient: Boolean, onAppClick: (String) -> Unit, modifier: Modifier = Modifier) {
    val ambientModifier = if (ambient) Modifier.graphicsLayer(alpha = 0.55f) else Modifier

    Scaffold(
        modifier = modifier.then(ambientModifier),
        timeText = { TimeText() },
        vignette = { Vignette(vignettePosition = VignettePosition.TopAndBottom) }
    ) {
        ScalingLazyColumn(modifier = Modifier.fillMaxSize()) {
            item {
                ListHeader {
                    Text(
                        text = "Apps",
                        color = TextSecondary,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Medium
                    )
                }
            }
            items(apps.chunked(2)) { row ->
                Row(
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    row.forEach { app ->
                        AppIcon(app = app, onClick = { onAppClick(app.label) })
                    }
                }
            }
        }
    }
}

@Composable
private fun AppIcon(app: AppEntry, onClick: () -> Unit) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Button(onClick = onClick) {
            Text(text = app.icon, fontSize = 20.sp)
        }
        Spacer(Modifier.height(4.dp))
        Text(text = app.label, color = TextPrimary, fontSize = 11.sp)
    }
}
