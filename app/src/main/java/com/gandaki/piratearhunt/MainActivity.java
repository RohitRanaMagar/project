package com.gandaki.piratearhunt;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import com.gandaki.piratearhunt.managers.MultiplayerManager;

public class MainActivity extends AppCompatActivity {
    private static final int PERMISSION_REQUEST_CODE = 100;
    private EditText playerNameEdit;
    private Button startGameBtn, joinGameBtn, mapBtn, singlePlayerBtn;
    private MultiplayerManager multiplayerManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        
        // Check if tutorial should be shown
        if (shouldShowTutorial()) {
            showTutorial();
            return;
        }
        
        initViews();
        checkPermissions();
        setupClickListeners();
        
        multiplayerManager = new MultiplayerManager();
    }

    private boolean shouldShowTutorial() {
        return !getSharedPreferences("pirate_hunt_prefs", MODE_PRIVATE)
            .getBoolean("tutorial_completed", false);
    }

    private void showTutorial() {
        Intent intent = new Intent(this, TutorialActivity.class);
        startActivity(intent);
        finish();
    }

    private void initViews() {
        playerNameEdit = findViewById(R.id.playerNameEdit);
        startGameBtn = findViewById(R.id.startGameBtn);
        joinGameBtn = findViewById(R.id.joinGameBtn);
        mapBtn = findViewById(R.id.mapBtn);
        singlePlayerBtn = findViewById(R.id.singlePlayerBtn);
        Button tutorialBtn = findViewById(R.id.tutorialBtn);
        
        tutorialBtn.setOnClickListener(v -> openTutorial());
    }

    private void setupClickListeners() {
        singlePlayerBtn.setOnClickListener(v -> startSinglePlayer());
        startGameBtn.setOnClickListener(v -> startNewGame());
        joinGameBtn.setOnClickListener(v -> joinExistingGame());
        mapBtn.setOnClickListener(v -> openMap());
    }

    private void startNewGame() {
        String playerName = playerNameEdit.getText().toString().trim();
        if (playerName.isEmpty()) {
            Toast.makeText(this, "Enter your pirate name!", Toast.LENGTH_SHORT).show();
            return;
        }
        
        multiplayerManager.createGameSession(playerName, new MultiplayerManager.GameSessionCallback() {
            @Override
            public void onSuccess(String sessionId) {
                startARActivity(sessionId, playerName, true);
            }
            
            @Override
            public void onError(String error) {
                Toast.makeText(MainActivity.this, "Failed to create game: " + error, Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void joinExistingGame() {
        String playerName = playerNameEdit.getText().toString().trim();
        if (playerName.isEmpty()) {
            Toast.makeText(this, "Enter your pirate name!", Toast.LENGTH_SHORT).show();
            return;
        }
        
        multiplayerManager.joinGameSession(playerName, new MultiplayerManager.GameSessionCallback() {
            @Override
            public void onSuccess(String sessionId) {
                startARActivity(sessionId, playerName, false);
            }
            
            @Override
            public void onError(String error) {
                Toast.makeText(MainActivity.this, "No available games to join", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void startARActivity(String sessionId, String playerName, boolean isHost) {
        Intent intent = new Intent(this, ARActivity.class);
        intent.putExtra("sessionId", sessionId);
        intent.putExtra("playerName", playerName);
        intent.putExtra("isHost", isHost);
        startActivity(intent);
    }

    private void openMap() {
        startActivity(new Intent(this, GandakiMapActivity.class));
    }

    private void startSinglePlayer() {
        String playerName = playerNameEdit.getText().toString().trim();
        if (playerName.isEmpty()) {
            Toast.makeText(this, "Enter your pirate name!", Toast.LENGTH_SHORT).show();
            return;
        }
        
        // Save player name for single player mode
        getSharedPreferences("single_player_data", MODE_PRIVATE)
            .edit()
            .putString("player_name", playerName)
            .apply();
        
        Intent intent = new Intent(this, SinglePlayerActivity.class);
        startActivity(intent);
    }

    private void openTutorial() {
        startActivity(new Intent(this, TutorialActivity.class));
    }

    private void checkPermissions() {
        String[] permissions = {
            Manifest.permission.CAMERA,
            Manifest.permission.ACCESS_FINE_LOCATION,
            Manifest.permission.ACCESS_COARSE_LOCATION
        };
        
        boolean allGranted = true;
        for (String permission : permissions) {
            if (ContextCompat.checkSelfPermission(this, permission) != PackageManager.PERMISSION_GRANTED) {
                allGranted = false;
                break;
            }
        }
        
        if (!allGranted) {
            ActivityCompat.requestPermissions(this, permissions, PERMISSION_REQUEST_CODE);
        }
    }
}