package com.gandaki.piratearhunt.models;

public class StoryEvent {
    private String id;
    private String storyText;
    private String[] choices;
    private String[] choiceResults;
    private int imageResource;
    private int characterImage;
    private String backgroundMusic;
    private String soundEffect;
    private boolean hasChoices;
    private EventType eventType;
    private String nextEventId;

    public enum EventType {
        STORY,
        CHOICE,
        BATTLE,
        PUZZLE,
        AR_TRIGGER
    }

    public StoryEvent() {
        this.eventType = EventType.STORY;
        this.hasChoices = false;
    }

    public StoryEvent(String storyText) {
        this();
        this.storyText = storyText;
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getStoryText() { return storyText; }
    public void setStoryText(String storyText) { this.storyText = storyText; }

    public String[] getChoices() { return choices; }
    public void setChoices(String[] choices) { 
        this.choices = choices; 
        this.hasChoices = choices != null && choices.length > 0;
    }

    public String[] getChoiceResults() { return choiceResults; }
    public void setChoiceResults(String[] choiceResults) { this.choiceResults = choiceResults; }

    public int getImageResource() { return imageResource; }
    public void setImageResource(int imageResource) { this.imageResource = imageResource; }

    public int getCharacterImage() { return characterImage; }
    public void setCharacterImage(int characterImage) { this.characterImage = characterImage; }

    public String getBackgroundMusic() { return backgroundMusic; }
    public void setBackgroundMusic(String backgroundMusic) { this.backgroundMusic = backgroundMusic; }

    public String getSoundEffect() { return soundEffect; }
    public void setSoundEffect(String soundEffect) { this.soundEffect = soundEffect; }

    public boolean hasChoices() { return hasChoices; }
    public void setHasChoices(boolean hasChoices) { this.hasChoices = hasChoices; }

    public EventType getEventType() { return eventType; }
    public void setEventType(EventType eventType) { this.eventType = eventType; }

    public String getNextEventId() { return nextEventId; }
    public void setNextEventId(String nextEventId) { this.nextEventId = nextEventId; }

    // Helper methods
    public String getChoiceResult(int choiceIndex) {
        if (choiceResults != null && choiceIndex >= 0 && choiceIndex < choiceResults.length) {
            return choiceResults[choiceIndex];
        }
        return null;
    }

    public boolean isChoiceEvent() {
        return eventType == EventType.CHOICE || hasChoices;
    }

    public boolean isBattleEvent() {
        return eventType == EventType.BATTLE;
    }

    public boolean isPuzzleEvent() {
        return eventType == EventType.PUZZLE;
    }

    public boolean isARTrigger() {
        return eventType == EventType.AR_TRIGGER;
    }

    public int getChoiceCount() {
        return choices != null ? choices.length : 0;
    }
}