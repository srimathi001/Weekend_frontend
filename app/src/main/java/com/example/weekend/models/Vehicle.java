package com.example.weekend.models;

public class Vehicle {
    private String name;
    private int iconResId;
    private int quantity = 0;
    private double mileage = 0;
    private int fuelTypeIndex = 0;

    public Vehicle(String name, int iconResId) {
        this.name = name;
        this.iconResId = iconResId;
    }

    // Getters and Setters
    public String getName() { return name; }
    public int getIconResId() { return iconResId; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    public double getMileage() { return mileage; }
    public void setMileage(double mileage) { this.mileage = mileage; }
    public int getFuelTypeIndex() { return fuelTypeIndex; }
    public void setFuelTypeIndex(int fuelTypeIndex) { this.fuelTypeIndex = fuelTypeIndex; }
}