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
import com.gandaki.piratearhunt.adapters.IndividualLeaderboardAdapter;
import com.gandaki.piratearhunt.models.LeaderboardEntry;
import java.util.ArrayList;
import java.util.List;

public class IndividualLeaderboardFragment extends Fragment {
    private RecyclerView recyclerView;
    private IndividualLeaderboardAdapter adapter;
    private List<LeaderboardEntry> leaderboardData;

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        leaderboardData = new ArrayList<>();
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_individual_leaderboard, container, false);
        
        recyclerView = view.findViewById(R.id.individual_leaderboard_recycler);
        setupRecyclerView();
        
        return view;
    }

    private void setupRecyclerView() {
        adapter = new IndividualLeaderboardAdapter(leaderboardData);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        recyclerView.setAdapter(adapter);
    }

    public void updateLeaderboard(List<LeaderboardEntry> newData) {
        if (newData != null) {
            leaderboardData.clear();
            leaderboardData.addAll(newData);
            if (adapter != null) {
                adapter.notifyDataSetChanged();
            }
        }
    }
}