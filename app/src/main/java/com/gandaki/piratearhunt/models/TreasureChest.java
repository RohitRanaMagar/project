package com.gandaki.piratearhunt.models;

public class TreasureChest {
    private String id;
    private double latitude;
    private double longitude;
    private boolean isCollected;
    private int value;
    private String type;

    public TreasureChest(String id, double latitude, double longitude, int value, String type) {
        this.id = id;
        this.latitude = latitude;
        this.longitude = longitude;
        this.value = value;
        this.type = type;
        this.isCollected = false;
    }

    // Getters and setters
    public String getId() { return id; }
    public double getLatitude() { return latitude; }
    public double getLongitude() { return longitude; }
    public boolean isCollected() { return isCollected; }
    public int getValue() { return value; }
    public String getType() { return type; }

    public void setCollected(boolean collected) { isCollected = collected; }
}