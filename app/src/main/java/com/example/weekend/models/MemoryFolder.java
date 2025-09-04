package com.example.weekend.models;

public class MemoryFolder {
    private String name;
    private int itemCount;
    private boolean isFavorite;

    public MemoryFolder(String name, int itemCount, boolean isFavorite) {
        this.name = name;
        this.itemCount = itemCount;
        this.isFavorite = isFavorite;
    }

    // Getters and Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public int getItemCount() { return itemCount; }
    public boolean isFavorite() { return isFavorite; }
    public void setFavorite(boolean favorite) { isFavorite = favorite; }
}