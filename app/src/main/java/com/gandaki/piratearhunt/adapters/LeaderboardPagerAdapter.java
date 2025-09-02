package com.gandaki.piratearhunt.adapters;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.gandaki.piratearhunt.fragments.IndividualLeaderboardFragment;
import com.gandaki.piratearhunt.fragments.TeamLeaderboardFragment;
import com.gandaki.piratearhunt.models.LeaderboardEntry;
import com.gandaki.piratearhunt.models.TeamLeaderboardEntry;
import java.util.List;

public class LeaderboardPagerAdapter extends FragmentStateAdapter {
    private IndividualLeaderboardFragment individualFragment;
    private TeamLeaderboardFragment teamFragment;

    public LeaderboardPagerAdapter(@NonNull FragmentActivity fragmentActivity) {
        super(fragmentActivity);
        individualFragment = new IndividualLeaderboardFragment();
        teamFragment = new TeamLeaderboardFragment();
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        switch (position) {
            case 0:
                return individualFragment;
            case 1:
                return teamFragment;
            default:
                return individualFragment;
        }
    }

    @Override
    public int getItemCount() {
        return 2;
    }

    public void updateData(List<LeaderboardEntry> individualData, List<TeamLeaderboardEntry> teamData) {
        if (individualFragment != null) {
            individualFragment.updateLeaderboard(individualData);
        }
        if (teamFragment != null) {
            teamFragment.updateLeaderboard(teamData);
        }
    }
}