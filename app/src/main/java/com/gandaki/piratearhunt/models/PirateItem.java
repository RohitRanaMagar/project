package com.gandaki.piratearhunt.models;

public class PirateItem {
    private String id;
    private String name;
    private String description;
    private int price;
    private ItemType type;
    private int quantity;
    private String iconResource;
    private boolean isEquipped;

    public enum ItemType {
        WEAPON,
        TREASURE,
        TOOL,
        CONSUMABLE,
        SPECIAL
    }

    public PirateItem() {
        // Default constructor for Firebase
    }

    public PirateItem(String id, String name, String description, int price, ItemType type) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.price = price;
        this.type = type;
        this.quantity = 1;
        this.isEquipped = false;
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public int getPrice() { return price; }
    public void setPrice(int price) { this.price = price; }

    public ItemType getType() { return type; }
    public void setType(ItemType type) { this.type = type; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    public String getIconResource() { return iconResource; }
    public void setIconResource(String iconResource) { this.iconResource = iconResource; }

    public boolean isEquipped() { return isEquipped; }
    public void setEquipped(boolean equipped) { isEquipped = equipped; }

    // Helper methods
    public void incrementQuantity() {
        this.quantity++;
    }

    public void decrementQuantity() {
        if (this.quantity > 0) {
            this.quantity--;
        }
    }

    public boolean canStack() {
        return type == ItemType.CONSUMABLE || type == ItemType.TREASURE;
    }

    public String getTypeDisplayName() {
        switch (type) {
            case WEAPON: return "⚔️ Weapon";
            case TREASURE: return "💰 Treasure";
            case TOOL: return "🔧 Tool";
            case CONSUMABLE: return "🍖 Consumable";
            case SPECIAL: return "✨ Special";
            default: return "❓ Unknown";
        }
    }
}