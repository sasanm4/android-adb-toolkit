# Geek Help — Android App

Read-only device diagnostics for written smartphone support, by **Sasan M — Written Geek Help Delivered**.

The app shows manufacturer, model, Android version/build, battery level, and free storage, and lets the owner **copy or share a plain-text report**. No permissions, no accounts, no tracking, nothing sent anywhere by the app itself.

## Source layout

```
geek-help-app/
  app/build.gradle.kts
  app/src/main/AndroidManifest.xml
  app/src/main/java/com/sasanm/geekhelp/MainActivity.kt
```

Plain Kotlin + Android SDK, no third-party dependencies, no Compose — deliberately simple and auditable.

## Build the APK

Requirements: Android Studio (latest stable) with SDK 35, JDK 17.

1. Open Android Studio → **Open** → select the `geek-help-app` folder.
2. Let Gradle sync (it will download the Android Gradle Plugin and Kotlin plugin).
   - If prompted, add a root `settings.gradle.kts` with `include(":app")` and plugin versions matching your Android Studio template, plus the Gradle wrapper via **File → Sync** / `gradle wrapper`.
3. Debug APK: **Build → Build App Bundle(s) / APK(s) → Build APK(s)**, or:

```bash
./gradlew assembleDebug
# APK: app/build/outputs/apk/debug/app-debug.apk
```

4. Install on a test device:

```bash
adb install -r app/build/outputs/apk/debug/app-debug.apk
```

5. Release: **Build → Generate Signed App Bundle / APK**, create/choose a keystore, build `assembleRelease`.

## Safety

Review the report before sharing. Never share PINs, OTPs, passwords, or crypto seed phrases with any support helper — including me.
