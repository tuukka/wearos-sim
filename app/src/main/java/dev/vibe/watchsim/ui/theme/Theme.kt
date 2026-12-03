package dev.vibe.watchsim.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.wear.compose.material.Colors
import androidx.wear.compose.material.MaterialTheme as WearMaterialTheme

val Accent = Color(0xFF8AB4F8)
val AccentAmbient = Color(0xFF757575)
val TickColor = Color(0x59FFFFFF)
val TickAmbient = Color(0x33FFFFFF)
val SimBg = Color(0xFF0B0E14)
val BezelLight = Color(0xFF3A3F4B)
val BezelDark = Color(0xFF14161C)
val CardBg = Color(0xFF1B202B)
val TextPrimary = Color(0xFFF2F4F8)
val TextSecondary = Color(0xFF9AA3B2)

private val DarkColors = darkColorScheme(
    primary = Accent,
    background = SimBg,
    surface = CardBg,
    onPrimary = Color(0xFF0B0E14),
    onBackground = TextPrimary,
    onSurface = TextPrimary
)

private val WearColors = Colors(
    primary = Accent,
    onPrimary = Color(0xFF0B0E14),
    secondary = Accent,
    background = Color.Black,
    surface = CardBg,
    onBackground = TextPrimary,
    onSurface = TextPrimary,
    error = Color(0xFFEF5350)
)

@Composable
fun WatchSimTheme(content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = DarkColors) {
        WearMaterialTheme(colors = WearColors) {
            content()
        }
    }
}
