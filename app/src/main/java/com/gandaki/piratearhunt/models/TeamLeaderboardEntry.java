package com.gandaki.piratearhunt.models;

import java.util.List;

public class TeamLeaderboardEntry {
    private String teamId;
    private String teamName;
    private String teamCaptain;
    private int totalScore;
    private int memberCount;
    private int treasuresFound;
    private int missionsCompleted;
    private List<String> memberNames;
    private String teamRank;
    private long lastActiveTime;
    private int position;

    public TeamLeaderboardEntry() {
        // Default constructor required for Firebase
    }

    public TeamLeaderboardEntry(String teamId, String teamName, int totalScore) {
        this.teamId = teamId;
        this.teamName = teamName;
        this.totalScore = totalScore;
        this.teamRank = calculateTeamRank(totalScore);
    }

    // Getters and Setters
    public String getTeamId() { return teamId; }
    public void setTeamId(String teamId) { this.teamId = teamId; }

    public String getTeamName() { return teamName; }
    public void setTeamName(String teamName) { this.teamName = teamName; }

    public String getTeamCaptain() { return teamCaptain; }
    public void setTeamCaptain(String teamCaptain) { this.teamCaptain = teamCaptain; }

    public int getTotalScore() { return totalScore; }
    public void setTotalScore(int totalScore) { 
        this.totalScore = totalScore;
        this.teamRank = calculateTeamRank(totalScore);
    }

    public int getMemberCount() { return memberCount; }
    public void setMemberCount(int memberCount) { this.memberCount = memberCount; }

    public int getTreasuresFound() { return treasuresFound; }
    public void setTreasuresFound(int treasuresFound) { this.treasuresFound = treasuresFound; }

    public int getMissionsCompleted() { return missionsCompleted; }
    public void setMissionsCompleted(int missionsCompleted) { this.missionsCompleted = missionsCompleted; }

    public List<String> getMemberNames() { return memberNames; }
    public void setMemberNames(List<String> memberNames) { this.memberNames = memberNames; }

    public String getTeamRank() { return teamRank; }
    public void setTeamRank(String teamRank) { this.teamRank = teamRank; }

    public long getLastActiveTime() { return lastActiveTime; }
    public void setLastActiveTime(long lastActiveTime) { this.lastActiveTime = lastActiveTime; }

    public int getPosition() { return position; }
    public void setPosition(int position) { this.position = position; }

    private String calculateTeamRank(int score) {
        if (score >= 50000) return "🏴‍☠️ Legendary Fleet";
        else if (score >= 25000) return "⚔️ Elite Crew";
        else if (score >= 10000) return "🗡️ Veteran Pirates";
        else if (score >= 5000) return "⚓ Seasoned Sailors";
        else if (score >= 2000) return "🦜 Rising Crew";
        else if (score >= 500) return "⛵ New Recruits";
        else return "🌊 Landlubber Gang";
    }

    public String getRankEmoji() {
        switch (position) {
            case 1: return "🥇";
            case 2: return "🥈";
            case 3: return "🥉";
            default: return "🏴‍☠️";
        }
    }

    public double getAverageScore() {
        return memberCount > 0 ? (double) totalScore / memberCount : 0;
    }
}