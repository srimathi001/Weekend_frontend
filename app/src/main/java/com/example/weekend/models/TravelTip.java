package com.example.weekend.models;

public class TravelTip {
    private String title;
    private String date;
    private String category;
    private String description;

    public TravelTip(String title, String date, String category, String description) {
        this.title = title;
        this.date = date;
        this.category = category;
        this.description = description;
    }

    // Getters and Setters
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}