package com.gandaki.piratearhunt;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager2.widget.ViewPager2;

import com.gandaki.piratearhunt.adapters.TutorialPagerAdapter;

public class TutorialActivity extends AppCompatActivity {
    
    private ViewPager2 tutorialPager;
    private Button prevBtn, nextBtn, skipBtn, startBtn;
    private TextView pageIndicator;
    private TutorialPagerAdapter adapter;
    
    private int currentPage = 0;
    private final int TOTAL_PAGES = 6;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tutorial);
        
        initViews();
        setupTutorial();
        setupClickListeners();
    }

    private void initViews() {
        tutorialPager = findViewById(R.id.tutorialPager);
        prevBtn = findViewById(R.id.prevBtn);
        nextBtn = findViewById(R.id.nextBtn);
        skipBtn = findViewById(R.id.skipBtn);
        startBtn = findViewById(R.id.startBtn);
        pageIndicator = findViewById(R.id.pageIndicator);
    }

    private void setupTutorial() {
        adapter = new TutorialPagerAdapter(this);
        tutorialPager.setAdapter(adapter);
        
        tutorialPager.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageSelected(int position) {
                currentPage = position;
                updateUI();
            }
        });
        
        updateUI();
    }

    private void setupClickListeners() {
        prevBtn.setOnClickListener(v -> {
            if (currentPage > 0) {
                tutorialPager.setCurrentItem(currentPage - 1);
            }
        });

        nextBtn.setOnClickListener(v -> {
            if (currentPage < TOTAL_PAGES - 1) {
                tutorialPager.setCurrentItem(currentPage + 1);
            }
        });

        skipBtn.setOnClickListener(v -> finishTutorial());
        startBtn.setOnClickListener(v -> finishTutorial());
    }

    private void updateUI() {
        // Update page indicator
        pageIndicator.setText((currentPage + 1) + " / " + TOTAL_PAGES);
        
        // Update button visibility
        prevBtn.setEnabled(currentPage > 0);
        nextBtn.setVisibility(currentPage < TOTAL_PAGES - 1 ? Button.VISIBLE : Button.GONE);
        startBtn.setVisibility(currentPage == TOTAL_PAGES - 1 ? Button.VISIBLE : Button.GONE);
    }

    private void finishTutorial() {
        // Mark tutorial as completed
        getSharedPreferences("pirate_hunt_prefs", MODE_PRIVATE)
            .edit()
            .putBoolean("tutorial_completed", true)
            .apply();
        
        // Return to main activity
        Intent intent = new Intent(this, MainActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
        startActivity(intent);
        finish();
    }
}