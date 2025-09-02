package com.gandaki.piratearhunt.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.gandaki.piratearhunt.R;
import com.gandaki.piratearhunt.adapters.TeamLeaderboardAdapter;
import com.gandaki.piratearhunt.models.TeamLeaderboardEntry;
import java.util.ArrayList;
import java.util.List;

public class TeamLeaderboardFragment extends Fragment {
    private RecyclerView recyclerView;
    private TeamLeaderboardAdapter adapter;
    private List<TeamLeaderboardEntry> leaderboardData;

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        leaderboardData = new ArrayList<>();
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_team_leaderboard, container, false);
        
        recyclerView = view.findViewById(R.id.team_leaderboard_recycler);
        setupRecyclerView();
        
        return view;
    }

    private void setupRecyclerView() {
        adapter = new TeamLeaderboardAdapter(leaderboardData);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        recyclerView.setAdapter(adapter);
    }

    public void updateLeaderboard(List<TeamLeaderboardEntry> newData) {
        if (newData != null) {
            leaderboardData.clear();
            leaderboardData.addAll(newData);
            if (adapter != null) {
                adapter.notifyDataSetChanged();
            }
        }
    }
}