package com.example.weekend;

import com.example.weekend.models.MemoryFolder;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class FolderManager {
    private static FolderManager instance;
    private List<MemoryFolder> allFolders;

    private FolderManager() {
        allFolders = new ArrayList<>();
        // The list starts empty. Folders are only added by the user.
    }

    public static synchronized FolderManager getInstance() {
        if (instance == null) {
            instance = new FolderManager();
        }
        return instance;
    }

    public List<MemoryFolder> getAllFolders() {
        return allFolders;
    }

    public List<MemoryFolder> getFavoriteFolders() {
        return allFolders.stream().filter(MemoryFolder::isFavorite).collect(Collectors.toList());
    }

    public void addFolder(String folderName) {
        boolean exists = allFolders.stream().anyMatch(folder -> folder.getName().equalsIgnoreCase(folderName));
        if (!exists) {
            allFolders.add(0, new MemoryFolder(folderName, 1, false));
        }
    }

    public void renameFolder(MemoryFolder folder, String newName) {
        folder.setName(newName);
    }

    public void deleteFolder(MemoryFolder folder) {
        allFolders.remove(folder);
    }

    public void toggleFavorite(MemoryFolder folder) {
        folder.setFavorite(!folder.isFavorite());
    }
}