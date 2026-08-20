# Android Automation Dashboard

A compact Android/Kotlin portfolio project that demonstrates a clean mobile dashboard for automation and trading-system monitoring.

The app uses **mock data only**. It contains no exchange credentials, API keys, private account information, or live trading execution.

## What it demonstrates

- Android app structure with Kotlin
- Jetpack Compose UI
- Dashboard cards and status indicators
- Immutable UI models
- Simple reducer/state-transition logic
- Clear separation between UI and data source
- Unit-testable business logic
- Safe public-demo architecture

## Dashboard sections

- **System status** — RUNNING / PAUSED
- **Account** — demo balance and available funds
- **Strategy** — symbol, timeframe, leverage, risk allocation
- **Position** — side, size, entry, PnL, ROI
- **Orders** — mock active orders
- **Safety** — trading enabled, daily-loss guard, emergency stop state

## Project structure

```text
android-automation-dashboard/
├── app/
│   ├── build.gradle.kts
│   └── src/
│       ├── main/
│       │   ├── AndroidManifest.xml
│       │   ├── java/com/viacheslavmatsko/automationdashboard/
│       │   │   ├── MainActivity.kt
│       │   │   ├── DashboardModels.kt
│       │   │   ├── DashboardRepository.kt
│       │   │   ├── DashboardReducer.kt
│       │   │   └── DashboardScreen.kt
│       │   └── res/values/
│       │       ├── strings.xml
│       │       └── styles.xml
│       └── test/java/com/viacheslavmatsko/automationdashboard/
│           └── DashboardReducerTest.kt
├── build.gradle.kts
├── settings.gradle.kts
├── gradle.properties
├── SECURITY.md
└── README.md
```

## Requirements

- Android Studio
- JDK 17
- Android SDK 35

## Build

```bash
./gradlew assembleDebug
```

On Windows:

```powershell
gradlew.bat assembleDebug
```

## Architecture note

`DashboardRepository` supplies mock state. `DashboardReducer` contains small state transitions such as pause/resume and emergency-stop handling. The Compose UI renders immutable `DashboardState`.

A production version could replace the mock repository with REST, WebSocket, local database, or service integrations without changing the overall UI model.

## Possible production extensions

- REST/WebSocket backend integration
- authentication
- encrypted local settings
- push notifications
- background monitoring
- charts and historical metrics
- multi-account dashboards
- localization
- offline caching
- audit/event log

## Freelance / custom development

I build Android utilities, Python automation, Telegram bots, trading-system tooling, monitoring workflows, and API integrations.

**Viacheslav Matsko**  
GitHub: `viacheslavmatsko`

> This repository is a software-engineering demonstration and is not financial advice.
