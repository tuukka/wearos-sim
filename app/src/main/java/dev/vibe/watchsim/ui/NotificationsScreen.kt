package dev.vibe.watchsim.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.SwipeToDismissBox
import androidx.compose.material3.SwipeToDismissBoxValue
import androidx.compose.material3.Text
import androidx.compose.material3.rememberSwipeToDismissBoxState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.wear.compose.foundation.lazy.AutoCenteringParam
import androidx.wear.compose.foundation.lazy.ScalingLazyColumn
import androidx.wear.compose.foundation.lazy.items
import androidx.wear.compose.foundation.lazy.rememberScalingLazyListState
import androidx.wear.compose.material.Chip
import androidx.wear.compose.material.ChipDefaults
import androidx.wear.compose.material.ListHeader
import androidx.wear.compose.material.TimeText
import dev.vibe.watchsim.ui.theme.Accent
import dev.vibe.watchsim.ui.theme.CardBg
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

    Box(modifier = modifier.fillMaxSize()) {
        TimeText(modifier = Modifier.align(Alignment.TopCenter).padding(top = 4.dp))

        ScalingLazyColumn(
            state = listState,
            modifier = Modifier.fillMaxSize(),
            autoCentering = AutoCenteringParam(itemIndex = 0)
        ) {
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
                        onClick = { items = emptyList() },
                        colors = ChipDefaults.secondaryChipColors(),
                        modifier = Modifier.padding(bottom = 6.dp)
                    ) {
                        Text(text = "Clear all", fontSize = 13.sp)
                    }
                }
                items(items, key = { it.id }) { notification ->
                    val dismissState = rememberSwipeToDismissBoxState(
                        confirmValueChange = { value ->
                            if (value != SwipeToDismissBoxValue.Settled) {
                                items = items.filterNot { it.id == notification.id }
                                true
                            } else {
                                false
                            }
                        }
                    )
                    SwipeToDismissBox(
                        state = dismissState,
                        enableDismissFromStartToEnd = false,
                        backgroundContent = {
                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .clip(RoundedCornerShape(18.dp))
                                    .background(Color(0xFFEF5350)),
                                contentAlignment = Alignment.CenterEnd
                            ) {
                                Text(
                                    text = "✕",
                                    color = Color.White,
                                    fontSize = 16.sp,
                                    modifier = Modifier.padding(end = 20.dp)
                                )
                            }
                        }
                    ) {
                        NotificationCard(notification, ambient)
                    }
                }
            }
        }
    }
}

@Composable
private fun NotificationCard(notification: WatchNotification, ambient: Boolean) {
    Row(
        modifier = Modifier
            .fillMaxWidth(0.92f)
            .clip(RoundedCornerShape(18.dp))
            .background(if (ambient) CardBg.copy(alpha = 0.6f) else CardBg)
            .padding(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(38.dp)
                .clip(CircleShape)
                .background(notification.tint.copy(alpha = 0.25f)),
            contentAlignment = Alignment.Center
        ) {
            Text(text = notification.icon, fontSize = 17.sp)
        }
        Spacer(Modifier.width(10.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = notification.title,
                color = TextPrimary,
                fontSize = 13.sp,
                fontWeight = FontWeight.SemiBold,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Spacer(Modifier.height(2.dp))
            Text(
                text = notification.body,
                color = TextSecondary,
                fontSize = 11.sp,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
        }
        Spacer(Modifier.width(8.dp))
        Text(
            text = notification.time,
            color = TextSecondary,
            fontSize = 10.sp
        )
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
