# Rail Seal Generator

Small native Android app for generating sequential security seal IDs for railcars.

## Features

- Native Android app written in Java.
- No login, database, or historic data storage.
- Works offline after installation.
- Generates seal IDs on the fly from a starting sequence.

## What it does

- Asks for railcar count, capped at 14.
- Asks for the starting security seal ID.
- Assumes 3 bottom gates per car.
- Asks for each car's lid count, defaulting to 5.
- Assigns seals in train order: all railcar lids first, then all railcar gates.
- Returns each car's:
  - `TopFirst`: seal for `Lid1`
  - `TopLast`: seal for `LidN`
  - `BottomFirst`: seal for `Gate1`
  - `BottomLast`: seal for `Gate3`

## Requirements

- Android Studio
- Android SDK installed through Android Studio
- JDK bundled with Android Studio, or any compatible local JDK

## Run in Android Studio

1. Open this folder in Android Studio.
2. Let Gradle Sync finish.
3. Select an emulator or connected Android device.
4. Click Run.

## Build from the command line

On Windows:

```powershell
.\gradlew.bat assembleDebug
```

On macOS or Linux:

```bash
./gradlew assembleDebug
```

The debug APK is created at:

```text
app/build/outputs/apk/debug/app-debug.apk
```

## Seal ID format

The seal ID can be purely numeric, such as `10001`, or have a prefix with a numeric ending, such as `SEAL-0001`. Numeric padding is preserved while the sequence increments.

## Publishing Notes

Do not commit `local.properties`, `.gradle/`, `.idea/`, or `build/` output folders. They are intentionally ignored because they are local machine or generated files.
