# Pirate AR Treasure Hunt - Gandaki University Edition

A One Piece themed AR treasure hunting game built with Java Android, ARCore, and Firebase.

## Features

- **Automatic AR Treasure Generation**: Treasure chests spawn automatically at predefined campus locations
- **Real-Time Multiplayer**: Two-player sessions with Firebase sync
- **Team Chat System**: In-game messaging with pirate themes
- **Dynamic Missions**: GPS and weather-based treasure hunts
- **Campus Map Integration**: Offline map with MalMul POI at Gandaki University
- **Database Handling**: Firebase Realtime Database with local caching

## Technical Stack

- **Language**: Java
- **AR Framework**: ARCore + Sceneform
- **Backend**: Firebase Realtime Database
- **Maps**: OSMDroid for offline campus maps
- **Location**: Google Play Services Location API
- **Weather**: OpenWeatherMap API

## Setup Instructions

### 1. Prerequisites
- Android Studio Arctic Fox or later
- Android device with ARCore support
- Firebase project setup
- OpenWeatherMap API key (optional)

### 2. Firebase Configuration
1. Create a new Firebase project
2. Add Android app with package name `com.gandaki.piratearhunt`
3. Download `google-services.json` and place in `app/` directory
4. Enable Realtime Database in Firebase Console

### 3. API Keys
Replace the placeholder in `WeatherAPI.java`:
```java
private static final String API_KEY = "your_openweather_api_key";
```

### 4. AR Models
Place your 3D treasure chest model (`treasure_chest.glb`) in `app/src/main/assets/`

## Game Mechanics

### Multiplayer Flow
1. Player 1 creates a new game session
2. Player 2 joins the available session
3. Treasures automatically spawn when players approach predefined locations
4. Both players see synchronized treasure collection and locations
5. Real-time chat and location sharing

### Mission System
- **GPS-based**: Missions activate when players reach specific campus locations
- **Weather-enhanced**: Bonus multipliers based on current weather conditions
- **Dynamic generation**: New missions appear as old ones are completed

### Campus Locations
- **MalMul POI**: Special location at coordinates (28.1168, 84.1018)
- **Treasure spots**: Library, Main Building, Sports Ground, Cafeteria, Garden

## Architecture

```
├── managers/
│   ├── MultiplayerManager.java    # Firebase sync & sessions
│   ├── LocationManager.java       # GPS handling & accuracy
│   └── MissionManager.java        # Dynamic mission logic
├── models/
│   ├── Mission.java              # Mission data structure
│   ├── TreasureChest.java        # AR object model
│   └── ChatMessage.java          # Chat message model
├── activities/
│   ├── MainActivity.java         # Entry point & player setup
│   ├── ARActivity.java           # Main AR experience
│   ├── MapActivity.java          # Campus map view
│   └── ChatActivity.java         # Team communication
└── utils/
    └── WeatherAPI.java           # Weather integration
```

## Performance Optimizations

- **GPS Smoothing**: Accuracy filtering to reduce location drift
- **AR Lifecycle**: Proper session management to prevent crashes
- **Model Preloading**: 3D assets loaded asynchronously
- **Network Retry**: Robust error handling for Firebase operations

## Pirate Theme Elements

- **UI Design**: Parchment backgrounds, gold accents, pirate fonts
- **Sound Effects**: Treasure collection sounds (add your own)
- **Animations**: Chest opening effects, coin collection
- **Language**: Pirate-themed messages and notifications

## Testing

1. **AR Testing**: Ensure device has ARCore support
2. **Multiplayer**: Test with two devices on same network
3. **GPS**: Test on Gandaki University campus for accurate locations
4. **Permissions**: Camera, Location, and Network access required

## Deployment

1. Build signed APK in Android Studio
2. Test on ARCore-compatible devices
3. Ensure Firebase rules allow read/write access
4. Deploy to Google Play Store or distribute directly

## Future Enhancements

- **Leaderboard**: Global treasure collection rankings
- **Push Notifications**: Mission updates and challenges
- **AR Animations**: Enhanced treasure collection effects
- **Voice Chat**: Real-time voice communication
- **Expanded Campus**: More treasure locations and missions

## Troubleshooting

**ARCore Issues**: Ensure device supports ARCore and has good lighting
**GPS Drift**: Use indoor testing mode or GPS spoofing for development
**Firebase Sync**: Check network connectivity and Firebase rules
**Model Loading**: Verify 3D model format and file paths

## License

This project is for educational purposes. One Piece theme elements are used under fair use for non-commercial educational projects.