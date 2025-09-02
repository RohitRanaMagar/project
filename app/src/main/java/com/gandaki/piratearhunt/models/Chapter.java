package com.gandaki.piratearhunt.models;

import java.util.ArrayList;
import java.util.List;

public class Chapter {
    private String id;
    private String title;
    private String objective;
    private String description;
    private List<StoryEvent> storyEvents;
    private boolean unlocked;
    private boolean completed;
    private int currentEventIndex;
    private int difficultyLevel;
    private boolean hasARComponent;
    private String treasureLocation;
    private int requiredLevel;
    private String backgroundImage;
    private String chapterIcon;

    public Chapter(String id, String title, String objective) {
        this.id = id;
        this.title = title;
        this.objective = objective;
        this.storyEvents = new ArrayList<>();
        this.unlocked = false;
        this.completed = false;
        this.currentEventIndex = 0;
        this.difficultyLevel = 1;
        this.hasARComponent = false;
        this.requiredLevel = 1;
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getObjective() { return objective; }
    public void setObjective(String objective) { this.objective = objective; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public List<StoryEvent> getStoryEvents() { return storyEvents; }
    public void setStoryEvents(List<StoryEvent> storyEvents) { this.storyEvents = storyEvents; }
    
    public void addStoryEvent(StoryEvent event) {
        this.storyEvents.add(event);
    }

    public boolean isUnlocked() { return unlocked; }
    public void setUnlocked(boolean unlocked) { this.unlocked = unlocked; }

    public boolean isCompleted() { return completed; }
    public void setCompleted(boolean completed) { this.completed = completed; }

    public int getCurrentEventIndex() { return currentEventIndex; }
    public void setCurrentEventIndex(int currentEventIndex) { this.currentEventIndex = currentEventIndex; }

    public int getDifficultyLevel() { return difficultyLevel; }
    public void setDifficultyLevel(int difficultyLevel) { this.difficultyLevel = difficultyLevel; }

    public boolean hasARComponent() { return hasARComponent; }
    public void setHasARComponent(boolean hasARComponent) { this.hasARComponent = hasARComponent; }

    public String getTreasureLocation() { return treasureLocation; }
    public void setTreasureLocation(String treasureLocation) { this.treasureLocation = treasureLocation; }

    public int getRequiredLevel() { return requiredLevel; }
    public void setRequiredLevel(int requiredLevel) { this.requiredLevel = requiredLevel; }

    public String getBackgroundImage() { return backgroundImage; }
    public void setBackgroundImage(String backgroundImage) { this.backgroundImage = backgroundImage; }

    public String getChapterIcon() { return chapterIcon; }
    public void setChapterIcon(String chapterIcon) { this.chapterIcon = chapterIcon; }

    // Helper methods
    public int getProgressPercentage() {
        if (storyEvents.isEmpty()) return 0;
        return (int) ((currentEventIndex / (float) storyEvents.size()) * 100);
    }

    public boolean isInProgress() {
        return currentEventIndex > 0 && !completed;
    }

    public StoryEvent getCurrentEvent() {
        if (currentEventIndex < storyEvents.size()) {
            return storyEvents.get(currentEventIndex);
        }
        return null;
    }

    public int getTotalEvents() {
        return storyEvents.size();
    }

    public String getStatusText() {
        if (completed) return "Completed";
        if (isInProgress()) return "In Progress (" + getProgressPercentage() + "%)";
        if (unlocked) return "Available";
        return "Locked";
    }
}