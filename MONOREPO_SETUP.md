# Monorepo Gradle Setup

This repository uses a centralized Gradle build configuration at the root level so sub-projects do not need their own wrappers, `settings.gradle`, top-level `build.gradle`, or duplicated SDK settings.

## Centralized Root Build System (`/`)
- **`settings.gradle`**: Repository-wide `pluginManagement` and `dependencyResolutionManagement`, plus an `addSubproject(name, path)` helper for registering sub-projects.
- **`build.gradle`**: Root `subprojects` block automatically applying `compileSdk 34`, `minSdk 24`, `targetSdk 34`, and Java 17 compatibility to all current and future sub-modules.
- **`gradle/libs.versions.toml`**: Centralized Gradle Version Catalog managing AGP (`8.7.3`), Kotlin (`2.0.21`), and library dependencies (`appcompat`, `material`, `constraintlayout`, `junit`, `espresso`).
- **`gradle.properties`**: Shared JVM arguments and AndroidX properties.
- **Root Gradle Wrapper**: `gradlew`, `gradlew.bat`, and Gradle `8.11.1` configured at the project root.

## Cleaned Sub-Projects (`Court Counter/`)
- **Removed redundant files**: `gradlew`, `gradlew.bat`, `Court Counter/gradle/`, `Court Counter/build.gradle`, `Court Counter/settings.gradle`, `local.properties`, `gradle.properties`, and `.gradle/`.
- **Simplified `Court Counter/app/build.gradle`**: Removed duplicate SDK compile settings, declared `namespace 'com.example.courtcounter'`, and linked dependencies to `libs.versions.toml`.
- **Removed deprecated `package` attribute** from `Court Counter/app/src/main/AndroidManifest.xml`.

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
- `./gradlew :court-counter:assembleDebug` completed with **BUILD SUCCESSFUL** (32 actionable tasks).
