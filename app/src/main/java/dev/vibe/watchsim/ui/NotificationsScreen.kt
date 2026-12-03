package dev.vibe.watchsim.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.wear.compose.foundation.SwipeToDismissValue
import androidx.wear.compose.foundation.lazy.ScalingLazyColumn
import androidx.wear.compose.foundation.lazy.items
import androidx.wear.compose.foundation.lazy.rememberScalingLazyListState
import androidx.wear.compose.foundation.rememberSwipeToDismissBoxState
import androidx.wear.compose.material.AppCard
import androidx.wear.compose.material.Chip
import androidx.wear.compose.material.ChipDefaults
import androidx.wear.compose.material.ListHeader
import androidx.wear.compose.material.PositionIndicator
import androidx.wear.compose.material.Scaffold
import androidx.wear.compose.material.SwipeToDismissBox
import androidx.wear.compose.material.TimeText
import androidx.wear.compose.material.Vignette
import androidx.wear.compose.material.VignettePosition
import dev.vibe.watchsim.ui.theme.TextPrimary
import dev.vibe.watchsim.ui.theme.TextSecondary

data class WatchNotification(
    val id: Int,
    val app: String,
    val icon: String,
    val title: String,
    val body: String,
    val time: String,
    val tint: Color
)

private val sampleNotifications = listOf(
    WatchNotification(1, "Messages", "💬", "Alex", "Are we still on for lunch at 1?", "2m", Color(0xFF5C6BC0)),
    WatchNotification(2, "Calendar", "📅", "Design review", "In 15 minutes · Meet link attached", "10m", Color(0xFF26A69A)),
    WatchNotification(3, "Gmail", "✉️", "New sign-in", "A new device just signed in to your account", "1h", Color(0xFFEF5350)),
    WatchNotification(4, "Fit", "💪", "Goal reached", "You hit 8,000 steps today", "3h", Color(0xFF66BB6A))
)

@Composable
fun NotificationsScreen(ambient: Boolean, modifier: Modifier = Modifier) {
    var items by remember { mutableStateOf(sampleNotifications) }
    val listState = rememberScalingLazyListState()
    val ambientModifier = if (ambient) Modifier.graphicsLayer(alpha = 0.55f) else Modifier

    Scaffold(
        modifier = modifier.then(ambientModifier),
        timeText = { TimeText() },
        vignette = { Vignette(vignettePosition = VignettePosition.TopAndBottom) },
        positionIndicator = { PositionIndicator(scalingLazyListState = listState) }
    ) {
        ScalingLazyColumn(state = listState, modifier = Modifier.fillMaxSize()) {
            item {
                ListHeader {
                    Text(
                        text = "Alerts",
                        color = TextPrimary,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
            if (items.isEmpty()) {
                item { EmptyState() }
            } else {
                item {
                    Chip(
                        label = { Text(text = "Clear all", fontSize = 13.sp) },
                        onClick = { items = emptyList() },
                        colors = ChipDefaults.secondaryChipColors(),
                        modifier = Modifier.padding(bottom = 6.dp)
                    )
                }
                items(items, key = { it.id }) { notification ->
                    val dismissState = rememberSwipeToDismissBoxState(
                        confirmStateChange = { value ->
                            if (value == SwipeToDismissValue.Dismissed) {
                                items = items.filterNot { it.id == notification.id }
                            }
                            true
                        }
                    )
                    SwipeToDismissBox(state = dismissState) {
                        AppCard(
                            onClick = { },
                            appName = { Text(text = notification.app, maxLines = 1) },
                            time = { Text(text = notification.time) },
                            title = {
                                Text(
                                    text = notification.title,
                                    fontWeight = FontWeight.SemiBold,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            },
                            appImage = { Text(text = notification.icon, fontSize = 16.sp) }
                        ) {
                            Text(
                                text = notification.body,
                                maxLines = 2,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun EmptyState() {
    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "🌙", fontSize = 28.sp)
        Spacer(Modifier.height(8.dp))
        Text(text = "All clear", color = TextSecondary, fontSize = 13.sp)
        Spacer(Modifier.height(40.dp))
    }
}
