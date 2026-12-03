# Watch Sim

An Android app that turns any phone or tablet into a **Wear OS watch simulator**: a round,
watch-sized viewport rendered on the device screen, complete with a bezel, crown, watch face,
notification stream, app launcher, and an ambient (always-on) mode — useful for previewing
and demoing Wear OS UI patterns without a Wear device.

Built with Kotlin and Jetpack Compose (Material 3) plus the official **Wear Compose**
libraries. Every watch screen is built from native Wear OS components — `Scaffold`,
`TimeText`, `Vignette`, `PositionIndicator`, `ScalingLazyColumn`, `ListHeader`, `Chip`,
`AppCard`, `Button`, `SwipeToDismissBox`, and `CircularProgressIndicator` — rendered
inside the simulated circular viewport and themed with Wear's own `MaterialTheme`.
No special permissions required — it is a plain phone app.

## Features

- **Round device chrome** — circular bezel with radial shading, side crown and button,
  sized to fit any screen.
- **Watch face** — live analog clock (60 ticks, hour/minute/second hands), date,
  heart-rate and battery complications. Tap the face to open the app launcher.
- **Alerts** — native Wear notification `AppCard`s (app name, icon, time header) in a
  `ScalingLazyColumn`, swipe-to-dismiss via Wear's `SwipeToDismissBox`, curved
  `PositionIndicator` scrollbar, and a "Clear all" `Chip`.
- **App launcher** — round Wear `Button` icons in a scaled list with header.
- **Sample app (Workout)** — Wear `CircularProgressIndicator` ring, elapsed time,
  distance, and circular Wear `Button` controls.
- **Wear screen scaffolding** — every app screen uses Wear `Scaffold` with `TimeText`
  and `Vignette` slots; ambient mode dims content like an always-on display.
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
