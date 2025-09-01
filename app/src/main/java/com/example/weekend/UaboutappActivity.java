package com.example.weekend; // Make sure this matches your package name

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

public class UaboutappActivity extends AppCompatActivity {

    private Toolbar toolbar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_uaboutapp); // Make sure your layout file is named activity_uaboutapp.xml

        // Initialize the toolbar from the layout
        toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        // --- THIS IS THE LOGIC FOR THE BACK BUTTON ---
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setDisplayShowHomeEnabled(true);
        }

        toolbar.setNavigationOnClickListener(v -> {
            // This will take the user back to the previous screen (UsettingsActivity)
            onBackPressed();
        });
        // ---------------------------------------------
    }
}