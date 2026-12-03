# Watch Sim

An Android app that turns any phone or tablet into a **Wear OS watch simulator**: a round,
watch-sized viewport rendered on the device screen, complete with a bezel, crown, watch face,
notification stream, app launcher, and an ambient (always-on) mode — useful for previewing
and demoing Wear OS UI patterns without a Wear device.

Built with Kotlin and Jetpack Compose (Material 3) plus the official **Wear Compose**
libraries — the round screens use real Wear OS components (`ScalingLazyColumn`,
`ListHeader`, `Chip`, `TimeText`, `CircularProgressIndicator`) rendered inside the
simulated circular viewport. No special permissions required — it is a plain phone app.

## Features

- **Round device chrome** — circular bezel with radial shading, side crown and button,
  sized to fit any screen.
- **Watch face** — live analog clock (60 ticks, hour/minute/second hands), date,
  heart-rate and battery complications. Tap the face to open the app launcher.
- **Alerts** — Wear OS-style notification stream in a `ScalingLazyColumn` (edge scaling
  and centering tuned for round displays) with swipe-to-dismiss and a "Clear all" chip.
- **App launcher** — 2-column grid of round app icons; the Fit app opens the sample screen.
- **Sample app (Workout)** — animated progress ring, elapsed time, distance,
  pause/resume and stop controls.
- **Ambient mode toggle** — dims colors, hides the second hand and minor ticks, and slows
  the clock to minute-granularity updates, mirroring Wear OS always-on behavior.

## Project layout

```
app/src/main/java/dev/vibe/watchsim/
├── MainActivity.kt
└── ui/
    ├── SimulatorScreen.kt      # device chrome, screen routing, ambient toggle
    ├── WatchFaceScreen.kt      # analog clock, date, complications
    ├── NotificationsScreen.kt  # swipe-dismissable alert stream
    ├── AppLauncherScreen.kt    # round app icon grid
    ├── WorkoutScreen.kt        # sample app with progress ring
    └── theme/Theme.kt          # dark color scheme + shared palette
```

## Build & run

Requirements: JDK 17, Android SDK with platform 35.

```bash
./gradlew :app:assembleDebug
adb install app/build/outputs/apk/debug/app-debug.apk
```

Or open the project in Android Studio and press Run. Every push and pull request runs
the same build in CI (`.github/workflows/build.yml`), which also publishes the debug APK
as a workflow artifact. Configure the simulator from the chip row below the watch: switch screens
(Watch face / Alerts / Apps / Workout) and flip **Ambient mode** to preview always-on
rendering.
