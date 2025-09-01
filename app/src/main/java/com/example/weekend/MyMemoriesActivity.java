package com.example.weekend;

import android.app.AlertDialog;
import android.os.Bundle;
import android.os.Environment;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class MyMemoriesActivity extends AppCompatActivity {
    private RecyclerView foldersRecyclerView;
    private FolderAdapter adapter;
    private FloatingActionButton createFolderFab;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_my_memories);
        foldersRecyclerView = findViewById(R.id.foldersRecyclerView);
        createFolderFab = findViewById(R.id.createFolderFab);
        loadFolders();
        createFolderFab.setOnClickListener(v -> showCreateFolderDialog());
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadFolders();
    }

    private void loadFolders() {
        // Unify folder loading to a single location
        File appDir = getExternalFilesDir(Environment.DIRECTORY_PICTURES);
        List<String> folderNames = new ArrayList<>();
        if (appDir != null && appDir.exists()) {
            File[] folders = appDir.listFiles(File::isDirectory);
            if (folders != null) {
                for (File folder : folders) {
                    folderNames.add(folder.getName());
                }
            }
        }
        adapter = new FolderAdapter(this, folderNames);
        foldersRecyclerView.setAdapter(adapter);
    }

    private void showCreateFolderDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Create New Folder");
        final EditText input = new EditText(this);
        input.setHint("Enter folder name");
        builder.setView(input);
        builder.setPositiveButton("Create", (dialog, which) -> {
            String newFolderName = input.getText().toString().trim();
            if (!newFolderName.isEmpty()) createNewFolder(newFolderName);
            else Toast.makeText(this, "Folder name cannot be empty.", Toast.LENGTH_SHORT).show();
        });
        builder.setNegativeButton("Cancel", (dialog, which) -> dialog.cancel());
        builder.show();
    }

    private void createNewFolder(String folderName) {
        File appPicturesDir = getExternalFilesDir(Environment.DIRECTORY_PICTURES);
        if (appPicturesDir == null) {
            Toast.makeText(this, "Storage not available.", Toast.LENGTH_SHORT).show();
            return;
        }
        File newFolder = new File(appPicturesDir, folderName);
        if (!newFolder.exists()) {
            if (newFolder.mkdirs()) {
                Toast.makeText(this, "Folder '" + folderName + "' created.", Toast.LENGTH_SHORT).show();
                loadFolders();
            } else {
                Toast.makeText(this, "Failed to create folder.", Toast.LENGTH_SHORT).show();
            }
        } else {
            Toast.makeText(this, "Folder '" + folderName + "' already exists.", Toast.LENGTH_SHORT).show();
        }
    }
}