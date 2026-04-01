# ThermoConvert (Technical Assessment)

Android MVP built with Kotlin and Jetpack Compose.

## Features

- First screen with:
  - Temperature input field (hint: `Enter temperature`)
  - Unit selection (`Celsius`, `Fahrenheit`, `Kelvin`)
  - `CONVERT` button
- Validation rules:
  - Empty input -> `Input field cannot be empty!`
  - Unit not selected -> `You must select a temperature unit!`
  - Negative Kelvin -> `Temperature in Kelvin cannot be negative!`
- Second screen shows:
  - Input value formatted to 2 decimals
  - Converted values in the remaining two units
- Conversion logic follows the formulas from the assessment document.

## Tech Stack

- Kotlin
- Jetpack Compose (Material 3)
- Android SDK 36
- Unit tests with JUnit4
- Instrumentation UI tests with Compose UI Test

## Project Structure

- `MainActivity` - input and validation screen
- `ResultActivity` - conversion result screen
- `TemperatureConverter` - conversion formulas and formatting
- `InputValidator` - validation rules

## How to Run

1. Open project in Android Studio.
2. Sync Gradle.
3. Run on an emulator/device (API 34+).

## Compile Guide

### Android Studio

1. Open the project.
2. Wait for Gradle sync to finish.
3. Build debug APK:
   - `Build` -> `Build Bundle(s) / APK(s)` -> `Build APK(s)`
4. Build release APK (optional):
   - `Build` -> `Generate Signed Bundle / APK`
   - follow the keystore/signing steps

### Command Line

- Build debug APK:
  - `./gradlew assembleDebug`
- Build release APK:
  - `./gradlew assembleRelease`
- Install debug build to connected device/emulator:
  - `./gradlew installDebug`
- Install release build to connected device/emulator:
  - `./gradlew installRelease`

Generated APK paths:
- Debug: `app/build/outputs/apk/debug/app-debug.apk`
- Release: `app/build/outputs/apk/release/app-release.apk`

## Install Guide

### Install from Android Studio

1. Connect a device (USB debugging enabled) or start an emulator.
2. Click `Run` in Android Studio.
3. Select the target device and deploy.

### Install with ADB (command line)

1. Connect device or launch emulator.
2. Verify device is detected:
   - `adb devices`
3. Install debug APK:
   - `adb install -r app/build/outputs/apk/debug/app-debug.apk`

If install fails due to signature/version mismatch, uninstall old app first:
- `adb uninstall com.shivansh.conversion`
- then run install again.

## How to Test

- Unit tests:
  - `./gradlew test`
- Instrumented tests (requires emulator/device):
  - `./gradlew connectedAndroidTest`

## Notes

- Input and result values are formatted to 2 decimal places.
- Result screen keeps `30dp` padding on all sides as required.
