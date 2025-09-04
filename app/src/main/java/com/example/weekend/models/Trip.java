package com.example.weekend.models;

import java.io.Serializable;

public class Trip implements Serializable {
    private String title;
    private String location;
    private String fromDate;
    private String toDate;
    private String status; // "FUTURE", "COMPLETED", or "CANCELLED"
    private String imageUrl;
    private double transportCost;
    private double foodCost;
    private double hotelCost;
    // Add any other fields you need

    public Trip() {}

    // --- Getters ---
    public String getTitle() { return title; }
    public String getLocation() { return location; }
    public String getFromDate() { return fromDate; }
    public String getToDate() { return toDate; }
    public String getStatus() { return status; }
    public String getImageUrl() { return imageUrl; }
    public double getTransportCost() { return transportCost; }
    public double getFoodCost() { return foodCost; }
    public double getHotelCost() { return hotelCost; }

    // --- Setters ---
    public void setTitle(String title) { this.title = title; }
    public void setLocation(String location) { this.location = location; }
    public void setFromDate(String fromDate) { this.fromDate = fromDate; }
    public void setToDate(String toDate) { this.toDate = toDate; }
    public void setStatus(String status) { this.status = status; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }
    public void setTransportCost(double transportCost) { this.transportCost = transportCost; }
    public void setFoodCost(double foodCost) { this.foodCost = foodCost; }
    public void setHotelCost(double hotelCost) { this.hotelCost = hotelCost; }
}