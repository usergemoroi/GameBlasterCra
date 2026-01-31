# GameBlaster Pro - Development Guide

## Introduction

This guide helps developers understand, modify, and extend the GameBlaster Pro Android application.

## Architecture Overview

### Application Components

```
GameBlaster Pro
│
├── Application Layer
│   └── GameBlasterApplication - App initialization
│
├── Presentation Layer
│   ├── LoginActivity - User authentication
│   └── MainActivity - Main dashboard
│
├── Service Layer
│   └── FloaterService - Overlay functionality
│
└── Data Layer
    ├── GameInfo - Game data model
    └── GamesAdapter - List adapter
```

### Flow Diagram

```
Start
  ↓
LoginActivity (Authentication)
  ↓
MainActivity
  ├── Scan Games → Display installed games
  ├── Start Service → FloaterService
  └── Stop Service → Stop FloaterService
```

## Key Components Explained

### 1. GameBlasterApplication

**Purpose**: Application-level initialization

**Key Methods**:
- `onCreate()` - App startup initialization
- `getAppContext()` - Provides static context access

**When to Modify**:
- Adding global app configuration
- Initializing third-party SDKs
- Setting up crash reporting

### 2. LoginActivity

**Purpose**: User authentication screen

**Features**:
- Input validation
- Permission requests
- Navigation to MainActivity

**Key Methods**:
- `attemptLogin()` - Validates credentials
- `checkPermissions()` - Requests runtime permissions

**Extension Points**:
- Add real authentication API
- Implement biometric login
- Add remember me functionality

### 3. MainActivity

**Purpose**: Main application dashboard

**Features**:
- Service control (Start/Stop)
- Game detection
- Game list display

**Key Methods**:
- `startFloaterService()` - Starts overlay service
- `stopFloaterService()` - Stops overlay service
- `checkInstalledGames()` - Scans for supported games

**Extension Points**:
- Add more game support
- Implement game-specific settings
- Add statistics tracking

### 4. FloaterService

**Purpose**: Foreground service for overlay

**Features**:
- Floating button
- Drag-and-drop
- Persistent notification

**Key Methods**:
- `onStartCommand()` - Service startup
- `createFloatingView()` - Creates overlay UI
- `createNotification()` - Sets up notification

**Extension Points**:
- Add more overlay controls
- Implement gesture recognition
- Add quick actions

## Adding New Features

### Adding a New Game

1. **Update MainActivity.java**:
```java
String[] supportedGames = {
    "com.tencent.ig",
    "com.your.new.game"  // Add here
};
```

2. **Update getGameName() method**:
```java
case "com.your.new.game":
    return "Your Game Name";
```

### Adding a New Screen

1. **Create Activity**:
```java
public class SettingsActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings);
    }
}
```

2. **Create Layout** (`res/layout/activity_settings.xml`)

3. **Add to Manifest**:
```xml
<activity android:name=".SettingsActivity"/>
```

4. **Navigate to it**:
```java
Intent intent = new Intent(this, SettingsActivity.class);
startActivity(intent);
```

### Adding Overlay Controls

1. **Update FloaterService.java**:
```java
private void addNewControl() {
    ImageButton newButton = new ImageButton(this);
    newButton.setOnClickListener(v -> {
        // Handle click
    });
    // Add to floating view
}
```

2. **Update layout** (`layout_floating_button.xml`)

## Working with Resources

### Adding New Drawables

1. Place image in `app/src/main/res/drawable/`
2. Reference in code: `R.drawable.your_image`
3. Use in XML: `@drawable/your_image`

### Adding New Strings

1. Edit `res/values/strings.xml`:
```xml
<string name="your_string">Your Text</string>
```

2. Use in code: `getString(R.string.your_string)`
3. Use in XML: `@string/your_string`

### Adding New Colors

1. Edit `res/values/colors.xml`:
```xml
<color name="your_color">#FF0000</color>
```

2. Use: `@color/your_color`

## Testing

### Unit Testing Setup

Add to `app/build.gradle`:
```gradle
testImplementation 'junit:junit:4.13.2'
testImplementation 'org.mockito:mockito-core:4.0.0'
```

Create test class:
```java
public class GameInfoTest {
    @Test
    public void testGameInfo() {
        GameInfo game = new GameInfo("Test", "com.test", true);
        assertEquals("Test", game.getName());
        assertTrue(game.isInstalled());
    }
}
```

### UI Testing

Add to `app/build.gradle`:
```gradle
androidTestImplementation 'androidx.test.espresso:espresso-core:3.5.1'
```

Create UI test:
```java
@Test
public void testLoginButton() {
    onView(withId(R.id.login_button))
        .perform(click());
}
```

## Debugging Tips

### Enable Verbose Logging

```java
private static final String TAG = "GameBlaster";

Log.d(TAG, "Debug message");
Log.e(TAG, "Error message", exception);
```

### Check Service Status

```bash
adb shell dumpsys activity services | grep GameBlaster
```

### View App Logs

```bash
adb logcat -s GameBlaster
```

### Inspect Layout

Android Studio → Tools → Layout Inspector

## Performance Optimization

### Memory Leaks

- Always unregister receivers
- Remove callbacks in `onDestroy()`
- Use weak references for long-lived objects

### Battery Optimization

- Stop services when not needed
- Use efficient wake locks
- Batch network requests

## Security Best Practices

### Permissions

- Request only necessary permissions
- Explain why permissions are needed
- Handle permission denials gracefully

### Data Storage

- Never store sensitive data in plain text
- Use Android Keystore for credentials
- Encrypt SharedPreferences if needed

## Code Style

### Naming Conventions

- Classes: `PascalCase`
- Methods: `camelCase`
- Constants: `UPPER_SNAKE_CASE`
- Resources: `lower_snake_case`

### Comments

```java
/**
 * Starts the floating overlay service.
 * Checks for overlay permission before starting.
 */
public void startFloaterService() {
    // Implementation
}
```

## Common Issues

### Issue: Service Stops Unexpectedly
**Solution**: Ensure it's a foreground service with notification

### Issue: Overlay Not Showing
**Solution**: Check overlay permission is granted

### Issue: Game Not Detected
**Solution**: Verify package name is correct

## Git Workflow

### Creating Feature Branch

```bash
git checkout -b feature/new-game-support
```

### Committing Changes

```bash
git add .
git commit -m "Add support for new game"
git push origin feature/new-game-support
```

## Build Variants

### Debug Build

```bash
./gradlew assembleDebug
```

### Release Build

```bash
./gradlew assembleRelease
```

### Custom Build Types

Add to `app/build.gradle`:
```gradle
buildTypes {
    beta {
        applicationIdSuffix ".beta"
        versionNameSuffix "-beta"
    }
}
```

## Continuous Integration

### GitHub Actions Example

```yaml
name: Android CI

on: [push]

jobs:
  build:
    runs-on: ubuntu-latest
    steps:
    - uses: actions/checkout@v2
    - name: Set up JDK
      uses: actions/setup-java@v2
      with:
        java-version: '11'
    - name: Build with Gradle
      run: ./gradlew build
```

## Resources

### Official Documentation
- [Android Developers](https://developer.android.com)
- [Material Design](https://material.io)
- [Gradle](https://gradle.org)

### Useful Libraries
- Retrofit - Network calls
- Room - Database
- Dagger/Hilt - Dependency injection
- Glide - Image loading

## Contributing

1. Fork the repository
2. Create feature branch
3. Make changes
4. Test thoroughly
5. Submit pull request

## Support

For development questions:
- Check existing documentation
- Review Android documentation
- Create GitHub issue

---

**Happy Coding!** 🚀
