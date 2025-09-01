package com.example.weekend.models;

public class AdminPlace {
    public String name;
    public int imageResId; // Using a drawable resource for the demo

    public AdminPlace(String name, int imageResId) {
        this.name = name;
        this.imageResId = imageResId;
    }
}