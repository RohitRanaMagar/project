package com.gandaki.piratearhunt;

import android.location.Location;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.ar.core.Anchor;
import com.google.ar.core.Pose;
import com.google.ar.sceneform.AnchorNode;
import com.google.ar.sceneform.rendering.ModelRenderable;
import com.google.ar.sceneform.ux.ArFragment;
import com.gandaki.piratearhunt.managers.LocationManager;
import com.gandaki.piratearhunt.managers.MissionManager;
import com.gandaki.piratearhunt.managers.MultiplayerManager;
import com.gandaki.piratearhunt.models.TreasureChest;

import java.util.List;

public class ARActivity extends AppCompatActivity implements LocationManager.LocationCallback {
    private ArFragment arFragment;
    private TextView treasureCountText, missionText;
    private Button chatBtn, mapBtn;
    
    private String sessionId, playerName;
    private boolean isHost;
    
    private LocationManager locationManager;
    private MissionManager missionManager;
    private MultiplayerManager multiplayerManager;
    
    private int treasuresCollected = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ar);
        
        getIntentData();
        initViews();
        setupManagers();
        setupClickListeners();
    }

    private void getIntentData() {
        sessionId = getIntent().getStringExtra("sessionId");
        playerName = getIntent().getStringExtra("playerName");
        isHost = getIntent().getBooleanExtra("isHost", false);
    }

    private void initViews() {
        arFragment = (ArFragment) getSupportFragmentManager().findFragmentById(R.id.arFragment);
        treasureCountText = findViewById(R.id.treasureCountText);
        missionText = findViewById(R.id.missionText);
        chatBtn = findViewById(R.id.chatBtn);
        mapBtn = findViewById(R.id.mapBtn);
        
        updateTreasureCount();
    }

    private void setupManagers() {
        locationManager = new LocationManager(this, this);
        missionManager = new MissionManager(this);
        multiplayerManager = new MultiplayerManager();
        
        // Join multiplayer session
        multiplayerManager.joinSession(sessionId, playerName);
        
        // Generate initial treasures at predefined locations
        generateTreasuresAtLocations();
    }

    private void setupClickListeners() {
        chatBtn.setOnClickListener(v -> openChat());
        mapBtn.setOnClickListener(v -> openMap());
    }

    private void generateTreasuresAtLocations() {
        // Get treasure locations from mission manager
        double[][] treasureLocations = {
            {28.1170, 84.1020}, // Near library
            {28.1165, 84.1015}, // Main building
            {28.1172, 84.1022}, // Sports ground
            {28.1160, 84.1010}, // Cafeteria area
            {28.1175, 84.1025}  // Garden area
        };
        
        // Generate treasures at each location when player gets close
        for (int i = 0; i < treasureLocations.length; i++) {
            // Store treasure data for proximity checking
            TreasureChest treasure = new TreasureChest(
                "treasure_" + i,
                treasureLocations[i][0],
                treasureLocations[i][1],
                100, // treasure value
                "gold_chest"
            );
            
            // Add to mission manager's treasure list
            missionManager.addTreasureLocation(treasure);
        }
    }

    private void placeTreasureChestAtLocation(double lat, double lng, String treasureId) {
        // Create anchor at relative position (simplified for demo)
        // In real implementation, you'd convert GPS to AR world coordinates
        float[] position = convertGPSToARPosition(lat, lng);
        
        Pose pose = new Pose(position, new float[]{0, 0, 0, 1});
        Anchor anchor = arFragment.getArSceneView().getSession().createAnchor(pose);
        
        ModelRenderable.builder()
            .setSource(this, Uri.parse("treasure_chest.glb"))
            .build()
            .thenAccept(model -> {
                AnchorNode anchorNode = new AnchorNode(anchor);
                anchorNode.setRenderable(model);
                anchorNode.setName(treasureId); // Store treasure ID
                arFragment.getArSceneView().getScene().addChild(anchorNode);
                
                // Make it interactive
                anchorNode.setOnTapListener((hitTestResult, motionEvent) -> {
                    collectTreasure(anchorNode, treasureId);
                });
                
                // Add floating animation
                addTreasureAnimation(anchorNode);
            })
            .exceptionally(throwable -> {
                Toast.makeText(this, "Failed to load treasure model", Toast.LENGTH_SHORT).show();
                return null;
            });
    }

    private float[] convertGPSToARPosition(double lat, double lng) {
        // Simplified GPS to AR coordinate conversion
        // In production, use proper AR coordinate system conversion
        return new float[]{(float)(lng - 84.1018) * 1000, 0, (float)(lat - 28.1168) * 1000};
    }

    private void addTreasureAnimation(AnchorNode treasureNode) {
        // Add subtle floating animation to make treasure more visible
        // This would require additional animation code
    }

    private void collectTreasure(AnchorNode treasureNode, String treasureId) {
        // Remove from scene
        arFragment.getArSceneView().getScene().removeChild(treasureNode);
        
        // Update count
        treasuresCollected++;
        updateTreasureCount();
        
        // Mark treasure as collected in mission manager
        missionManager.markTreasureCollected(treasureId);
        
        // Sync with multiplayer
        multiplayerManager.updateTreasureCount(sessionId, playerName, treasuresCollected);
        multiplayerManager.syncTreasureCollection(sessionId, treasureId, playerName);
        
        // Check mission progress
        missionManager.checkMissionProgress(treasuresCollected);
        
        Toast.makeText(this, "Treasure collected! Arrr! +" + 100 + " gold!", Toast.LENGTH_SHORT).show();
    }

    private void updateTreasureCount() {
        treasureCountText.setText("Treasures: " + treasuresCollected);
    }

    @Override
    public void onLocationChanged(Location location) {
        // Update player location in multiplayer session
        multiplayerManager.updatePlayerLocation(sessionId, playerName, 
            location.getLatitude(), location.getLongitude());
        
        // Check for nearby missions
        missionManager.checkNearbyMissions(location);
        
        // Check for nearby treasures and spawn them in AR
        checkAndSpawnNearbyTreasures(location);
    }

    private void checkAndSpawnNearbyTreasures(Location playerLocation) {
        List<TreasureChest> nearbyTreasures = missionManager.getNearbyTreasures(
            playerLocation.getLatitude(), 
            playerLocation.getLongitude(), 
            10 // 10 meter radius for precise treasure hunting
        );
        
        for (TreasureChest treasure : nearbyTreasures) {
            if (!treasure.isCollected() && !isAlreadySpawned(treasure.getId())) {
                placeTreasureChestAtLocation(
                    treasure.getLatitude(), 
                    treasure.getLongitude(), 
                    treasure.getId()
                );
                
                Toast.makeText(this, "Treasure chest spotted nearby! Look around!", 
                    Toast.LENGTH_LONG).show();
            }
        }
    }

    private boolean isAlreadySpawned(String treasureId) {
        // Check if treasure is already spawned in AR scene
        for (int i = 0; i < arFragment.getArSceneView().getScene().getChildren().size(); i++) {
            if (arFragment.getArSceneView().getScene().getChildren().get(i).getName() != null &&
                arFragment.getArSceneView().getScene().getChildren().get(i).getName().equals(treasureId)) {
                return true;
            }
        }
        return false;
    }

    private void openChat() {
        // Open chat activity with session ID
        android.content.Intent intent = new android.content.Intent(this, ChatActivity.class);
        intent.putExtra("sessionId", sessionId);
        intent.putExtra("playerName", playerName);
        startActivity(intent);
    }

    private void openMap() {
        android.content.Intent intent = new android.content.Intent(this, MapActivity.class);
        intent.putExtra("sessionId", sessionId);
        startActivity(intent);
    }

    @Override
    protected void onResume() {
        super.onResume();
        locationManager.startLocationUpdates();
    }

    @Override
    protected void onPause() {
        super.onPause();
        locationManager.stopLocationUpdates();
    }
}