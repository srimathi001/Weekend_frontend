package com.example.weekend.models;

import java.io.Serializable;

// Using Serializable to easily pass the object between activities
public class AdminTrip implements Serializable {
    public enum Status { UPCOMING, COMPLETED, CANCELLED }

    private String tripName;
    private String userName;
    private String location;
    private String dateRange;
    private Status status;

    // Extra details for the details page
    private int totalVisitors;
    private String transportType;
    private int costSummary;
    private String cancelledBy;
    private String cancelReason;


    public AdminTrip(String tripName, String userName, String location, String dateRange, Status status, int totalVisitors, String transportType, int costSummary, String cancelledBy, String cancelReason) {
        this.tripName = tripName;
        this.userName = userName;
        this.location = location;
        this.dateRange = dateRange;
        this.status = status;
        this.totalVisitors = totalVisitors;
        this.transportType = transportType;
        this.costSummary = costSummary;
        this.cancelledBy = cancelledBy;
        this.cancelReason = cancelReason;
    }

    // Add getters for all fields
    public String getTripName() { return tripName; }
    public String getUserName() { return userName; }
    public String getLocation() { return location; }
    public String getDateRange() { return dateRange; }
    public Status getStatus() { return status; }
    public int getTotalVisitors() { return totalVisitors; }
    public String getTransportType() { return transportType; }
    public int getCostSummary() { return costSummary; }
    public String getCancelledBy() { return cancelledBy; }
    public String getCancelReason() { return cancelReason; }
}