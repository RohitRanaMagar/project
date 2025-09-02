package com.gandaki.piratearhunt.models;

public class LeaderboardEntry {
    private String userId;
    private String username;
    private String profileImageUrl;
    private int score;
    private int treasuresFound;
    private int missionsCompleted;
    private String pirateRank;
    private long lastActiveTime;
    private String teamId;
    private String teamName;
    private int position;

    public LeaderboardEntry() {
        // Default constructor required for Firebase
    }

    public LeaderboardEntry(String userId, String username, int score) {
        this.userId = userId;
        this.username = username;
        this.score = score;
        this.pirateRank = calculatePirateRank(score);
    }

    // Getters and Setters
    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getProfileImageUrl() { return profileImageUrl; }
    public void setProfileImageUrl(String profileImageUrl) { this.profileImageUrl = profileImageUrl; }

    public int getScore() { return score; }
    public void setScore(int score) { 
        this.score = score;
        this.pirateRank = calculatePirateRank(score);
    }

    public int getTreasuresFound() { return treasuresFound; }
    public void setTreasuresFound(int treasuresFound) { this.treasuresFound = treasuresFound; }

    public int getMissionsCompleted() { return missionsCompleted; }
    public void setMissionsCompleted(int missionsCompleted) { this.missionsCompleted = missionsCompleted; }

    public String getPirateRank() { return pirateRank; }
    public void setPirateRank(String pirateRank) { this.pirateRank = pirateRank; }

    public long getLastActiveTime() { return lastActiveTime; }
    public void setLastActiveTime(long lastActiveTime) { this.lastActiveTime = lastActiveTime; }

    public String getTeamId() { return teamId; }
    public void setTeamId(String teamId) { this.teamId = teamId; }

    public String getTeamName() { return teamName; }
    public void setTeamName(String teamName) { this.teamName = teamName; }

    public int getPosition() { return position; }
    public void setPosition(int position) { this.position = position; }

    private String calculatePirateRank(int score) {
        if (score >= 10000) return "🏴‍☠️ Pirate King";
        else if (score >= 5000) return "⚔️ Captain";
        else if (score >= 2500) return "🗡️ First Mate";
        else if (score >= 1000) return "⚓ Quartermaster";
        else if (score >= 500) return "🦜 Boatswain";
        else if (score >= 100) return "⛵ Sailor";
        else return "🌊 Landlubber";
    }

    public String getRankEmoji() {
        switch (position) {
            case 1: return "🥇";
            case 2: return "🥈";
            case 3: return "🥉";
            default: return "🏴‍☠️";
        }
    }
}