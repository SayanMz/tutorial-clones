# Mio Amore Shop

A simple single-screen cake and cupcake ordering Android app built with Java and classic Android Views (XML layouts).

## Tech Stack
- **Language:** Java (`sourceCompatibility` / `targetCompatibility`: Java 17)
- **UI:** Android Views / XML (`activity_main.xml`, `AppCompatActivity`)
- **Build:** Gradle `8.14.8` / AGP `8.13.2` (managed from the monorepo root)
- **SDK:** `minSdk 24`, `targetSdk 34`, `compileSdk 34`
- **Dependencies:** `appcompat`, `material`, `constraintlayout` (versions in root `gradle/libs.versions.toml`)

## Features
- Enter customer **name** (`EditText`)
- Adjust quantities with **`+`** / **`-`** buttons for four items:
  - **Lemon Cake** — ₹120
  - **Vanilla Cake** — ₹540
  - **Chocolate Cake** — ₹330
  - **Birthday Cake** — ₹460
- **ORDER SUMMARY** button to generate and display the itemized order and total price in `₹`
- **ORDER NOW** button to share/send the order summary via an implicit `Intent.ACTION_SEND` intent

> **Note:** The four `CheckBox` views in `activity_main.xml` are not checked in `MainActivity.java`; order inclusion is based purely on each item's quantity being `> 0`.

## How to Build & Run

Run all Gradle commands from the **monorepo root** (`tutorial-clones/`):

```bash
# Build debug APK
./gradlew :mioamore-shop:assembleDebug

# Build signed release APK (requires root local.properties + keystore)
./gradlew :mioamore-shop:assembleRelease
```

### APK Output Locations
- **Debug:** `3_MioAmore Shop/app/build/outputs/apk/debug/mioamore-shop-debug.apk`
- **Release:** `3_MioAmore Shop/app/build/outputs/apk/release/mioamore-shop-release.apk`

### Install & Launch on Device
```bash
adb install -r "3_MioAmore Shop/app/build/outputs/apk/debug/mioamore-shop-debug.apk"
adb shell am start -n com.example.mioamoreshop/.MainActivity
```

In Android Studio, open the **monorepo root** (`tutorial-clones/`), select the `:mioamore-shop` module and desired **Build Variant** (`debug` or `release`), and click **Run**.
