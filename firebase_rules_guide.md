# 🔥 Firebase Realtime Database Rules for Pirate AR Hunt

## Quick Setup (Development Mode)

For **immediate testing**, use these simple rules:

```json
{
  "rules": {
    ".read": true,
    ".write": true
  }
}
```

⚠️ **Warning**: Only use this for development! Not secure for production.

## Production Rules (Recommended)

Use the rules from `firebase_database_rules.json` for production deployment.

### Key Security Features:

1. **Session Validation**
   - Sessions must have required fields: host, status, created, players
   - Status limited to: 'waiting', 'active', 'completed'

2. **Player Data Protection**
   - Player names: 1-20 characters
   - Treasure count: non-negative numbers
   - GPS coordinates: valid lat/lng ranges
   - Timestamp validation

3. **Chat Message Limits**
   - Messages: max 500 characters
   - Required sender and timestamp
   - Prevents spam and abuse

4. **Treasure Collection Security**
   - Validates collector identity
   - Timestamp required for sync
   - Prevents duplicate collections

## How to Apply Rules

### Method 1: Firebase Console
1. Go to [Firebase Console](https://console.firebase.google.com)
2. Select your project
3. Navigate to **Realtime Database**
4. Click **Rules** tab
5. Copy and paste the rules
6. Click **Publish**

### Method 2: Firebase CLI
```bash
# Install Firebase CLI
npm install -g firebase-tools

# Login to Firebase
firebase login

# Initialize project
firebase init database

# Deploy rules
firebase deploy --only database
```

## Rule Structure Explanation

```json
{
  "rules": {
    "sessions": {                    // Game sessions container
      "$sessionId": {                // Dynamic session ID
        ".read": true,               // Anyone can read session data
        ".write": true,              // Anyone can write (for multiplayer)
        "players": {                 // Player data container
          "$playerId": {             // Dynamic player ID
            "name": { ... },         // Player name validation
            "treasures": { ... },    // Treasure count validation
            "lat": { ... },          // Latitude validation (-90 to 90)
            "lng": { ... }           // Longitude validation (-180 to 180)
          }
        },
        "chat": {                    // Chat messages container
          "$messageId": {            // Dynamic message ID
            "sender": { ... },       // Message sender validation
            "message": { ... },      // Message content (max 500 chars)
            "timestamp": { ... }     // Message timestamp
          }
        },
        "collectedTreasures": {      // Treasure collection tracking
          "$treasureId": {           // Dynamic treasure ID
            "collectedBy": { ... },  // Who collected it
            "timestamp": { ... }     // When it was collected
          }
        }
      }
    }
  }
}
```

## Testing Rules

### Valid Data Examples:

**Session Creation:**
```json
{
  "host": "CaptainJack",
  "status": "waiting",
  "created": 1693574400000,
  "players": {
    "CaptainJack": {
      "name": "CaptainJack",
      "treasures": 0,
      "lat": 28.1168,
      "lng": 84.1018
    }
  }
}
```

**Chat Message:**
```json
{
  "sender": "CaptainJack",
  "message": "Ahoy matey! Found treasure near the library!",
  "timestamp": 1693574400000
}
```

**Treasure Collection:**
```json
{
  "collectedBy": "CaptainJack",
  "timestamp": 1693574400000
}
```

### Invalid Data (Will be Rejected):

- Empty player names
- Negative treasure counts
- Invalid GPS coordinates (lat > 90, lng > 180)
- Messages longer than 500 characters
- Missing required fields

## Security Levels

### 🟢 Development (Open Access)
```json
{
  "rules": {
    ".read": true,
    ".write": true
  }
}
```

### 🟡 Testing (Basic Validation)
```json
{
  "rules": {
    "sessions": {
      ".read": true,
      ".write": true,
      ".validate": "newData.hasChildren(['host', 'players'])"
    }
  }
}
```

### 🔴 Production (Full Security)
Use the complete rules from `firebase_database_rules.json`

## Monitoring and Analytics

### Enable in Firebase Console:
1. **Database Usage** - Monitor read/write operations
2. **Security Rules** - Track rule violations
3. **Performance** - Check response times
4. **Alerts** - Set up notifications for unusual activity

## Troubleshooting

### Common Issues:

**"Permission denied"**
- Check if rules allow read/write for your data structure
- Verify data format matches validation rules

**"Validation failed"**
- Ensure all required fields are present
- Check data types (string, number, boolean)
- Verify value ranges (coordinates, text length)

**"Too many requests"**
- Implement client-side caching
- Use Firebase offline persistence
- Optimize data structure to reduce reads

### Debug Commands:
```javascript
// Test rules in Firebase Console simulator
// Path: /sessions/test123
// Data: {"host": "TestPlayer", "status": "waiting", ...}
```

## Best Practices

1. **Start Simple**: Use open rules for development
2. **Add Validation**: Implement field validation gradually  
3. **Test Thoroughly**: Use Firebase simulator before deployment
4. **Monitor Usage**: Watch for unusual patterns
5. **Update Regularly**: Refine rules based on usage patterns

Your pirate treasure hunt is now secure and ready to sail! ⚓🏴‍☠️