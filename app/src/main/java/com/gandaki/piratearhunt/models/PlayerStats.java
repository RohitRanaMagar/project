package com.gandaki.piratearhunt.models;

import java.util.ArrayList;
import java.util.List;

public class PlayerStats {
    private String name;
    private int level;
    private int experience;
    private int gold;
    private int health;
    private int maxHealth;
    private int strength;
    private int wisdom;
    private int luck;
    private String currentChapterId;
    private List<String> completedChapters;
    private List<String> unlockedAchievements;
    private long totalPlayTime;
    private int treasuresFound;
    private int battlesWon;
    private int puzzlesSolved;

    public PlayerStats() {
        this.name = "Captain";
        this.level = 1;
        this.experience = 0;
        this.gold = 100;
        this.health = 100;
        this.maxHealth = 100;
        this.strength = 10;
        this.wisdom = 10;
        this.luck = 10;
        this.completedChapters = new ArrayList<>();
        this.unlockedAchievements = new ArrayList<>();
        this.totalPlayTime = 0;
        this.treasuresFound = 0;
        this.battlesWon = 0;
        this.puzzlesSolved = 0;
    }

    // Getters and Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getLevel() { return level; }
    public void setLevel(int level) { this.level = level; }

    public int getExperience() { return experience; }
    public void setExperience(int experience) { this.experience = experience; }

    public int getGold() { return gold; }
    public void setGold(int gold) { this.gold = gold; }

    public int getHealth() { return health; }
    public void setHealth(int health) { this.health = health; }

    public int getMaxHealth() { return maxHealth; }
    public void setMaxHealth(int maxHealth) { this.maxHealth = maxHealth; }

    public int getStrength() { return strength; }
    public void setStrength(int strength) { this.strength = strength; }

    public int getWisdom() { return wisdom; }
    public void setWisdom(int wisdom) { this.wisdom = wisdom; }

    public int getLuck() { return luck; }
    public void setLuck(int luck) { this.luck = luck; }

    public String getCurrentChapterId() { return currentChapterId; }
    public void setCurrentChapterId(String currentChapterId) { this.currentChapterId = currentChapterId; }

    public List<String> getCompletedChapters() { return completedChapters; }
    public void setCompletedChapters(List<String> completedChapters) { this.completedChapters = completedChapters; }

    public List<String> getUnlockedAchievements() { return unlockedAchievements; }
    public void setUnlockedAchievements(List<String> unlockedAchievements) { this.unlockedAchievements = unlockedAchievements; }

    public long getTotalPlayTime() { return totalPlayTime; }
    public void setTotalPlayTime(long totalPlayTime) { this.totalPlayTime = totalPlayTime; }

    public int getTreasuresFound() { return treasuresFound; }
    public void setTreasuresFound(int treasuresFound) { this.treasuresFound = treasuresFound; }

    public int getBattlesWon() { return battlesWon; }
    public void setBattlesWon(int battlesWon) { this.battlesWon = battlesWon; }

    public int getPuzzlesSolved() { return puzzlesSolved; }
    public void setPuzzlesSolved(int puzzlesSolved) { this.puzzlesSolved = puzzlesSolved; }

    // Helper methods
    public void addCompletedChapter(String chapterId) {
        if (!completedChapters.contains(chapterId)) {
            completedChapters.add(chapterId);
        }
    }

    public void addAchievement(String achievementId) {
        if (!unlockedAchievements.contains(achievementId)) {
            unlockedAchievements.add(achievementId);
        }
    }

    public boolean hasCompletedChapter(String chapterId) {
        return completedChapters.contains(chapterId);
    }

    public boolean hasAchievement(String achievementId) {
        return unlockedAchievements.contains(achievementId);
    }

    public int getTotalStats() {
        return strength + wisdom + luck;
    }

    public double getHealthPercentage() {
        return (double) health / maxHealth * 100;
    }

    public String getRankTitle() {
        if (level >= 50) return "Pirate King";
        if (level >= 40) return "Admiral";
        if (level >= 30) return "Captain";
        if (level >= 20) return "First Mate";
        if (level >= 10) return "Quartermaster";
        if (level >= 5) return "Sailor";
        return "Landlubber";
    }

    public void incrementTreasuresFound() {
        treasuresFound++;
    }

    public void incrementBattlesWon() {
        battlesWon++;
    }

    public void incrementPuzzlesSolved() {
        puzzlesSolved++;
    }

    public void addPlayTime(long milliseconds) {
        totalPlayTime += milliseconds;
    }

    public String getFormattedPlayTime() {
        long hours = totalPlayTime / (1000 * 60 * 60);
        long minutes = (totalPlayTime % (1000 * 60 * 60)) / (1000 * 60);
        return String.format("%dh %dm", hours, minutes);
    }
}