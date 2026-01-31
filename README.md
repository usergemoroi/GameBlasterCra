# GameBlaster Pro 3.1

**GameBlaster Pro** is an Android gaming utility application that provides overlay functionality for supported mobile games. This project has been reconstructed from the original APK to provide a clean, buildable Android Studio project.

## Features

- 🎮 **Game Overlay Service**: Provides floating controls and overlays for supported games
- 📱 **Game Detection**: Automatically detects installed supported games
- 🔐 **User Authentication**: Simple login system
- 🎯 **Floating Widget**: Customizable floating button with drag-and-drop functionality
- 🎨 **Modern UI**: Dark theme with Material Design components

## Supported Games

- PUBG Mobile (Global) - `com.tencent.ig`
- PUBG Mobile (India) - `com.pubg.imobile`
- PUBG Mobile (Korea) - `com.pubg.krmobile`
- PUBG Mobile (Vietnam) - `com.vng.pubgmobile`
- PUBG Mobile (Taiwan) - `com.rekoo.pubgm`

## Requirements

- Android Studio Arctic Fox or newer
- Android SDK 21 (Lollipop) or higher
- Java 8 or higher
- Gradle 8.0

## Building the Project

### Using Android Studio

1. Clone the repository:
   ```bash
   git clone <repository-url>
   cd gameblaster-pro
   ```

2. Open the project in Android Studio:
   - File → Open → Select the project folder

3. Sync Gradle files:
   - Click "Sync Now" when prompted, or
   - File → Sync Project with Gradle Files

4. Build the APK:
   - Build → Build Bundle(s) / APK(s) → Build APK(s)

### Using Command Line

1. Navigate to project directory:
   ```bash
   cd /path/to/gameblaster-pro
   ```

2. Make gradlew executable (Linux/Mac):
   ```bash
   chmod +x gradlew
   ```

3. Build debug APK:
   ```bash
   ./gradlew assembleDebug
   ```

4. Build release APK:
   ```bash
   ./gradlew assembleRelease
   ```

The built APK will be located in `app/build/outputs/apk/`

## Installation

1. Enable "Install from Unknown Sources" in Android settings
2. Install the generated APK
3. Grant required permissions:
   - Storage permissions
   - Overlay permission (for floating widget)
   - Notification permission

## Usage

1. **Login**: 
   - Default credentials: `admin` / `admin`
   
2. **Scan Games**:
   - Click "Scan" button to detect installed supported games
   
3. **Start Service**:
   - Click "Start Service" to activate the overlay
   - A floating button will appear on your screen
   
4. **Using Overlay**:
   - Drag the floating button to reposition it
   - Tap to open GameBlaster controls
   - Use close button to stop the service

## Project Structure

```
GameBlaster-Pro/
├── app/
│   ├── src/
│   │   └── main/
│   │       ├── java/com/eternal/xdsdk/
│   │       │   ├── GameBlasterApplication.java
│   │       │   ├── LoginActivity.java
│   │       │   ├── MainActivity.java
│   │       │   ├── FloaterService.java
│   │       │   ├── GameInfo.java
│   │       │   └── GamesAdapter.java
│   │       ├── res/
│   │       │   ├── layout/
│   │       │   ├── drawable/
│   │       │   ├── values/
│   │       │   └── mipmap-*/
│   │       └── AndroidManifest.xml
│   ├── build.gradle
│   └── proguard-rules.pro
├── gradle/
│   └── wrapper/
│       └── gradle-wrapper.properties
├── build.gradle
├── settings.gradle
├── gradle.properties
├── .gitignore
└── README.md
```

## Permissions Explained

- **INTERNET** & **ACCESS_NETWORK_STATE**: For online features
- **SYSTEM_ALERT_WINDOW**: Required for overlay functionality
- **FOREGROUND_SERVICE**: Keeps the overlay service running
- **STORAGE**: For saving preferences and game data
- **VIBRATE** & **WAKE_LOCK**: For haptic feedback and keeping screen active

## Development

### Adding New Games

To add support for new games, update the `supportedGames` array in `MainActivity.java`:

```java
String[] supportedGames = {
    "com.tencent.ig",
    "com.your.new.game"  // Add your game package here
};
```

### Customizing Overlay

Edit `layout_floating_button.xml` and `FloaterService.java` to customize the floating widget appearance and behavior.

## Troubleshooting

### Build Errors

- **Gradle sync failed**: Ensure you have the correct Android SDK installed
- **Missing dependencies**: Run `./gradlew clean build --refresh-dependencies`

### Runtime Issues

- **Overlay not showing**: Check overlay permission is granted
- **Service stops**: Disable battery optimization for the app
- **Game not detected**: Verify the game package name is correct

## Technical Details

- **Package Name**: `com.eternal.xdsdk`
- **Min SDK**: 21 (Android 5.0 Lollipop)
- **Target SDK**: 34 (Android 14)
- **Version**: 3.1 (Build 31)

## License

This project is for educational purposes only. Respect game developers' terms of service when using overlay applications.

## Disclaimer

This application is reconstructed from a decompiled APK for educational and development purposes. Use responsibly and in accordance with applicable laws and game terms of service.

## Support

For issues and questions:
- Check existing issues in the repository
- Create a new issue with detailed information
- Include logs and device information when reporting bugs

---

**Version**: 3.1 Final  
**Last Updated**: January 2026
