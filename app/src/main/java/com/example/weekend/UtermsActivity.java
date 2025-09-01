package com.example.weekend; // Make sure this matches your package name

import android.os.Bundle;
import android.widget.Button; // NEW: Import Button
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

public class UtermsActivity extends AppCompatActivity {

    private Toolbar toolbar;
    private Button buttonAccept; // NEW: Declare the Button variable

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_uterms);

        // Initialize the views
        toolbar = findViewById(R.id.toolbar);
        buttonAccept = findViewById(R.id.buttonAccept); // NEW: Find the button by its ID
        setSupportActionBar(toolbar);

        // Enable the back arrow
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setDisplayShowHomeEnabled(true);
        }

        // Handle the back arrow click
        toolbar.setNavigationOnClickListener(v -> {
            onBackPressed(); // This acts like the device's back button
        });

        // NEW: Handle the "Accept & Continue" button click
        buttonAccept.setOnClickListener(v -> {
            onBackPressed(); // Closes this page and returns to the previous one
        });
    }
}