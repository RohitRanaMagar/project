package com.gandaki.piratearhunt;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.gandaki.piratearhunt.adapters.LeaderboardPagerAdapter;
import com.gandaki.piratearhunt.managers.LeaderboardManager;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

public class LeaderboardActivity extends AppCompatActivity {
    private ViewPager2 viewPager;
    private TabLayout tabLayout;
    private ImageButton backButton;
    private ProgressBar loadingProgress;
    private TextView titleText;
    private LeaderboardManager leaderboardManager;
    private LeaderboardPagerAdapter pagerAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_leaderboard);
        
        initializeViews();
        setupLeaderboard();
        setupBackButton();
    }

    private void initializeViews() {
        viewPager = findViewById(R.id.leaderboard_viewpager);
        tabLayout = findViewById(R.id.leaderboard_tabs);
        backButton = findViewById(R.id.back_button);
        loadingProgress = findViewById(R.id.loading_progress);
        titleText = findViewById(R.id.title_text);
        
        titleText.setText("🏴‍☠️ Pirate Leaderboard");
    }

    private void setupLeaderboard() {
        leaderboardManager = new LeaderboardManager();
        pagerAdapter = new LeaderboardPagerAdapter(this);
        viewPager.setAdapter(pagerAdapter);
        
        // Setup tabs
        new TabLayoutMediator(tabLayout, viewPager, (tab, position) -> {
            switch (position) {
                case 0:
                    tab.setText("🏆 Individual");
                    break;
                case 1:
                    tab.setText("⚔️ Teams");
                    break;
            }
        }).attach();
        
        loadLeaderboardData();
    }

    private void loadLeaderboardData() {
        showLoading(true);
        
        leaderboardManager.loadIndividualLeaderboard(new LeaderboardManager.LeaderboardCallback() {
            @Override
            public void onSuccess() {
                leaderboardManager.loadTeamLeaderboard(new LeaderboardManager.LeaderboardCallback() {
                    @Override
                    public void onSuccess() {
                        runOnUiThread(() -> {
                            showLoading(false);
                            pagerAdapter.updateData(
                                leaderboardManager.getIndividualLeaderboard(),
                                leaderboardManager.getTeamLeaderboard()
                            );
                        });
                    }

                    @Override
                    public void onError(String error) {
                        runOnUiThread(() -> {
                            showLoading(false);
                            showError("Failed to load team leaderboard: " + error);
                        });
                    }
                });
            }

            @Override
            public void onError(String error) {
                runOnUiThread(() -> {
                    showLoading(false);
                    showError("Failed to load individual leaderboard: " + error);
                });
            }
        });
    }

    private void showLoading(boolean show) {
        loadingProgress.setVisibility(show ? View.VISIBLE : View.GONE);
        viewPager.setVisibility(show ? View.GONE : View.VISIBLE);
        tabLayout.setVisibility(show ? View.GONE : View.VISIBLE);
    }

    private void showError(String message) {
        Toast.makeText(this, message, Toast.LENGTH_LONG).show();
    }

    private void setupBackButton() {
        backButton.setOnClickListener(v -> finish());
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Refresh leaderboard when returning to activity
        loadLeaderboardData();
    }
}