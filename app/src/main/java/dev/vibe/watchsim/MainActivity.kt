package dev.vibe.watchsim

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import dev.vibe.watchsim.ui.SimulatorScreen
import dev.vibe.watchsim.ui.theme.WatchSimTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            WatchSimTheme {
                SimulatorScreen()
            }
        }
    }
}
