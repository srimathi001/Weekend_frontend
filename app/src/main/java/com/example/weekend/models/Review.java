package com.example.weekend.models;

public class Review {
    private String userName;
    private String userInitials;
    private String date;
    private String placeName;
    private String location;
    private float rating;
    private String reviewText;

    public Review(String userName, String userInitials, String date, String placeName, String location, float rating, String reviewText) {
        this.userName = userName;
        this.userInitials = userInitials;
        this.date = date;
        this.placeName = placeName;
        this.location = location;
        this.rating = rating;
        this.reviewText = reviewText;
    }

    // Getters for all fields
    public String getUserName() { return userName; }
    public String getUserInitials() { return userInitials; }
    public String getDate() { return date; }
    public String getPlaceName() { return placeName; }
    public String getLocation() { return location; }
    public float getRating() { return rating; }
    public String getReviewText() { return reviewText; }
}