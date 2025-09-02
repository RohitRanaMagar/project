package com.gandaki.piratearhunt.managers;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.appcompat.app.AlertDialog;
import com.gandaki.piratearhunt.models.Chapter;
import com.gandaki.piratearhunt.models.StoryEvent;
import com.gandaki.piratearhunt.models.PlayerStats;
import com.gandaki.piratearhunt.models.PirateItem;
import java.util.ArrayList;
import java.util.List;

public class SinglePlayerManager {
    private static SinglePlayerManager instance;
    private Context context;
    private SharedPreferences prefs;
    private PlayerStats playerStats;
    private List<Chapter> chapters;
    private List<PirateItem> inventory;

    private SinglePlayerManager(Context context) {
        this.context = context;
        this.prefs = context.getSharedPreferences("single_player_data", Context.MODE_PRIVATE);
        loadPlayerStats();
        initializeChapters();
        loadInventory();
    }

    public static SinglePlayerManager getInstance(Context context) {
        if (instance == null) {
            instance = new SinglePlayerManager(context);
        }
        return instance;
    }

    private void loadPlayerStats() {
        playerStats = new PlayerStats();
        playerStats.setName(prefs.getString("player_name", "Captain " + generateRandomName()));
        playerStats.setLevel(prefs.getInt("player_level", 1));
        playerStats.setExperience(prefs.getInt("player_exp", 0));
        playerStats.setGold(prefs.getInt("player_gold", 100));
        playerStats.setCurrentChapterId(prefs.getString("current_chapter", "chapter_1"));
    }

    private void savePlayerStats() {
        SharedPreferences.Editor editor = prefs.edit();
        editor.putString("player_name", playerStats.getName());
        editor.putInt("player_level", playerStats.getLevel());
        editor.putInt("player_exp", playerStats.getExperience());
        editor.putInt("player_gold", playerStats.getGold());
        editor.putString("current_chapter", playerStats.getCurrentChapterId());
        editor.apply();
    }

    private void initializeChapters() {
        chapters = new ArrayList<>();
        
        // Chapter 1: The Mysterious Map
        Chapter chapter1 = new Chapter("chapter_1", "The Mysterious Map", 
            "Discover the ancient pirate map that starts your adventure");
        chapter1.setUnlocked(true);
        chapter1.addStoryEvent(createMapDiscoveryEvent());
        chapter1.addStoryEvent(createTavernEvent());
        chapter1.addStoryEvent(createFirstClueEvent());
        chapters.add(chapter1);

        // Chapter 2: The Haunted Cove
        Chapter chapter2 = new Chapter("chapter_2", "The Haunted Cove", 
            "Brave the ghostly waters to find the first treasure piece");
        chapter2.addStoryEvent(createGhostShipEvent());
        chapter2.addStoryEvent(createCaveExplorationEvent());
        chapter2.setHasARComponent(true);
        chapters.add(chapter2);

        // Chapter 3: The Kraken's Lair
        Chapter chapter3 = new Chapter("chapter_3", "The Kraken's Lair", 
            "Face the legendary sea monster guarding ancient treasures");
        chapter3.addStoryEvent(createKrakenEncounterEvent());
        chapter3.addStoryEvent(createUnderwaterPuzzleEvent());
        chapter3.setHasARComponent(true);
        chapters.add(chapter3);

        // Chapter 4: The Pirate King's Legacy
        Chapter chapter4 = new Chapter("chapter_4", "The Pirate King's Legacy", 
            "Uncover the final secret of the legendary Pirate King");
        chapter4.addStoryEvent(createFinalBattleEvent());
        chapter4.addStoryEvent(createTreasureRevealEvent());
        chapter4.setHasARComponent(true);
        chapters.add(chapter4);

        // Load chapter progress
        loadChapterProgress();
    }

    private StoryEvent createMapDiscoveryEvent() {
        StoryEvent event = new StoryEvent();
        event.setStoryText("You stumble upon an old, weathered map in your grandmother's attic. " +
            "The parchment crackles as you unfold it, revealing mysterious symbols and an 'X' " +
            "marking what appears to be buried treasure. What do you do?");
        
        event.setChoices(new String[]{
            "Study the map carefully for clues",
            "Rush out immediately to find the treasure",
            "Research the map's history first"
        });
        
        event.setChoiceResults(new String[]{
            "Your careful study reveals hidden symbols that will help you later. +10 Wisdom",
            "Your eagerness leads to a wrong turn, but you gain valuable experience. +5 Experience",
            "You discover the map belonged to the famous Captain Blackbeard! +15 Knowledge"
        });
        
        return event;
    }

    private StoryEvent createTavernEvent() {
        StoryEvent event = new StoryEvent();
        event.setStoryText("At the Salty Sailor tavern, you overhear pirates talking about " +
            "a cursed treasure. An old sailor approaches you with knowing eyes. " +
            "'I see ye have the map, young one. But beware - that treasure comes with a price.'");
        
        event.setChoices(new String[]{
            "Ask the sailor about the curse",
            "Ignore the warning and leave",
            "Buy the sailor a drink for more information"
        });
        
        return event;
    }

    private StoryEvent createFirstClueEvent() {
        StoryEvent event = new StoryEvent();
        event.setStoryText("Following the map's first clue, you arrive at Moonlight Bay. " +
            "The tide is low, revealing ancient stone markers carved with pirate symbols. " +
            "Your adventure truly begins here...");
        
        return event;
    }

    private StoryEvent createGhostShipEvent() {
        StoryEvent event = new StoryEvent();
        event.setStoryText("As fog rolls in, a ghostly galleon emerges from the mist. " +
            "Spectral pirates beckon you aboard. Their captain speaks: " +
            "'Only those pure of heart may pass to the treasure beyond.'");
        
        event.setChoices(new String[]{
            "Board the ghost ship bravely",
            "Try to sail around the ship",
            "Challenge the ghost captain to a duel"
        });
        
        return event;
    }

    private StoryEvent createCaveExplorationEvent() {
        StoryEvent event = new StoryEvent();
        event.setStoryText("Inside the haunted cave, bioluminescent creatures light your path. " +
            "Ancient pirate treasures glitter in the eerie glow, but you sense you're not alone...");
        
        return event;
    }

    private StoryEvent createKrakenEncounterEvent() {
        StoryEvent event = new StoryEvent();
        event.setStoryText("Massive tentacles rise from the depths! The legendary Kraken " +
            "guards the underwater treasure vault. Its ancient eyes hold both wisdom and fury.");
        
        event.setChoices(new String[]{
            "Attempt to communicate with the Kraken",
            "Fight the beast with your weapons",
            "Offer a tribute from your inventory"
        });
        
        return event;
    }

    private StoryEvent createUnderwaterPuzzleEvent() {
        StoryEvent event = new StoryEvent();
        event.setStoryText("The Kraken presents you with an ancient puzzle lock. " +
            "Solve it correctly, and the treasure vault will open. Fail, and face the creature's wrath.");
        
        return event;
    }

    private StoryEvent createFinalBattleEvent() {
        StoryEvent event = new StoryEvent();
        event.setStoryText("The Pirate King's spirit materializes, challenging you to prove " +
            "your worth as his successor. This is the ultimate test of your pirate skills!");
        
        return event;
    }

    private StoryEvent createTreasureRevealEvent() {
        StoryEvent event = new StoryEvent();
        event.setStoryText("The final treasure chest opens, revealing not just gold and jewels, " +
            "but the Pirate King's crown and the secret to eternal adventure. " +
            "You have become the new Pirate King!");
        
        return event;
    }

    public void processChoice(StoryEvent event, int choiceIndex) {
        // Award different bonuses based on choices
        switch (choiceIndex) {
            case 0: // Usually the wise choice
                addExperience(15);
                break;
            case 1: // Usually the brave choice
                addExperience(10);
                addGold(25);
                break;
            case 2: // Usually the creative choice
                addExperience(12);
                // Might add special items
                break;
        }
        savePlayerStats();
    }

    public void completeChapter(Chapter chapter) {
        // Award completion bonuses
        addExperience(50 * chapter.getDifficultyLevel());
        addGold(100 * chapter.getDifficultyLevel());
        
        // Unlock next chapter
        unlockNextChapter(chapter.getId());
        
        // Mark chapter as completed
        markChapterCompleted(chapter.getId());
        
        savePlayerStats();
    }

    private void unlockNextChapter(String currentChapterId) {
        int currentIndex = getChapterIndex(currentChapterId);
        if (currentIndex >= 0 && currentIndex + 1 < chapters.size()) {
            chapters.get(currentIndex + 1).setUnlocked(true);
            saveChapterUnlockStatus(chapters.get(currentIndex + 1).getId(), true);
        }
    }

    private int getChapterIndex(String chapterId) {
        for (int i = 0; i < chapters.size(); i++) {
            if (chapters.get(i).getId().equals(chapterId)) {
                return i;
            }
        }
        return -1;
    }

    public void addExperience(int exp) {
        playerStats.setExperience(playerStats.getExperience() + exp);
        checkLevelUp();
    }

    public void addGold(int gold) {
        playerStats.setGold(playerStats.getGold() + gold);
    }

    private void checkLevelUp() {
        int expNeeded = getExpToNextLevel();
        if (playerStats.getExperience() >= expNeeded) {
            playerStats.setLevel(playerStats.getLevel() + 1);
            playerStats.setExperience(playerStats.getExperience() - expNeeded);
            // Show level up notification
        }
    }

    public int getExpToNextLevel() {
        return playerStats.getLevel() * 100; // Simple formula
    }

    // Getters for UI
    public String getPlayerName() { return playerStats.getName(); }
    public int getPlayerLevel() { return playerStats.getLevel(); }
    public int getCurrentExp() { return playerStats.getExperience(); }
    public int getPlayerGold() { return playerStats.getGold(); }
    
    public List<Chapter> getAllChapters() { return chapters; }
    
    public Chapter getCurrentChapter() {
        String currentId = playerStats.getCurrentChapterId();
        return getChapterById(currentId);
    }
    
    public Chapter getChapterById(String id) {
        for (Chapter chapter : chapters) {
            if (chapter.getId().equals(id)) {
                return chapter;
            }
        }
        return null;
    }

    public void showChapterRequirements(Context context, Chapter chapter) {
        new AlertDialog.Builder(context)
            .setTitle("Chapter Locked")
            .setMessage("Complete previous chapters to unlock: " + chapter.getTitle())
            .setPositiveButton("OK", null)
            .show();
    }

    private String generateRandomName() {
        String[] names = {"Blackbeard", "Redbeard", "Stormwind", "Seadog", "Ironhook"};
        return names[(int) (Math.random() * names.length)];
    }

    // Save/Load methods
    public void saveChapterProgress(String chapterId, int eventIndex) {
        prefs.edit().putInt("chapter_progress_" + chapterId, eventIndex).apply();
    }

    private void loadChapterProgress() {
        for (Chapter chapter : chapters) {
            int progress = prefs.getInt("chapter_progress_" + chapter.getId(), 0);
            chapter.setCurrentEventIndex(progress);
            
            boolean unlocked = prefs.getBoolean("chapter_unlocked_" + chapter.getId(), 
                chapter.getId().equals("chapter_1"));
            chapter.setUnlocked(unlocked);
            
            boolean completed = prefs.getBoolean("chapter_completed_" + chapter.getId(), false);
            chapter.setCompleted(completed);
        }
    }

    private void saveChapterUnlockStatus(String chapterId, boolean unlocked) {
        prefs.edit().putBoolean("chapter_unlocked_" + chapterId, unlocked).apply();
    }

    private void markChapterCompleted(String chapterId) {
        prefs.edit().putBoolean("chapter_completed_" + chapterId, true).apply();
    }

    private void loadInventory() {
        inventory = new ArrayList<>();
        // Load saved inventory items
    }
}