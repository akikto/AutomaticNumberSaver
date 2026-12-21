# Automatic Number Saver

Offline Android app that saves every new incoming-call number into its own diary
(never into the phone's Contacts), names it "Customer 1", "Customer 2"… and lets you
rename, search, call, SMS, WhatsApp, share and back up the numbers.

- Package: `com.tiston.automaticnumbersaver`
- Stack: HTML/CSS/JS UI (`www/`), Capacitor 8, Kotlin, Room (SQLite), WorkManager
- Icon source: `app-icon.svg` (512x512 export: `app-icon-512.png`)

## Build

Requires Node.js 22+, JDK 21 and Android Studio with Android SDK 36.

```
npm install
npx cap sync android
cd android
./gradlew assembleDebug      # Windows: gradlew.bat assembleDebug
```

Debug APK: `android/app/build/outputs/apk/debug/app-debug.apk`

For Play Store, use Android Studio: Build > Generate Signed App Bundle / APK.

## History

Recovered from the debug APK of the earlier personal app "My Medical Phone Diary"
(`com.mymedical.phonediary`) and renamed. The package name changed, so this is a
separate app on the phone. To move old numbers: in the old app use Backup, then in
this app use Restore. Old backup files are accepted.
