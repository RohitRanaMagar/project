package com.gandaki.piratearhunt;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.gandaki.piratearhunt.managers.SinglePlayerManager;
import com.gandaki.piratearhunt.models.Chapter;
import com.gandaki.piratearhunt.models.StoryEvent;
import com.gandaki.piratearhunt.utils.TypewriterEffect;

public class StoryModeActivity extends AppCompatActivity {
    private TextView storyText, chapterTitleText, objectiveText;
    private ImageView storyImage, characterImage;
    private Button choice1Button, choice2Button, choice3Button, continueButton;
    private ProgressBar chapterProgressBar;
    
    private SinglePlayerManager gameManager;
    private Chapter currentChapter;
    private StoryEvent currentEvent;
    private int eventIndex = 0;
    private TypewriterEffect typewriterEffect;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_story_mode);
        
        initializeViews();
        setupGameManager();
        loadChapter();
        startStorySequence();
    }

    private void initializeViews() {
        storyText = findViewById(R.id.storyText);
        chapterTitleText = findViewById(R.id.chapterTitleText);
        objectiveText = findViewById(R.id.objectiveText);
        storyImage = findViewById(R.id.storyImage);
        characterImage = findViewById(R.id.characterImage);
        choice1Button = findViewById(R.id.choice1Button);
        choice2Button = findViewById(R.id.choice2Button);
        choice3Button = findViewById(R.id.choice3Button);
        continueButton = findViewById(R.id.continueButton);
        chapterProgressBar = findViewById(R.id.chapterProgressBar);
        
        typewriterEffect = new TypewriterEffect();
    }

    private void setupGameManager() {
        gameManager = SinglePlayerManager.getInstance(this);
    }

    private void loadChapter() {
        String chapterId = getIntent().getStringExtra("chapter_id");
        currentChapter = gameManager.getChapterById(chapterId);
        
        if (currentChapter != null) {
            chapterTitleText.setText(currentChapter.getTitle());
            objectiveText.setText(currentChapter.getObjective());
            updateProgressBar();
        }
    }

    private void startStorySequence() {
        if (currentChapter != null && eventIndex < currentChapter.getStoryEvents().size()) {
            currentEvent = currentChapter.getStoryEvents().get(eventIndex);
            displayStoryEvent();
        } else {
            completeChapter();
        }
    }

    private void displayStoryEvent() {
        // Update story image
        if (currentEvent.getImageResource() != 0) {
            storyImage.setImageResource(currentEvent.getImageResource());
            storyImage.setVisibility(View.VISIBLE);
        } else {
            storyImage.setVisibility(View.GONE);
        }

        // Update character image
        if (currentEvent.getCharacterImage() != 0) {
            characterImage.setImageResource(currentEvent.getCharacterImage());
            characterImage.setVisibility(View.VISIBLE);
        } else {
            characterImage.setVisibility(View.GONE);
        }

        // Display story text with typewriter effect
        typewriterEffect.animateText(storyText, currentEvent.getStoryText(), 50, () -> {
            showChoicesOrContinue();
        });
    }

    private void showChoicesOrContinue() {
        if (currentEvent.hasChoices()) {
            showChoices();
        } else {
            showContinueButton();
        }
    }

    private void showChoices() {
        hideAllButtons();
        
        String[] choices = currentEvent.getChoices();
        if (choices.length > 0) {
            choice1Button.setText(choices[0]);
            choice1Button.setVisibility(View.VISIBLE);
            choice1Button.setOnClickListener(v -> handleChoice(0));
        }
        
        if (choices.length > 1) {
            choice2Button.setText(choices[1]);
            choice2Button.setVisibility(View.VISIBLE);
            choice2Button.setOnClickListener(v -> handleChoice(1));
        }
        
        if (choices.length > 2) {
            choice3Button.setText(choices[2]);
            choice3Button.setVisibility(View.VISIBLE);
            choice3Button.setOnClickListener(v -> handleChoice(2));
        }
    }

    private void showContinueButton() {
        hideAllButtons();
        continueButton.setVisibility(View.VISIBLE);
        continueButton.setOnClickListener(v -> {
            eventIndex++;
            updateProgressBar();
            
            // Add small delay for better pacing
            new Handler().postDelayed(() -> {
                startStorySequence();
            }, 500);
        });
    }

    private void hideAllButtons() {
        choice1Button.setVisibility(View.GONE);
        choice2Button.setVisibility(View.GONE);
        choice3Button.setVisibility(View.GONE);
        continueButton.setVisibility(View.GONE);
    }

    private void handleChoice(int choiceIndex) {
        // Process choice consequences
        gameManager.processChoice(currentEvent, choiceIndex);
        
        // Show choice result if any
        String result = currentEvent.getChoiceResult(choiceIndex);
        if (result != null && !result.isEmpty()) {
            typewriterEffect.animateText(storyText, result, 50, () -> {
                new Handler().postDelayed(() -> {
                    eventIndex++;
                    updateProgressBar();
                    startStorySequence();
                }, 1000);
            });
        } else {
            eventIndex++;
            updateProgressBar();
            startStorySequence();
        }
    }

    private void updateProgressBar() {
        if (currentChapter != null) {
            int totalEvents = currentChapter.getStoryEvents().size();
            int progress = (int) ((eventIndex / (float) totalEvents) * 100);
            chapterProgressBar.setProgress(progress);
        }
    }

    private void completeChapter() {
        // Award experience and gold
        gameManager.completeChapter(currentChapter);
        
        // Check if this leads to AR treasure hunt
        if (currentChapter.hasARComponent()) {
            Intent intent = new Intent(this, ARActivity.class);
            intent.putExtra("chapter_id", currentChapter.getId());
            intent.putExtra("treasure_location", currentChapter.getTreasureLocation());
            startActivity(intent);
        } else {
            // Show completion screen
            Intent intent = new Intent(this, ChapterCompleteActivity.class);
            intent.putExtra("chapter_id", currentChapter.getId());
            startActivity(intent);
        }
        
        finish();
    }

    @Override
    public void onBackPressed() {
        // Save progress before leaving
        gameManager.saveChapterProgress(currentChapter.getId(), eventIndex);
        super.onBackPressed();
    }
}