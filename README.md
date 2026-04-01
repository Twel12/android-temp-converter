# ThermoConvert

Simple Android temperature converter built with Kotlin and Jetpack Compose.

## Features

- Input temperature and select unit (`Celsius`, `Fahrenheit`, `Kelvin`)
- Validation:
  - `Input field cannot be empty!`
  - `You must select a temperature unit!`
  - `Temperature in Kelvin cannot be negative!`
- Result screen shows input value and converted values in the other two units

## Tech

- Kotlin
- Jetpack Compose (Material 3)
- Android SDK 36

## Structure

- `ui/main/MainActivity` - input screen
- `ui/result/ResultActivity` - result screen
- `domain/converter/TemperatureConverter` - conversion formulas
- `domain/validation/InputValidator` - validation logic
- `domain/model/*` - shared models

## Build & Install

- Build debug: `./gradlew assembleDebug`
- Install debug: `./gradlew installDebug`

APK output:
- `app/build/outputs/apk/debug/app-debug.apk`

## Test

- Unit tests: `./gradlew test`
- Instrumented tests: `./gradlew connectedAndroidTest`
