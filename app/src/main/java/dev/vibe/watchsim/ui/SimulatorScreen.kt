package dev.vibe.watchsim.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.absoluteOffset
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.min
import androidx.compose.ui.unit.sp
import dev.vibe.watchsim.ui.theme.BezelDark
import dev.vibe.watchsim.ui.theme.BezelLight
import dev.vibe.watchsim.ui.theme.SimBg
import dev.vibe.watchsim.ui.theme.TextSecondary

enum class SimScreen { WatchFace, Alerts, Launcher, Workout }

@Composable
fun SimulatorScreen() {
    var screen by remember { mutableStateOf(SimScreen.WatchFace) }
    var ambient by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(SimBg)
            .systemBarsPadding()
            .padding(16.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            contentAlignment = Alignment.Center
        ) {
            BoxWithConstraints {
                val deviceSize = min(maxWidth, maxHeight) - 24.dp
                WatchDevice(deviceSize, ambient) {
                    when (screen) {
                        SimScreen.WatchFace -> WatchFaceScreen(
                            ambient = ambient,
                            onOpenLauncher = { screen = SimScreen.Launcher }
                        )
                        SimScreen.Alerts -> NotificationsScreen(ambient = ambient)
                        SimScreen.Launcher -> AppLauncherScreen(
                            ambient = ambient,
                            onAppClick = { label -> if (label == "Fit") screen = SimScreen.Workout }
                        )
                        SimScreen.Workout -> WorkoutScreen(
                            ambient = ambient,
                            onFinish = { screen = SimScreen.WatchFace }
                        )
                    }
                }
            }
        }

        Spacer(Modifier.height(16.dp))

        SimControls(
            current = screen,
            ambient = ambient,
            onScreen = { screen = it },
            onAmbient = { ambient = it }
        )
    }
}

@Composable
private fun WatchDevice(size: Dp, ambient: Boolean, content: @Composable () -> Unit) {
    Box(modifier = Modifier.size(size)) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .clip(CircleShape)
                .background(Brush.radialGradient(listOf(BezelLight, BezelDark)))
        )
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(9.dp)
                .clip(CircleShape)
                .background(Color.Black)
        ) {
            content()
        }
        Box(
            modifier = Modifier
                .align(Alignment.CenterEnd)
                .absoluteOffset(x = 5.dp)
                .size(10.dp, 34.dp)
                .clip(RoundedCornerShape(4.dp))
                .background(BezelLight)
        )
        Box(
            modifier = Modifier
                .align(Alignment.CenterEnd)
                .absoluteOffset(x = 5.dp, y = 56.dp)
                .size(8.dp, 20.dp)
                .clip(RoundedCornerShape(4.dp))
                .background(BezelDark)
        )
    }
}

@Composable
private fun SimControls(
    current: SimScreen,
    ambient: Boolean,
    onScreen: (SimScreen) -> Unit,
    onAmbient: (Boolean) -> Unit
) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center
        ) {
            SimChip("Watch face", current == SimScreen.WatchFace) { onScreen(SimScreen.WatchFace) }
            Spacer(Modifier.width(8.dp))
            SimChip("Alerts", current == SimScreen.Alerts) { onScreen(SimScreen.Alerts) }
            Spacer(Modifier.width(8.dp))
            SimChip("Apps", current == SimScreen.Launcher) { onScreen(SimScreen.Launcher) }
            Spacer(Modifier.width(8.dp))
            SimChip("Workout", current == SimScreen.Workout) { onScreen(SimScreen.Workout) }
        }
        Spacer(Modifier.height(10.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
                text = "Ambient mode",
                color = TextSecondary,
                fontSize = 13.sp
            )
            Spacer(Modifier.width(8.dp))
            Switch(checked = ambient, onCheckedChange = onAmbient)
        }
    }
}

@Composable
private fun SimChip(label: String, selected: Boolean, onClick: () -> Unit) {
    FilterChip(
        selected = selected,
        onClick = onClick,
        label = { Text(label, fontSize = 12.sp) }
    )
}
