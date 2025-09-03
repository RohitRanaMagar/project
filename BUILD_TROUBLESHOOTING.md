# Build Troubleshooting Guide

## Fixed: Android SDK API Level Issue ✅

**Problem:** `Could not find compile target android-34`

**Solution Applied:**
- Updated `compileSdk` from 34 to 33
- Updated `targetSdk` from 34 to 33
- Downgraded Android Gradle Plugin from 8.0.0-beta05 to 7.4.2
- Updated Gradle wrapper from 8.0 to 7.5
- Adjusted dependency versions for compatibility

## Updated Build Configuration

### app/build.gradle
```gradle
android {
    compileSdk 33
    targetSdk 33
    minSdk 24
}
```

### build.gradle (Project level)
```gradle
plugins {
    id 'com.android.application' version '7.4.2' apply false
    id 'com.google.gms.google-services' version '4.3.15' apply false
}
```

### gradle-wrapper.properties
```properties
distributionUrl=https\://services.gradle.org/distributions/gradle-7.5-bin.zip
```

## Common Build Issues and Solutions

### 1. Missing Android SDK
**Error:** `ANDROID_HOME not set`
**Solution:**
```bash
# Set environment variable
export ANDROID_HOME=/path/to/android/sdk
# Or on Windows
set ANDROID_HOME=C:\Users\YourName\AppData\Local\Android\Sdk
```

### 2. Missing Java/JDK
**Error:** `JAVA_HOME is not set`
**Solution:**
```bash
# Install JDK 8 or 11
# Set environment variable
export JAVA_HOME=/path/to/jdk
# Or on Windows
set JAVA_HOME=C:\Program Files\Java\jdk-11.0.x
```

### 3. Missing Android SDK Components
**Error:** `Failed to find target with hash string 'android-33'`
**Solution:**
```bash
# Using Android Studio SDK Manager, install:
# - Android SDK Platform 33
# - Android SDK Build-Tools 33.0.0+
# - Android SDK Platform-Tools
```

### 4. Firebase Configuration
**Error:** `google-services.json not found`
**Solution:**
- Download `google-services.json` from Firebase Console
- Place it in `app/` directory
- Ensure package name matches your Firebase project

### 5. Gradle Sync Issues
**Error:** Various Gradle sync failures
**Solution:**
```bash
# Clean and rebuild
./gradlew clean
./gradlew build

# Or force refresh dependencies
./gradlew build --refresh-dependencies
```

## Build Commands

### For Development
```bash
# Clean build
./gradlew clean

# Debug build
./gradlew assembleDebug

# Install on connected device
./gradlew installDebug
```

### For Release
```bash
# Release build (requires signing)
./gradlew assembleRelease

# Bundle for Play Store
./gradlew bundleRelease
```

## Minimum Requirements

### Development Environment
- **JDK:** 8 or 11 (recommended)
- **Android Studio:** 2022.1.1 or newer
- **Android SDK:** API level 33
- **Gradle:** 7.5+
- **Android Gradle Plugin:** 7.4.2

### Device Requirements
- **Minimum SDK:** API 24 (Android 7.0)
- **Target SDK:** API 33 (Android 13)
- **ARCore Support:** Required for AR features
- **Camera Permission:** Required
- **Location Permission:** Required

## Dependency Compatibility

All dependencies have been updated to stable versions compatible with:
- compileSdk 33
- Android Gradle Plugin 7.4.2
- Gradle 7.5

### Key Dependencies
- **AndroidX AppCompat:** 1.6.1
- **Material Design:** 1.9.0
- **Firebase:** 20.x.x series
- **ARCore:** 1.38.0
- **ViewPager2:** 1.0.0
- **RecyclerView:** 1.3.1

## Testing the Build

Once environment is set up:

1. **Sync Project**
   ```bash
   ./gradlew sync
   ```

2. **Build Debug APK**
   ```bash
   ./gradlew assembleDebug
   ```

3. **Run Tests**
   ```bash
   ./gradlew test
   ```

4. **Install on Device**
   ```bash
   ./gradlew installDebug
   ```

## Expected Build Output

Successful build should produce:
- `app/build/outputs/apk/debug/app-debug.apk`
- No compilation errors
- All resources properly packaged
- Firebase services configured
- AR dependencies resolved

The build configuration is now more stable and should work with commonly available Android SDK installations.