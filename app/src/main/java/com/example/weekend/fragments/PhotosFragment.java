package com.example.weekend.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.weekend.MediaAdapter; // We will create this next
import com.example.weekend.R;

import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class PhotosFragment extends Fragment {
    private String folderName;

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            folderName = getArguments().getString("folder_name");
        }
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_media_grid, container, false);

        RecyclerView recyclerView = view.findViewById(R.id.media_recycler_view);
        recyclerView.setLayoutManager(new GridLayoutManager(getContext(), 3)); // 3 columns grid

        List<File> photoFiles = getPhotoFiles();
        MediaAdapter adapter = new MediaAdapter(getContext(), photoFiles);
        recyclerView.setAdapter(adapter);

        return view;
    }

    private List<File> getPhotoFiles() {
        List<File> files = new ArrayList<>();
        File folder = new File(getContext().getExternalFilesDir(null), "MyMemories/" + folderName);
        if (folder.exists() && folder.isDirectory()) {
            File[] allFiles = folder.listFiles();
            if (allFiles != null) {
                for (File file : allFiles) {
                    String name = file.getName().toLowerCase();
                    // Simple filter for image files
                    if (name.endsWith(".jpg") || name.endsWith(".png") || name.endsWith(".jpeg")) {
                        files.add(file);
                    }
                }
            }
        }
        return files;
    }
}