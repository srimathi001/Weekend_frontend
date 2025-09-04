package com.example.weekend.models;

public class FavoritePlace {
    private String title;
    private String description;
    private String distance;
    private int imageResId;

    public FavoritePlace(String title, String description, String distance, int imageResId) {
        this.title = title;
        this.description = description;
        this.distance = distance;
        this.imageResId = imageResId;
    }

    // Getters
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public String getDistance() { return distance; }
    public int getImageResId() { return imageResId; }
}