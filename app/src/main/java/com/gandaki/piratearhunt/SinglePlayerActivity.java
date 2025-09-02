package com.gandaki.piratearhunt;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.gandaki.piratearhunt.adapters.ChapterAdapter;
import com.gandaki.piratearhunt.managers.SinglePlayerManager;
import com.gandaki.piratearhunt.models.Chapter;
import java.util.List;

public class SinglePlayerActivity extends AppCompatActivity {
    private TextView playerNameText, playerLevelText, experienceText, goldText;
    private ProgressBar experienceBar;
    private ImageView playerAvatarImage;
    private RecyclerView chaptersRecyclerView;
    private Button continueAdventureButton, shopButton, inventoryButton;
    
    private SinglePlayerManager gameManager;
    private ChapterAdapter chapterAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_single_player);
        
        initializeViews();
        setupGameManager();
        setupRecyclerView();
        loadPlayerData();
        setupClickListeners();
    }

    private void initializeViews() {
        playerNameText = findViewById(R.id.playerNameText);
        playerLevelText = findViewById(R.id.playerLevelText);
        experienceText = findViewById(R.id.experienceText);
        goldText = findViewById(R.id.goldText);
        experienceBar = findViewById(R.id.experienceBar);
        playerAvatarImage = findViewById(R.id.playerAvatarImage);
        chaptersRecyclerView = findViewById(R.id.chaptersRecyclerView);
        continueAdventureButton = findViewById(R.id.continueAdventureButton);
        shopButton = findViewById(R.id.shopButton);
        inventoryButton = findViewById(R.id.inventoryButton);
    }

    private void setupGameManager() {
        gameManager = SinglePlayerManager.getInstance(this);
    }

    private void setupRecyclerView() {
        List<Chapter> chapters = gameManager.getAllChapters();
        chapterAdapter = new ChapterAdapter(chapters, this::onChapterSelected);
        chaptersRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        chaptersRecyclerView.setAdapter(chapterAdapter);
    }

    private void loadPlayerData() {
        playerNameText.setText(gameManager.getPlayerName());
        playerLevelText.setText("Level " + gameManager.getPlayerLevel());
        experienceText.setText(gameManager.getCurrentExp() + "/" + gameManager.getExpToNextLevel());
        goldText.setText(String.valueOf(gameManager.getPlayerGold()));
        
        int expProgress = (int) ((gameManager.getCurrentExp() / (float) gameManager.getExpToNextLevel()) * 100);
        experienceBar.setProgress(expProgress);
        
        updateContinueButton();
    }

    private void updateContinueButton() {
        Chapter currentChapter = gameManager.getCurrentChapter();
        if (currentChapter != null) {
            continueAdventureButton.setText("Continue: " + currentChapter.getTitle());
            continueAdventureButton.setVisibility(View.VISIBLE);
        } else {
            continueAdventureButton.setVisibility(View.GONE);
        }
    }

    private void setupClickListeners() {
        continueAdventureButton.setOnClickListener(v -> {
            Chapter currentChapter = gameManager.getCurrentChapter();
            if (currentChapter != null) {
                startChapter(currentChapter);
            }
        });

        shopButton.setOnClickListener(v -> {
            Intent intent = new Intent(this, PirateShopActivity.class);
            startActivity(intent);
        });

        inventoryButton.setOnClickListener(v -> {
            Intent intent = new Intent(this, InventoryActivity.class);
            startActivity(intent);
        });
    }

    private void onChapterSelected(Chapter chapter) {
        if (chapter.isUnlocked()) {
            startChapter(chapter);
        } else {
            // Show unlock requirements
            gameManager.showChapterRequirements(this, chapter);
        }
    }

    private void startChapter(Chapter chapter) {
        Intent intent = new Intent(this, StoryModeActivity.class);
        intent.putExtra("chapter_id", chapter.getId());
        startActivity(intent);
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadPlayerData();
        chapterAdapter.notifyDataSetChanged();
    }
}