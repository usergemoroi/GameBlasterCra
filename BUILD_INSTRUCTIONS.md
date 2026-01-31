# Build Instructions for GameBlaster Pro

## Quick Start

This project has been completely reconstructed from the original APK file into a fully functional Android Studio project.

### Prerequisites

Before building, ensure you have:

1. **Android Studio** (Arctic Fox or newer recommended)
   - Download from: https://developer.android.com/studio

2. **Java Development Kit (JDK) 11 or higher**
   - Check version: `java -version`

3. **Android SDK**
   - Minimum SDK: API 21 (Android 5.0)
   - Target SDK: API 34 (Android 14)

### Building with Android Studio (Recommended)

1. **Open Project**
   ```
   Android Studio → File → Open → Select project folder
   ```

2. **Sync Gradle**
   - Wait for "Sync Now" banner to appear
   - Click "Sync Now" or go to File → Sync Project with Gradle Files
   - This will download all dependencies

3. **Build APK**
   - Build → Build Bundle(s) / APK(s) → Build APK(s)
   - Or use keyboard shortcut: `Ctrl+F9` (Windows/Linux) or `Cmd+F9` (Mac)

4. **Find Built APK**
   - Location: `app/build/outputs/apk/debug/app-debug.apk`
   - Android Studio will show a notification with "locate" link

### Building from Command Line

#### On Linux/Mac:

```bash
# Make gradlew executable (first time only)
chmod +x gradlew

# Build debug APK
./gradlew assembleDebug

# Build release APK (unsigned)
./gradlew assembleRelease

# Clean and rebuild
./gradlew clean assembleDebug
```

#### On Windows:

```cmd
# Build debug APK
gradlew.bat assembleDebug

# Build release APK (unsigned)
gradlew.bat assembleRelease

# Clean and rebuild
gradlew.bat clean assembleDebug
```

### Output Locations

- **Debug APK**: `app/build/outputs/apk/debug/app-debug.apk`
- **Release APK**: `app/build/outputs/apk/release/app-release-unsigned.apk`

## Signing Release APK (Optional)

For production release, you need to sign the APK:

1. **Create Keystore** (first time only):
   ```bash
   keytool -genkey -v -keystore gameblaster-key.jks -keyalg RSA -keysize 2048 -validity 10000 -alias gameblaster
   ```

2. **Sign APK**:
   ```bash
   jarsigner -verbose -sigalg SHA1withRSA -digestalg SHA1 -keystore gameblaster-key.jks app/build/outputs/apk/release/app-release-unsigned.apk gameblaster
   ```

3. **Zipalign** (optimize):
   ```bash
   zipalign -v 4 app/build/outputs/apk/release/app-release-unsigned.apk GameBlaster-Pro-3.1-signed.apk
   ```

## Troubleshooting

### Common Issues

1. **Gradle sync failed**
   - Solution: File → Invalidate Caches → Invalidate and Restart

2. **SDK not found**
   - Solution: Install Android SDK through Android Studio SDK Manager

3. **Build fails with "Execution failed for task ':app:mergeDebugResources'"**
   - Solution: Clean project: `./gradlew clean` then rebuild

4. **OutOfMemoryError during build**
   - Solution: Increase heap size in `gradle.properties`:
     ```
     org.gradle.jvmargs=-Xmx4096m
     ```

### Verification

After building, verify the APK:

```bash
# Check APK contents
unzip -l app/build/outputs/apk/debug/app-debug.apk

# Verify APK signature (for signed APKs)
jarsigner -verify -verbose -certs GameBlaster-Pro-3.1-signed.apk
```

## Installation on Device

### Debug Build

```bash
# Install via adb
adb install app/build/outputs/apk/debug/app-debug.apk

# Or manually:
# 1. Copy APK to device
# 2. Enable "Install from Unknown Sources"
# 3. Tap APK file to install
```

### Required Permissions

The app will request:
- Storage permissions
- Overlay permission (Draw over other apps)
- Notification permission

## Development Tips

### Changing App Name

Edit `app/src/main/res/values/strings.xml`:
```xml
<string name="app_name">Your New Name</string>
```

### Changing Package Name

1. Edit `app/build.gradle`:
   ```gradle
   defaultConfig {
       applicationId "com.yourcompany.appname"
   }
   ```

2. Rename package directories and update imports

### Adding Dependencies

Add to `app/build.gradle`:
```gradle
dependencies {
    implementation 'your.library:name:version'
}
```

## Project Statistics

- **Total Java Classes**: 6
- **Total Layouts**: 4
- **Activities**: 2 (LoginActivity, MainActivity)
- **Services**: 1 (FloaterService)
- **Min SDK**: 21 (Android 5.0 Lollipop)
- **Target SDK**: 34 (Android 14)
- **Version Code**: 31
- **Version Name**: 3.1

## Support

For build issues:
1. Check Android Studio Build Output
2. Review `build/reports/` directory
3. Enable verbose gradle output: `./gradlew assembleDebug --stacktrace --info`

---

**Last Updated**: January 2026  
**Build System**: Gradle 8.0  
**Android Gradle Plugin**: 8.1.0
