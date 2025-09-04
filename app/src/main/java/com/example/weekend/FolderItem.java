package com.example.weekend;

public class FolderItem {
    private String name;
    private boolean isFavorite;

    public FolderItem(String name, boolean isFavorite) {
        this.name = name;
        this.isFavorite = isFavorite;
    }

    public String getName() {
        return name;
    }

    public boolean isFavorite() {
        return isFavorite;
    }
}