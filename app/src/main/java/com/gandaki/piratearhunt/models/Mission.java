package com.gandaki.piratearhunt.models;

public class Mission {
    private String id;
    private String description;
    private double latitude;
    private double longitude;
    private int radius;
    private MissionType type;
    private boolean isActive;
    private boolean isCompleted;
    private float bonusMultiplier;

    public enum MissionType {
        TREASURE_HUNT,
        PUZZLE_SOLVE,
        AR_CLUE_DISCOVERY
    }

    public Mission(String id, String description, double latitude, double longitude, 
                   int radius, MissionType type) {
        this.id = id;
        this.description = description;
        this.latitude = latitude;
        this.longitude = longitude;
        this.radius = radius;
        this.type = type;
        this.isActive = false;
        this.isCompleted = false;
        this.bonusMultiplier = 1.0f;
    }

    // Getters and setters
    public String getId() { return id; }
    public String getDescription() { return description; }
    public double getLatitude() { return latitude; }
    public double getLongitude() { return longitude; }
    public int getRadius() { return radius; }
    public MissionType getType() { return type; }
    public boolean isActive() { return isActive; }
    public boolean isCompleted() { return isCompleted; }
    public float getBonusMultiplier() { return bonusMultiplier; }

    public void setActive(boolean active) { isActive = active; }
    public void setCompleted(boolean completed) { isCompleted = completed; }
    public void setBonusMultiplier(float bonusMultiplier) { this.bonusMultiplier = bonusMultiplier; }
}