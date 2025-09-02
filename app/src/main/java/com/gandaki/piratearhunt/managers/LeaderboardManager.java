package com.gandaki.piratearhunt.managers;

import com.gandaki.piratearhunt.models.LeaderboardEntry;
import com.gandaki.piratearhunt.models.TeamLeaderboardEntry;
import com.google.firebase.database.*;
import java.util.*;

public class LeaderboardManager {
    private DatabaseReference databaseRef;
    private List<LeaderboardEntry> individualLeaderboard;
    private List<TeamLeaderboardEntry> teamLeaderboard;

    public interface LeaderboardCallback {
        void onSuccess();
        void onError(String error);
    }

    public LeaderboardManager() {
        databaseRef = FirebaseDatabase.getInstance().getReference();
        individualLeaderboard = new ArrayList<>();
        teamLeaderboard = new ArrayList<>();
    }

    public void loadIndividualLeaderboard(LeaderboardCallback callback) {
        databaseRef.child("users").orderByChild("score").limitToLast(100)
                .addListenerForSingleValueEvent(new ValueEventListener() {
                    @Override
                    public void onDataChange(DataSnapshot dataSnapshot) {
                        individualLeaderboard.clear();
                        
                        for (DataSnapshot userSnapshot : dataSnapshot.getChildren()) {
                            try {
                                LeaderboardEntry entry = new LeaderboardEntry();
                                entry.setUserId(userSnapshot.getKey());
                                entry.setUsername(userSnapshot.child("username").getValue(String.class));
                                entry.setScore(userSnapshot.child("score").getValue(Integer.class) != null ? 
                                    userSnapshot.child("score").getValue(Integer.class) : 0);
                                entry.setTreasuresFound(userSnapshot.child("treasuresFound").getValue(Integer.class) != null ? 
                                    userSnapshot.child("treasuresFound").getValue(Integer.class) : 0);
                                entry.setMissionsCompleted(userSnapshot.child("missionsCompleted").getValue(Integer.class) != null ? 
                                    userSnapshot.child("missionsCompleted").getValue(Integer.class) : 0);
                                entry.setProfileImageUrl(userSnapshot.child("profileImageUrl").getValue(String.class));
                                entry.setLastActiveTime(userSnapshot.child("lastActiveTime").getValue(Long.class) != null ? 
                                    userSnapshot.child("lastActiveTime").getValue(Long.class) : 0);
                                entry.setTeamId(userSnapshot.child("teamId").getValue(String.class));
                                entry.setTeamName(userSnapshot.child("teamName").getValue(String.class));
                                
                                individualLeaderboard.add(entry);
                            } catch (Exception e) {
                                // Skip invalid entries
                            }
                        }
                        
                        // Sort by score (descending) and assign positions
                        Collections.sort(individualLeaderboard, (a, b) -> Integer.compare(b.getScore(), a.getScore()));
                        for (int i = 0; i < individualLeaderboard.size(); i++) {
                            individualLeaderboard.get(i).setPosition(i + 1);
                        }
                        
                        callback.onSuccess();
                    }

                    @Override
                    public void onCancelled(DatabaseError databaseError) {
                        callback.onError(databaseError.getMessage());
                    }
                });
    }

    public void loadTeamLeaderboard(LeaderboardCallback callback) {
        databaseRef.child("teams").orderByChild("totalScore").limitToLast(50)
                .addListenerForSingleValueEvent(new ValueEventListener() {
                    @Override
                    public void onDataChange(DataSnapshot dataSnapshot) {
                        teamLeaderboard.clear();
                        
                        for (DataSnapshot teamSnapshot : dataSnapshot.getChildren()) {
                            try {
                                TeamLeaderboardEntry entry = new TeamLeaderboardEntry();
                                entry.setTeamId(teamSnapshot.getKey());
                                entry.setTeamName(teamSnapshot.child("teamName").getValue(String.class));
                                entry.setTeamCaptain(teamSnapshot.child("captain").getValue(String.class));
                                entry.setTotalScore(teamSnapshot.child("totalScore").getValue(Integer.class) != null ? 
                                    teamSnapshot.child("totalScore").getValue(Integer.class) : 0);
                                entry.setMemberCount(teamSnapshot.child("memberCount").getValue(Integer.class) != null ? 
                                    teamSnapshot.child("memberCount").getValue(Integer.class) : 0);
                                entry.setTreasuresFound(teamSnapshot.child("treasuresFound").getValue(Integer.class) != null ? 
                                    teamSnapshot.child("treasuresFound").getValue(Integer.class) : 0);
                                entry.setMissionsCompleted(teamSnapshot.child("missionsCompleted").getValue(Integer.class) != null ? 
                                    teamSnapshot.child("missionsCompleted").getValue(Integer.class) : 0);
                                entry.setLastActiveTime(teamSnapshot.child("lastActiveTime").getValue(Long.class) != null ? 
                                    teamSnapshot.child("lastActiveTime").getValue(Long.class) : 0);
                                
                                // Get member names
                                List<String> memberNames = new ArrayList<>();
                                DataSnapshot membersSnapshot = teamSnapshot.child("members");
                                for (DataSnapshot memberSnapshot : membersSnapshot.getChildren()) {
                                    String memberName = memberSnapshot.child("username").getValue(String.class);
                                    if (memberName != null) {
                                        memberNames.add(memberName);
                                    }
                                }
                                entry.setMemberNames(memberNames);
                                
                                teamLeaderboard.add(entry);
                            } catch (Exception e) {
                                // Skip invalid entries
                            }
                        }
                        
                        // Sort by total score (descending) and assign positions
                        Collections.sort(teamLeaderboard, (a, b) -> Integer.compare(b.getTotalScore(), a.getTotalScore()));
                        for (int i = 0; i < teamLeaderboard.size(); i++) {
                            teamLeaderboard.get(i).setPosition(i + 1);
                        }
                        
                        callback.onSuccess();
                    }

                    @Override
                    public void onCancelled(DatabaseError databaseError) {
                        callback.onError(databaseError.getMessage());
                    }
                });
    }

    public List<LeaderboardEntry> getIndividualLeaderboard() {
        return individualLeaderboard;
    }

    public List<TeamLeaderboardEntry> getTeamLeaderboard() {
        return teamLeaderboard;
    }

    public void updateUserScore(String userId, int newScore, int treasures, int missions) {
        Map<String, Object> updates = new HashMap<>();
        updates.put("score", newScore);
        updates.put("treasuresFound", treasures);
        updates.put("missionsCompleted", missions);
        updates.put("lastActiveTime", System.currentTimeMillis());
        
        databaseRef.child("users").child(userId).updateChildren(updates);
    }

    public void updateTeamScore(String teamId, int newScore, int treasures, int missions) {
        Map<String, Object> updates = new HashMap<>();
        updates.put("totalScore", newScore);
        updates.put("treasuresFound", treasures);
        updates.put("missionsCompleted", missions);
        updates.put("lastActiveTime", System.currentTimeMillis());
        
        databaseRef.child("teams").child(teamId).updateChildren(updates);
    }
}