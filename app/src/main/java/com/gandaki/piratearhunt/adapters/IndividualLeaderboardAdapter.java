package com.gandaki.piratearhunt.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.gandaki.piratearhunt.R;
import com.gandaki.piratearhunt.models.LeaderboardEntry;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class IndividualLeaderboardAdapter extends RecyclerView.Adapter<IndividualLeaderboardAdapter.ViewHolder> {
    private List<LeaderboardEntry> leaderboardData;
    private SimpleDateFormat dateFormat;

    public IndividualLeaderboardAdapter(List<LeaderboardEntry> data) {
        this.leaderboardData = data;
        this.dateFormat = new SimpleDateFormat("MMM dd", Locale.getDefault());
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_individual_leaderboard, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        LeaderboardEntry entry = leaderboardData.get(position);
        
        holder.positionText.setText(entry.getRankEmoji() + " #" + entry.getPosition());
        holder.usernameText.setText(entry.getUsername() != null ? entry.getUsername() : "Unknown Pirate");
        holder.scoreText.setText(String.valueOf(entry.getScore()));
        holder.pirateRankText.setText(entry.getPirateRank());
        holder.treasuresText.setText("💰 " + entry.getTreasuresFound());
        holder.missionsText.setText("⚔️ " + entry.getMissionsCompleted());
        
        if (entry.getTeamName() != null && !entry.getTeamName().isEmpty()) {
            holder.teamText.setText("🏴‍☠️ " + entry.getTeamName());
            holder.teamText.setVisibility(View.VISIBLE);
        } else {
            holder.teamText.setVisibility(View.GONE);
        }
        
        if (entry.getLastActiveTime() > 0) {
            String lastActive = dateFormat.format(new Date(entry.getLastActiveTime()));
            holder.lastActiveText.setText("Last seen: " + lastActive);
        } else {
            holder.lastActiveText.setText("Last seen: Unknown");
        }
        
        // Highlight top 3
        if (entry.getPosition() <= 3) {
            holder.itemView.setBackgroundResource(R.drawable.pirate_overlay_bg);
            holder.itemView.setElevation(4f);
        } else {
            holder.itemView.setBackgroundResource(R.drawable.pirate_button_bg);
            holder.itemView.setElevation(2f);
        }
    }

    @Override
    public int getItemCount() {
        return leaderboardData.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView positionText, usernameText, scoreText, pirateRankText;
        TextView treasuresText, missionsText, teamText, lastActiveText;

        ViewHolder(View itemView) {
            super(itemView);
            positionText = itemView.findViewById(R.id.position_text);
            usernameText = itemView.findViewById(R.id.username_text);
            scoreText = itemView.findViewById(R.id.score_text);
            pirateRankText = itemView.findViewById(R.id.pirate_rank_text);
            treasuresText = itemView.findViewById(R.id.treasures_text);
            missionsText = itemView.findViewById(R.id.missions_text);
            teamText = itemView.findViewById(R.id.team_text);
            lastActiveText = itemView.findViewById(R.id.last_active_text);
        }
    }
}