package com.gandaki.piratearhunt.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.gandaki.piratearhunt.R;
import com.gandaki.piratearhunt.models.TeamLeaderboardEntry;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class TeamLeaderboardAdapter extends RecyclerView.Adapter<TeamLeaderboardAdapter.ViewHolder> {
    private List<TeamLeaderboardEntry> leaderboardData;
    private SimpleDateFormat dateFormat;

    public TeamLeaderboardAdapter(List<TeamLeaderboardEntry> data) {
        this.leaderboardData = data;
        this.dateFormat = new SimpleDateFormat("MMM dd", Locale.getDefault());
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_team_leaderboard, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        TeamLeaderboardEntry entry = leaderboardData.get(position);
        
        holder.positionText.setText(entry.getRankEmoji() + " #" + entry.getPosition());
        holder.teamNameText.setText(entry.getTeamName() != null ? entry.getTeamName() : "Unknown Crew");
        holder.totalScoreText.setText(String.valueOf(entry.getTotalScore()));
        holder.teamRankText.setText(entry.getTeamRank());
        holder.memberCountText.setText(entry.getMemberCount() + " pirates");
        holder.treasuresText.setText("💰 " + entry.getTreasuresFound());
        holder.missionsText.setText("⚔️ " + entry.getMissionsCompleted());
        
        // Average score per member
        double avgScore = entry.getAverageScore();
        holder.averageScoreText.setText("Avg: " + String.format(Locale.getDefault(), "%.1f", avgScore));
        
        if (entry.getTeamCaptain() != null && !entry.getTeamCaptain().isEmpty()) {
            holder.captainText.setText("Captain: " + entry.getTeamCaptain());
            holder.captainText.setVisibility(View.VISIBLE);
        } else {
            holder.captainText.setVisibility(View.GONE);
        }
        
        // Show member names (first few)
        if (entry.getMemberNames() != null && !entry.getMemberNames().isEmpty()) {
            StringBuilder members = new StringBuilder("Crew: ");
            List<String> memberNames = entry.getMemberNames();
            int maxShow = Math.min(3, memberNames.size());
            
            for (int i = 0; i < maxShow; i++) {
                members.append(memberNames.get(i));
                if (i < maxShow - 1) members.append(", ");
            }
            
            if (memberNames.size() > 3) {
                members.append(" +").append(memberNames.size() - 3).append(" more");
            }
            
            holder.membersText.setText(members.toString());
            holder.membersText.setVisibility(View.VISIBLE);
        } else {
            holder.membersText.setVisibility(View.GONE);
        }
        
        if (entry.getLastActiveTime() > 0) {
            String lastActive = dateFormat.format(new Date(entry.getLastActiveTime()));
            holder.lastActiveText.setText("Last active: " + lastActive);
        } else {
            holder.lastActiveText.setText("Last active: Unknown");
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
        TextView positionText, teamNameText, totalScoreText, teamRankText;
        TextView memberCountText, treasuresText, missionsText, averageScoreText;
        TextView captainText, membersText, lastActiveText;

        ViewHolder(View itemView) {
            super(itemView);
            positionText = itemView.findViewById(R.id.position_text);
            teamNameText = itemView.findViewById(R.id.team_name_text);
            totalScoreText = itemView.findViewById(R.id.total_score_text);
            teamRankText = itemView.findViewById(R.id.team_rank_text);
            memberCountText = itemView.findViewById(R.id.member_count_text);
            treasuresText = itemView.findViewById(R.id.treasures_text);
            missionsText = itemView.findViewById(R.id.missions_text);
            averageScoreText = itemView.findViewById(R.id.average_score_text);
            captainText = itemView.findViewById(R.id.captain_text);
            membersText = itemView.findViewById(R.id.members_text);
            lastActiveText = itemView.findViewById(R.id.last_active_text);
        }
    }
}