package com.gandaki.piratearhunt.managers;

import android.content.Context;
import android.location.Location;
import android.widget.Toast;

import com.gandaki.piratearhunt.models.Mission;
import com.gandaki.piratearhunt.models.TreasureChest;
import com.gandaki.piratearhunt.utils.WeatherAPI;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class MissionManager {
    private Context context;
    private List<Mission> activeMissions;
    private List<TreasureChest> treasureLocations;
    private WeatherAPI weatherAPI;
    
    // MalMul coordinates at Gandaki University
    private static final double MALMUL_LAT = 28.1168;
    private static final double MALMUL_LNG = 84.1018;
    
    // Campus treasure locations
    private static final double[][] TREASURE_LOCATIONS = {
        {28.1170, 84.1020}, // Near library
        {28.1165, 84.1015}, // Main building
        {28.1172, 84.1022}, // Sports ground
        {28.1160, 84.1010}, // Cafeteria area
        {28.1175, 84.1025}  // Garden area
    };

    public MissionManager(Context context) {
        this.context = context;
        this.activeMissions = new ArrayList<>();
        this.treasureLocations = new ArrayList<>();
        this.weatherAPI = new WeatherAPI();
        
        generateInitialMissions();
    }

    private void generateInitialMissions() {
        // Generate 3 random missions
        Random random = new Random();
        
        for (int i = 0; i < 3; i++) {
            double[] location = TREASURE_LOCATIONS[random.nextInt(TREASURE_LOCATIONS.length)];
            
            Mission mission = new Mission(
                "mission_" + i,
                "Find the treasure at " + getLocationName(i),
                location[0],
                location[1],
                10, // 10 meter radius for precise treasure hunting
                Mission.MissionType.TREASURE_HUNT
            );
            
            activeMissions.add(mission);
        }
    }

    public void checkNearbyMissions(Location playerLocation) {
        for (Mission mission : activeMissions) {
            if (!mission.isCompleted()) {
                double distance = LocationManager.calculateDistance(
                    playerLocation.getLatitude(), 
                    playerLocation.getLongitude(),
                    mission.getLatitude(),
                    mission.getLongitude()
                );
                
                if (distance <= mission.getRadius()) {
                    activateMission(mission);
                }
            }
        }
    }

    private void activateMission(Mission mission) {
        mission.setActive(true);
        Toast.makeText(context, "Mission activated: " + mission.getDescription(), 
            Toast.LENGTH_LONG).show();
        
        // Generate weather-based bonus if applicable
        checkWeatherBonus(mission);
    }

    private void checkWeatherBonus(Mission mission) {
        weatherAPI.getCurrentWeather(mission.getLatitude(), mission.getLongitude(), 
            new WeatherAPI.WeatherCallback() {
                @Override
                public void onWeatherReceived(String weather, double temperature) {
                    if (weather.contains("rain")) {
                        mission.setBonusMultiplier(1.5f); // 50% bonus in rain
                        Toast.makeText(context, "Rainy weather bonus activated!", 
                            Toast.LENGTH_SHORT).show();
                    } else if (weather.contains("clear")) {
                        mission.setBonusMultiplier(1.2f); // 20% bonus in clear weather
                    }
                }
                
                @Override
                public void onError(String error) {
                    // Default bonus
                    mission.setBonusMultiplier(1.0f);
                }
            });
    }

    public void completeMission(String missionId) {
        for (Mission mission : activeMissions) {
            if (mission.getId().equals(missionId)) {
                mission.setCompleted(true);
                
                // Generate new mission to replace completed one
                generateNewMission();
                break;
            }
        }
    }

    private void generateNewMission() {
        Random random = new Random();
        double[] location = TREASURE_LOCATIONS[random.nextInt(TREASURE_LOCATIONS.length)];
        
        Mission newMission = new Mission(
            "mission_" + System.currentTimeMillis(),
            "New treasure discovered at " + getLocationName(random.nextInt(5)),
            location[0],
            location[1],
            10, // 10 meter radius for precise treasure hunting
            Mission.MissionType.TREASURE_HUNT
        );
        
        activeMissions.add(newMission);
    }

    public void checkMissionProgress(int treasuresCollected) {
        // Check if any missions can be completed based on treasure count
        for (Mission mission : activeMissions) {
            if (mission.isActive() && !mission.isCompleted()) {
                if (mission.getType() == Mission.MissionType.TREASURE_HUNT && treasuresCollected >= 3) {
                    completeMission(mission.getId());
                    Toast.makeText(context, "Mission completed! Well done, pirate!", 
                        Toast.LENGTH_LONG).show();
                }
            }
        }
    }

    private String getLocationName(int index) {
        String[] names = {"Library", "Main Building", "Sports Ground", "Cafeteria", "Garden"};
        return names[index % names.length];
    }

    public List<Mission> getActiveMissions() {
        return activeMissions;
    }

    // Check if player is near MalMul POI
    public boolean isNearMalMul(Location playerLocation) {
        double distance = LocationManager.calculateDistance(
            playerLocation.getLatitude(),
            playerLocation.getLongitude(),
            MALMUL_LAT,
            MALMUL_LNG
        );
        
        return distance <= 20; // 20 meter radius around MalMul (special location)
    }

    // Add treasure location to the manager
    public void addTreasureLocation(TreasureChest treasure) {
        treasureLocations.add(treasure);
    }

    // Get treasures within specified radius of player location
    public List<TreasureChest> getNearbyTreasures(double playerLat, double playerLng, double radiusMeters) {
        List<TreasureChest> nearbyTreasures = new ArrayList<>();
        
        for (TreasureChest treasure : treasureLocations) {
            double distance = LocationManager.calculateDistance(
                playerLat, playerLng,
                treasure.getLatitude(), treasure.getLongitude()
            );
            
            if (distance <= radiusMeters && !treasure.isCollected()) {
                nearbyTreasures.add(treasure);
            }
        }
        
        return nearbyTreasures;
    }

    // Mark treasure as collected
    public void markTreasureCollected(String treasureId) {
        for (TreasureChest treasure : treasureLocations) {
            if (treasure.getId().equals(treasureId)) {
                treasure.setCollected(true);
                break;
            }
        }
    }

    // Get all treasure locations for map display
    public List<TreasureChest> getAllTreasureLocations() {
        return new ArrayList<>(treasureLocations);
    }

    // Check if all treasures in an area are collected
    public boolean areAllTreasuresCollectedInArea(double centerLat, double centerLng, double radius) {
        List<TreasureChest> treasuresInArea = getNearbyTreasures(centerLat, centerLng, radius);
        
        for (TreasureChest treasure : treasuresInArea) {
            if (!treasure.isCollected()) {
                return false;
            }
        }
        
        return !treasuresInArea.isEmpty(); // Return true only if there were treasures and all are collected
    }
}