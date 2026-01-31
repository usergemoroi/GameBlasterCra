# Changelog

All notable changes to this project will be documented in this file.

## [3.1] - 2026-01-31

### Reconstructed from APK

This is the initial reconstruction of GameBlaster Pro from the original APK file into a fully buildable Android Studio project.

#### Added
- Complete Android Studio project structure
- LoginActivity with authentication system
- MainActivity with game detection and service control
- FloaterService with overlay functionality
- GameInfo data model
- GamesAdapter for RecyclerView
- Complete UI layouts for all activities
- Material Design drawables and icons
- Comprehensive documentation (README, BUILD_INSTRUCTIONS, PROJECT_SUMMARY)
- Gradle build configuration
- ProGuard rules
- .gitignore for project

#### Features
- **Authentication**: Simple login system with default credentials
- **Game Detection**: Automatic detection of 5 PUBG Mobile variants
- **Overlay Service**: Draggable floating button with foreground service
- **Modern UI**: Dark theme with Material Design components
- **Permission Handling**: Proper Android 6.0+ permission requests
- **Notification**: Persistent notification for foreground service

#### Technical Details
- Package: `com.eternal.xdsdk`
- Min SDK: 21 (Android 5.0 Lollipop)
- Target SDK: 34 (Android 14)
- Version Code: 31
- Version Name: 3.1
- Build System: Gradle 8.0
- Language: Java 8

#### Supported Games
1. PUBG Mobile (Global) - `com.tencent.ig`
2. PUBG Mobile (India) - `com.pubg.imobile`
3. PUBG Mobile (Korea) - `com.pubg.krmobile`
4. PUBG Mobile (Vietnam) - `com.vng.pubgmobile`
5. PUBG Mobile (Taiwan) - `com.rekoo.pubgm`

#### Known Limitations
- Original native libraries and encrypted assets not fully reconstructed
- Simplified implementation compared to original APK
- Some obfuscated functionality could not be reverse-engineered

---

## Development Notes

### Decompilation Process
1. Used `apktool 2.7.0` for resource extraction
2. Used `jadx 1.5.0` for DEX to Java decompilation
3. Analyzed manifest and resource structure
4. Reconstructed clean source code based on decompiled output

### Project Reconstruction
- Created standard Android project structure
- Implemented all activities and services from scratch
- Designed modern UI layouts
- Set up proper build configuration
- Added comprehensive documentation

### Future Plans
- Add unit tests
- Implement UI tests
- Add more overlay features
- Improve game detection
- Add settings screen
- Consider Kotlin migration

---

## Version History

| Version | Date | Description |
|---------|------|-------------|
| 3.1 | 2026-01-31 | Initial reconstruction from APK |

---

**Note**: This changelog tracks the reconstructed project. Original APK development history is not available.
