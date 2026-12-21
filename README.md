# Automatic Number Saver (formerly My Medical Phone Diary) - recovered source

Recovered from `app-debug-1.apk` (package `com.mymedical.phonediary`, version 1.0, versionCode 1).

## Build

Requires Node.js 22+, JDK 21 and Android Studio with Android SDK 36.

```
npm install
npx cap sync android
cd android
./gradlew assembleDebug      # Windows: gradlew.bat assembleDebug
```

Output: `android/app/build/outputs/apk/debug/app-debug.apk`

## What is original and what is reconstructed

| Part | Status |
| --- | --- |
| `www/` (HTML, CSS, JS) | Original files, byte for byte, with their comments |
| Icons, splash images | Original images from the APK |
| Kotlin files | Rewritten from bytecode. Names are original, comments and formatting are not |
| Manifest, styles, XML | Rebuilt from the compiled resources |
| Gradle files | Capacitor template plus library versions read from the APK |

Values an APK does not contain, so they are assumptions:

- `exportSchema = false` in `AppDatabase.kt`
- KSP version `2.2.20-2.0.4`
- Capacitor `8.6.2` (8.6.1 has identical Android code)

The signing key cannot be recovered from an APK.

## Changes after recovery
- App renamed to "Automatic Number Saver" (app label, screen title, share subject, messages).
- New launcher icon (res/mipmap-*, background colour #173C91). 512x512 copy: app-icon-512.png.
- Kept on purpose, so old data and backups still work: package name `com.mymedical.phonediary`,
  backup format id `my-medical-phone-diary-backup`.
- Automatic names are now "Customer N" (were "My Medical N"). Entries already saved keep their old name.
- Export and backup file names now start with `automatic-number-saver-`.
- New splash images with the new icon.
