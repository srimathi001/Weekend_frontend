package com.example.weekend;

import android.content.Intent;
import android.os.Bundle;
import android.os.Environment;
import android.widget.ImageView; // Added for back button
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager; // Changed to GridLayoutManager for a gallery view
import androidx.recyclerview.widget.RecyclerView;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class FolderContentActivity extends AppCompatActivity {
    private RecyclerView mediaRecyclerView;
    private ImageAdapter adapter;
    private TextView folderContentTitle;
    private ImageView backArrow; // Added back button variable

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_folder_content);

        // --- Find Views ---
        mediaRecyclerView = findViewById(R.id.mediaRecyclerView);
        folderContentTitle = findViewById(R.id.folderContentTitle);
        backArrow = findViewById(R.id.backArrow); // Find the back button (assuming XML has this ID)

        // --- Setup RecyclerView ---
        // FIX: Set a LayoutManager before setting the adapter
        mediaRecyclerView.setLayoutManager(new GridLayoutManager(this, 3));

        String folderName = getIntent().getStringExtra("folderName");
        if (folderName == null || folderName.isEmpty()) {
            Toast.makeText(this, "Folder not specified.", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        folderContentTitle.setText(folderName);
        loadMediaFromFolder(folderName);

        // --- Back Button Logic ---
        if (backArrow != null) {
            backArrow.setOnClickListener(v -> finish());
        }
    }

    private void loadMediaFromFolder(String folderName) {
        File appDir = getExternalFilesDir(Environment.DIRECTORY_PICTURES);
        List<String> mediaPaths = new ArrayList<>();
        if (appDir != null && appDir.exists()) {
            File targetFolder = new File(appDir, folderName);
            if (targetFolder.exists() && targetFolder.isDirectory()) {
                File[] files = targetFolder.listFiles();
                if (files != null) {
                    for (File file : files) {
                        if (file.isFile() && (file.getName().endsWith(".jpg") || file.getName().endsWith(".mp4"))) {
                            mediaPaths.add(file.getAbsolutePath());
                        }
                    }
                }
            }
        }

        adapter = new ImageAdapter(this, mediaPaths);
        mediaRecyclerView.setAdapter(adapter);

        if (mediaPaths.isEmpty()) {
            Toast.makeText(this, "No media found in this folder.", Toast.LENGTH_SHORT).show();
        }
    }
}