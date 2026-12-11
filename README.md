# Browser (KitKat) — Standalone Gradle Build

Standalone Gradle build for AOSP KitKat **Browser** (`com.android.browser.kitkat`), buildable from the command line without Android Studio or AOSP platform builds.

## Prerequisites

- **JDK 17** (`java` / `javac` in `PATH` or `JAVA_HOME` set)
- **Android SDK** with `platforms;android-25` and `build-tools;35.0.0`
- **Internet access** on the first build for Gradle dependencies (`support-v13`, `support-v4`, `guava`)

## SDK Configuration

Set your SDK path in `local.properties` (gitignored):
```properties
sdk.dir=/media/pc/data/android-sdk
```
Or export `ANDROID_HOME=/media/pc/data/android-sdk`.

## Building

```bash
./gradlew assembleDebug
```
Output APK: `build/outputs/apk/debug/Browser-debug.apk`

For a release build:
```bash
./gradlew assembleRelease
```

## Installing & Testing via ADB

```bash
adb -s emulator-5554 install -r build/outputs/apk/debug/Browser-debug.apk
adb -s emulator-5554 shell am start -n com.android.browser.kitkat/com.android.browser.BrowserActivity
```

## Notes

- Uses `applicationId 'com.android.browser.kitkat'` and parameterized authorities (`${applicationId}`, `${applicationId}.home`, `${applicationId}.snapshots`) and preload permission so it installs side-by-side with the system Browser.
- Bundles AOSP KitKat `ex/common` under `libs_aosp/common` and public-SDK compatibility shims (`BrowserContract`, `Browser`, `WebAddress`, `EventLogTags`, `YesNoPreference`, `SeekBarPreference`, etc.) under `src_compat/`.
- Replaced `@*android:` private resource references, internal `View` field accesses (`mPadding*`, `mScroll*`, `mContext`, `mParent`), and removed platform-only calls (`WebView` hidden APIs, `MenuBuilder`, `StrictMode.Span`, `Process.readProcFile`).

## Screenshots

<p>
  <img src="screenshots/browser.png" alt="Browser" width="260" />
  <img src="screenshots/settings.png" alt="Holo Settings" width="260" />
  <img src="screenshots/user_agent.png" alt="Custom User Agent" width="260" />
</p>
