package com.example.weekend.models;

public class User {
    // UPDATED: Added "public" to each field
    public String name;
    public String email;
    public String initials;
    public boolean isActive;

    public User(String name, String email, String initials, boolean isActive) {
        this.name = name;
        this.email = email;
        this.initials = initials;
        this.isActive = isActive;
    }
}