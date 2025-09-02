# 🔐 SHA-1 Certificate Setup for Pirate AR Hunt

## Quick Setup Options

### Option 1: Android Studio Method (Easiest)

1. **Install Android Studio** if not already installed
2. **Open your project** in Android Studio
3. **Open Gradle panel** (View → Tool Windows → Gradle)
4. Navigate to: `app → Tasks → android → signingReport`
5. **Double-click signingReport**
6. **Check Run tab** at bottom for output
7. **Copy SHA1** fingerprint from debug section

### Option 2: Install Java JDK First

Since Java is not detected on your system:

1. **Download JDK**: https://www.oracle.com/java/technologies/downloads/
2. **Install JDK** (choose latest LTS version)
3. **Add to PATH**:
   - Windows: Add `C:\Program Files\Java\jdk-XX\bin` to system PATH
   - Restart command prompt
4. **Run keytool command**:
```bash
keytool -list -v -keystore %USERPROFILE%\.android\debug.keystore -alias androiddebugkey -storepass android -keypass android
```

### Option 3: Use Online SHA-1 Generator

If you have an existing APK file:
1. Build your app: `gradlew assembleDebug`
2. Use online APK analyzer tools
3. Extract SHA-1 from certificate info

## Expected SHA-1 Format

Your SHA-1 will look like this:
```
SHA1: A1:B2:C3:D4:E5:F6:G7:H8:I9:J0:K1:L2:M3:N4:O5:P6:Q7:R8:S9:T0
```

## Firebase Configuration Steps

Once you have your SHA-1:

### 1. Firebase Console Setup
```
1. Go to: https://console.firebase.google.com
2. Create new project: "pirate-ar-hunt"
3. Add Android app:
   - Package name: com.gandaki.piratearhunt
   - App nickname: Pirate AR Hunt
   - SHA-1: [paste your SHA-1 here]
4. Download google-services.json
5. Replace in your app/ folder
```

### 2. Enable Required Services
```
- Authentication → Sign-in method → Anonymous (enable)
- Realtime Database → Create database → Test mode
- Storage → Get started → Test mode
```

### 3. Database Rules (Security)
```json
{
  "rules": {
    "sessions": {
      ".read": true,
      ".write": true
    }
  }
}
```

## Alternative: Use Placeholder for Testing

For immediate testing, you can use a placeholder SHA-1:
```
A1:B2:C3:D4:E5:F6:07:08:09:10:11:12:13:14:15:16:17:18:19:20
```

**Note**: Replace with real SHA-1 before production deployment.

## Verification Steps

After setup:
1. **Build project**: `gradlew build`
2. **Check Firebase connection**: Look for "Firebase connected" in logs
3. **Test multiplayer**: Create/join game sessions
4. **Test weather API**: Check treasure bonuses

## Troubleshooting

### Common Issues:
- **"Default FirebaseApp is not initialized"**: Check google-services.json placement
- **"API key not valid"**: Verify SHA-1 matches in Firebase console
- **"Permission denied"**: Update Firebase database rules

### Debug Commands:
```bash
# Check if keystore exists
dir %USERPROFILE%\.android\debug.keystore

# Verify Java installation
java -version

# Check Gradle wrapper
gradlew --version
```

## Security Best Practices

### Development:
- ✅ Use debug keystore SHA-1 for testing
- ✅ Enable Firebase test mode rules
- ✅ Keep API keys in environment variables

### Production:
- 🔒 Generate release keystore
- 🔒 Use production Firebase rules
- 🔒 Enable Firebase security rules
- 🔒 Never commit keystores to git

## Ready to Deploy! 🚀

Once SHA-1 is configured:
1. **Test on device** with ARCore support
2. **Verify GPS accuracy** on Gandaki University campus
3. **Test multiplayer** with two devices
4. **Check weather bonuses** in different conditions

Your pirate treasure hunt is ready to sail! ⚓🏴‍☠️