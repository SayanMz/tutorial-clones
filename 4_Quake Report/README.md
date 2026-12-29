# Quake Report

An Android app that fetches and displays recent earthquake data from the USGS Earthquake API, built with Java and classic Android Views (XML layouts).

## Tech Stack
- **Language:** Java (`sourceCompatibility` / `targetCompatibility`: Java 17)
- **UI:** Android Views / XML (`ListView`, `AppCompatActivity`, `PreferenceFragment`)
- **Networking:** `HttpURLConnection`, `AsyncTaskLoader` (`androidx.loader`), JSON parsing
- **Build:** Gradle `8.14.8` / AGP `8.13.2` (managed from the monorepo root)
- **SDK:** `minSdk 24`, `targetSdk 34`, `compileSdk 34`
- **Dependencies:** `appcompat`, `material`, `constraintlayout` (versions in root `gradle/libs.versions.toml`)

## Features
- Fetches live earthquake records from the **USGS Earthquake API** (`https://earthquake.usgs.gov/fdsnws/event/1/query`)
- Displays each earthquake's **magnitude** (color-coded badge), **location** (offset and primary place), **date**, and **time** in a `ListView`
- Tapping an earthquake opens its USGS detail page in a web browser
- **Settings** screen (`SettingsActivity`) to filter by **minimum magnitude** and **order by** (most recent or magnitude)
- Empty state and connectivity check when no internet connection or results are available

## How to Build & Run

Run all Gradle commands from the **monorepo root** (`tutorial-clones/`):

```bash
# Build debug APK
./gradlew :quake-report:assembleDebug

# Build signed release APK (requires root local.properties + keystore)
./gradlew :quake-report:assembleRelease
```

### APK Output Locations
- **Debug:** `4_Quake Report/app/build/outputs/apk/debug/quake-report-debug.apk`
- **Release:** `4_Quake Report/app/build/outputs/apk/release/quake-report-release.apk`

### Install & Launch on Device
```bash
adb install -r "4_Quake Report/app/build/outputs/apk/release/quake-report-release.apk"
adb shell am start -n com.example.quakereport/.EarthquakeActivity
```

In Android Studio, open the **monorepo root** (`tutorial-clones/`), select the `:quake-report` module and desired **Build Variant** (`debug` or `release`), and click **Run**.
