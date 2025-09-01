package com.example.weekend.models;

import java.io.Serializable;

public class Trip implements Serializable {
    private String title;
    private String date;
    private int imageResourceId;
    private String status;

    public Trip(String title, String date, int imageResourceId, String status) {
        this.title = title;
        this.date = date;
        this.imageResourceId = imageResourceId;
        this.status = status;
    }

    public String getTitle() { return title; }
    public String getDate() { return date; }
    public int getImageResourceId() { return imageResourceId; }
    public String getStatus() { return status; }
}
