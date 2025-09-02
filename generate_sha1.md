# SHA-1 Certificate Generation Guide

## For Firebase Configuration

You need the SHA-1 fingerprint to configure Firebase authentication and Google services for your Pirate AR Hunt app.

## Method 1: Using Android Studio (Recommended)

1. Open Android Studio
2. Open your project
3. Click on **Gradle** tab (usually on the right side)
4. Navigate to: `app > Tasks > android > signingReport`
5. Double-click `signingReport`
6. Check the **Run** tab at the bottom
7. Look for SHA1 fingerprint under "debug" variant

## Method 2: Using Command Line

### For Debug Certificate (Development):
```bash
# Windows
keytool -list -v -keystore %USERPROFILE%\.android\debug.keystore -alias androiddebugkey -storepass android -keypass android

# Mac/Linux  
keytool -list -v -keystore ~/.android/debug.keystore -alias androiddebugkey -storepass android -keypass android
```

### For Release Certificate (Production):
```bash
keytool -list -v -keystore your-release-key.keystore -alias your-key-alias
```

## Method 3: Using Gradle Command

Run this in your project root:
```bash
# Windows
gradlew signingReport

# Mac/Linux
./gradlew signingReport
```

## What You'll See:

```
Variant: debug
Config: debug
Store: C:\Users\YourName\.android\debug.keystore
Alias: androiddebugkey
MD5: XX:XX:XX:XX:XX:XX:XX:XX:XX:XX:XX:XX:XX:XX:XX:XX
SHA1: XX:XX:XX:XX:XX:XX:XX:XX:XX:XX:XX:XX:XX:XX:XX:XX:XX:XX:XX:XX
SHA-256: XX:XX:XX:XX:XX:XX:XX:XX:XX:XX:XX:XX:XX:XX:XX:XX:XX:XX:XX:XX:XX:XX:XX:XX:XX:XX:XX:XX:XX:XX:XX:XX
Valid until: Date
```

## Copy the SHA1 Value

Copy the SHA1 fingerprint (format: XX:XX:XX:XX:XX:XX:XX:XX:XX:XX:XX:XX:XX:XX:XX:XX:XX:XX:XX:XX)

## Add to Firebase:

1. Go to [Firebase Console](https://console.firebase.google.com)
2. Select your project
3. Go to **Project Settings** (gear icon)
4. Select **Your apps** tab
5. Click on your Android app
6. Scroll down to **SHA certificate fingerprints**
7. Click **Add fingerprint**
8. Paste your SHA1 fingerprint
9. Click **Save**
10. Download the updated `google-services.json`
11. Replace the file in your `app/` directory

## For Google Maps API (if needed):

1. Go to [Google Cloud Console](https://console.cloud.google.com)
2. Select your project
3. Go to **APIs & Services > Credentials**
4. Click **Create Credentials > API Key**
5. Restrict the API key to Android apps
6. Add your package name: `com.gandaki.piratearhunt`
7. Add your SHA1 fingerprint

## Troubleshooting:

- **keytool not found**: Add Java/JDK bin directory to your PATH
- **Debug keystore not found**: Run the app once in Android Studio to generate it
- **Permission denied**: Run command prompt as administrator (Windows)

## Security Note:

- **Debug SHA1**: Safe to share, used for development only
- **Release SHA1**: Keep private, used for production apps
- Never commit release keystores to version control