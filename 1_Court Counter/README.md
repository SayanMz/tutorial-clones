# Court Counter

A simple single-screen basketball scorekeeper Android app built with Java and classic Android Views (XML layouts).

## Tech Stack
- **Language:** Java (`sourceCompatibility` / `targetCompatibility`: Java 17)
- **UI:** Android Views / XML (`activity_main.xml`, `AppCompatActivity`)
- **Build:** Gradle `8.14.8` / AGP `8.13.2` (managed from the monorepo root)
- **SDK:** `minSdk 24`, `targetSdk 34`, `compileSdk 34`
- **Dependencies:** `appcompat`, `material`, `constraintlayout` (versions in root `gradle/libs.versions.toml`)

## Features
- Track **+3**, **+2**, and **+1** point scores for **Team A** and **Team B**
- **Reset** button to clear the score

> **Known Issue:** In `MainActivity.java`, Team A and Team B currently share a single `score` variable instead of separate `scoreTeamA` and `scoreTeamB` fields.

## How to Build & Run

Run all Gradle commands from the **monorepo root** (`tutorial-clones/`):

```bash
# Build debug APK
./gradlew :court-counter:assembleDebug

# Build signed release APK (requires root local.properties + keystore)
./gradlew :court-counter:assembleRelease
```

### APK Output Locations
- **Debug:** `1_Court Counter/app/build/outputs/apk/debug/court-counter-debug.apk`
- **Release:** `1_Court Counter/app/build/outputs/apk/release/court-counter-release.apk`

### Install & Launch on Device
```bash
adb install -r "1_Court Counter/app/build/outputs/apk/release/court-counter-release.apk"
adb shell am start -n com.example.courtcounter/.MainActivity
```

In Android Studio, open the **monorepo root** (`tutorial-clones/`), select the `:court-counter` module and desired **Build Variant** (`debug` or `release`), and click **Run**.
