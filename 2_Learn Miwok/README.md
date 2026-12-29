# Learn Miwok

An Android app for learning Miwok vocabulary across four categories with audio pronunciation, built with Java and classic Android Views (XML layouts).

## Tech Stack
- **Language:** Java (`sourceCompatibility` / `targetCompatibility`: Java 17)
- **UI:** Android Views / XML (`ViewPager`, `TabLayout` / `Fragment`, `ListView`)
- **Build:** Gradle `8.14.8` / AGP `8.13.2` (managed from the monorepo root)
- **SDK:** `minSdk 24`, `targetSdk 34`, `compileSdk 34`
- **Dependencies:** `appcompat`, `viewpager`, `legacy-support-v4`, `material` (versions in root `gradle/libs.versions.toml`)

## Features
- Swipeable category tabs powered by `ViewPager` and `CategoryAdapter`:
  - **Numbers** (`NumbersFragment`)
  - **Family** (`FamilyFragment`)
  - **Colors** (`ColorsFragment`)
  - **Phrases** (`PhrasesFragment`)
- Word list rows displaying the Miwok word, English translation, and category illustrations (`Word`, `WordAdapter`, `list_item.xml`)
- Tap-to-play audio pronunciation using 38 bundled `.mp3` clips in `res/raw/`

## How to Build & Run

Run all Gradle commands from the **monorepo root** (`tutorial-clones/`):

```bash
# Build debug APK
./gradlew :learn-miwok:assembleDebug

# Build signed release APK (requires root local.properties + keystore)
./gradlew :learn-miwok:assembleRelease
```

### APK Output Locations
- **Debug:** `2_Learn Miwok/app/build/outputs/apk/debug/learn-miwok-debug.apk`
- **Release:** `2_Learn Miwok/app/build/outputs/apk/release/learn-miwok-release.apk`

### Install & Launch on Device
```bash
adb install -r "2_Learn Miwok/app/build/outputs/apk/debug/learn-miwok-debug.apk"
adb shell am start -n com.example.miwok/.MainActivity
```

In Android Studio, open the **monorepo root** (`tutorial-clones/`), select the `:learn-miwok` module and desired **Build Variant** (`debug` or `release`), and click **Run**.
