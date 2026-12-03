package dev.vibe.watchsim.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.wear.compose.foundation.lazy.AutoCenteringParam
import androidx.wear.compose.foundation.lazy.ScalingLazyColumn
import androidx.wear.compose.foundation.lazy.items
import androidx.wear.compose.material.ListHeader
import androidx.wear.compose.material.TimeText
import dev.vibe.watchsim.ui.theme.CardBg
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
    Box(modifier = modifier.fillMaxSize()) {
        TimeText(modifier = Modifier.align(Alignment.TopCenter).padding(top = 4.dp))

        ScalingLazyColumn(
            modifier = Modifier.fillMaxSize(),
            autoCentering = AutoCenteringParam(itemIndex = 0)
        ) {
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
                    horizontalArrangement = Arrangement.spacedBy(14.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    row.forEach { app ->
                        AppIcon(app = app, ambient = ambient, onClick = { onAppClick(app.label) })
                    }
                }
            }
        }
    }
}

@Composable
private fun AppIcon(app: AppEntry, ambient: Boolean, onClick: () -> Unit) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .clip(CircleShape)
            .background(Color.Transparent)
            .clickable(onClick = onClick)
            .padding(6.dp)
    ) {
        Box(
            modifier = Modifier
                .size(46.dp)
                .clip(CircleShape)
                .background(if (ambient) CardBg.copy(alpha = 0.6f) else CardBg),
            contentAlignment = Alignment.Center
        ) {
            Text(text = app.icon, fontSize = 20.sp)
        }
        Spacer(Modifier.height(4.dp))
        Text(text = app.label, color = TextPrimary, fontSize = 11.sp)
    }
}
