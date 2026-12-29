# Monorepo Gradle Setup

This repository uses a centralized Gradle build configuration at the root level so sub-projects do not need their own wrappers, `settings.gradle`, top-level `build.gradle`, or duplicated SDK settings.

## Centralized Root Build System (`/`)
- **`settings.gradle`**: Repository-wide `pluginManagement` and `dependencyResolutionManagement`, plus an `addSubproject(name, path)` helper for registering sub-projects.
- **`build.gradle`**: Root `subprojects` block automatically applying `compileSdk 34`, `minSdk 24`, `targetSdk 34`, and Java 17 compatibility to all current and future sub-modules.
- **`gradle/libs.versions.toml`**: Centralized Gradle Version Catalog managing AGP (`8.13.2`), Kotlin (`2.2.21`), and library dependencies (`appcompat`, `material`, `constraintlayout`, `viewpager`, `legacy-support-v4`, `junit`, `espresso`).
- **`gradle.properties`**: Shared JVM arguments and AndroidX properties.
- **Root Gradle Wrapper**: `gradlew`, `gradlew.bat`, and Gradle `8.14.8` configured at the project root.


## Adding a New Sub-Project
1. Delete any `gradlew`, `gradlew.bat`, `gradle/`, `settings.gradle`, top-level `build.gradle`, `local.properties`, `gradle.properties`, or `.gradle/` inside the new sub-project folder.
2. Register the app module in root `settings.gradle`:
   ```groovy
   addSubproject('my-new-app', 'MyNewApp/app')
   ```
3. Simplify its `app/build.gradle`:
   ```groovy
   plugins {
       alias(libs.plugins.android.application)
   }

   android {
       namespace 'com.example.mynewapp'

       defaultConfig {
           applicationId "com.example.mynewapp"
           versionCode 1
           versionName "1.0"
       }
   }

   dependencies {
       implementation libs.androidx.appcompat
       implementation libs.google.material
   }
   ```
4. Build it from the root terminal:
   ```bash
   ./gradlew :my-new-app:assembleDebug
   ```

## Verification
- `./gradlew :court-counter:assembleDebug` completed with **BUILD SUCCESSFUL** (34 actionable tasks).
- `./gradlew :learn-miwok:assembleDebug` completed with **BUILD SUCCESSFUL** (34 actionable tasks).
- `./gradlew :mioamore-shop:assembleDebug` completed with **BUILD SUCCESSFUL** (34 actionable tasks).
- `./gradlew :quake-report:assembleRelease` completed with **BUILD SUCCESSFUL** (45 actionable tasks).
