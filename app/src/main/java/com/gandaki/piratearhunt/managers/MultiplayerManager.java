package com.gandaki.piratearhunt.managers;

import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class MultiplayerManager {
    private DatabaseReference database;
    private String currentSessionId;

    public interface GameSessionCallback {
        void onSuccess(String sessionId);
        void onError(String error);
    }

    public MultiplayerManager() {
        database = FirebaseDatabase.getInstance().getReference();
    }

    public void createGameSession(String playerName, GameSessionCallback callback) {
        String sessionId = UUID.randomUUID().toString().substring(0, 8);
        
        Map<String, Object> sessionData = new HashMap<>();
        sessionData.put("host", playerName);
        sessionData.put("status", "waiting");
        sessionData.put("created", System.currentTimeMillis());
        
        Map<String, Object> players = new HashMap<>();
        Map<String, Object> hostData = new HashMap<>();
        hostData.put("name", playerName);
        hostData.put("treasures", 0);
        hostData.put("lat", 0.0);
        hostData.put("lng", 0.0);
        players.put(playerName, hostData);
        sessionData.put("players", players);

        database.child("sessions").child(sessionId).setValue(sessionData)
            .addOnSuccessListener(aVoid -> {
                currentSessionId = sessionId;
                callback.onSuccess(sessionId);
            })
            .addOnFailureListener(e -> callback.onError(e.getMessage()));
    }

    public void joinGameSession(String playerName, GameSessionCallback callback) {
        database.child("sessions").orderByChild("status").equalTo("waiting")
            .limitToFirst(1)
            .addListenerForSingleValueEvent(new ValueEventListener() {
                @Override
                public void onDataChange(DataSnapshot dataSnapshot) {
                    if (dataSnapshot.exists()) {
                        for (DataSnapshot sessionSnapshot : dataSnapshot.getChildren()) {
                            String sessionId = sessionSnapshot.getKey();
                            
                            // Add player to session
                            Map<String, Object> playerData = new HashMap<>();
                            playerData.put("name", playerName);
                            playerData.put("treasures", 0);
                            playerData.put("lat", 0.0);
                            playerData.put("lng", 0.0);
                            
                            database.child("sessions").child(sessionId)
                                .child("players").child(playerName).setValue(playerData);
                            
                            // Update session status
                            database.child("sessions").child(sessionId)
                                .child("status").setValue("active");
                            
                            currentSessionId = sessionId;
                            callback.onSuccess(sessionId);
                            return;
                        }
                    }
                    callback.onError("No available sessions");
                }

                @Override
                public void onCancelled(DatabaseError databaseError) {
                    callback.onError(databaseError.getMessage());
                }
            });
    }

    public void joinSession(String sessionId, String playerName) {
        currentSessionId = sessionId;
        // Listen for session updates
        database.child("sessions").child(sessionId)
            .addValueEventListener(new ValueEventListener() {
                @Override
                public void onDataChange(DataSnapshot dataSnapshot) {
                    // Handle session updates (opponent moves, treasure collection, etc.)
                }

                @Override
                public void onCancelled(DatabaseError databaseError) {
                    // Handle error
                }
            });
    }

    public void updatePlayerLocation(String sessionId, String playerName, double lat, double lng) {
        Map<String, Object> locationData = new HashMap<>();
        locationData.put("lat", lat);
        locationData.put("lng", lng);
        locationData.put("timestamp", System.currentTimeMillis());
        
        database.child("sessions").child(sessionId)
            .child("players").child(playerName)
            .updateChildren(locationData);
    }

    public void updateTreasureCount(String sessionId, String playerName, int treasureCount) {
        database.child("sessions").child(sessionId)
            .child("players").child(playerName)
            .child("treasures").setValue(treasureCount);
    }

    public void sendChatMessage(String sessionId, String playerName, String message) {
        String messageId = database.child("sessions").child(sessionId)
            .child("chat").push().getKey();
        
        Map<String, Object> messageData = new HashMap<>();
        messageData.put("sender", playerName);
        messageData.put("message", message);
        messageData.put("timestamp", System.currentTimeMillis());
        
        database.child("sessions").child(sessionId)
            .child("chat").child(messageId).setValue(messageData);
    }

    public void syncTreasureCollection(String sessionId, String treasureId, String playerName) {
        Map<String, Object> treasureData = new HashMap<>();
        treasureData.put("collectedBy", playerName);
        treasureData.put("timestamp", System.currentTimeMillis());
        
        database.child("sessions").child(sessionId)
            .child("collectedTreasures").child(treasureId)
            .setValue(treasureData);
    }

    public void listenForTreasureUpdates(String sessionId, TreasureUpdateCallback callback) {
        database.child("sessions").child(sessionId)
            .child("collectedTreasures")
            .addValueEventListener(new ValueEventListener() {
                @Override
                public void onDataChange(DataSnapshot dataSnapshot) {
                    for (DataSnapshot treasureSnapshot : dataSnapshot.getChildren()) {
                        String treasureId = treasureSnapshot.getKey();
                        String collectedBy = treasureSnapshot.child("collectedBy").getValue(String.class);
                        
                        if (treasureId != null && collectedBy != null) {
                            callback.onTreasureCollected(treasureId, collectedBy);
                        }
                    }
                }

                @Override
                public void onCancelled(DatabaseError databaseError) {
                    // Handle error
                }
            });
    }

    public interface TreasureUpdateCallback {
        void onTreasureCollected(String treasureId, String collectedBy);
    }
}