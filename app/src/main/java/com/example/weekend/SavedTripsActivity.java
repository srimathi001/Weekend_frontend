package com.example.weekend;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.activity.EdgeToEdge;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class SavedTripsActivity extends AppCompatActivity {

    private Toolbar toolbar;
    // NEW: Declare the Buttons and ImageViews from the cards
    private Button btnViewDetails1, btnViewDetails2;
    private ImageView heartIcon1, heartIcon2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_saved_trips);

        toolbar = findViewById(R.id.toolbar);
        // NEW: Find the new views by their IDs
        btnViewDetails1 = findViewById(R.id.btnViewDetails1);
        btnViewDetails2 = findViewById(R.id.btnViewDetails2);
        heartIcon1 = findViewById(R.id.heartIcon1);
        heartIcon2 = findViewById(R.id.heartIcon2);

        setupToolbar();
        // NEW: Call the method to set up click listeners
        setupClickListeners();

        // Your existing code remains untouched
        EdgeToEdge.enable(this);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    private void setupToolbar() {
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setDisplayShowHomeEnabled(true);
        }
        toolbar.setNavigationOnClickListener(v -> onBackPressed());
    }

    // NEW: This entire method sets up the click listeners for the cards
    private void setupClickListeners() {
        // Listener for the first "View Details" button
        btnViewDetails1.setOnClickListener(v -> {
            Intent intent = new Intent(SavedTripsActivity.this, UviewdetailsActivity.class);
            startActivity(intent);
        });

        // Listener for the second "View Details" button
        btnViewDetails2.setOnClickListener(v -> {
            // This would also go to the TripDetailActivity, likely with different data
            Intent intent = new Intent(SavedTripsActivity.this, UviewdetailsActivity.class);
            startActivity(intent);
        });

        // Listeners for the heart icons
        heartIcon1.setOnClickListener(v -> {
            Toast.makeText(this, "Toggled favorite for Trip 1", Toast.LENGTH_SHORT).show();
        });

        heartIcon2.setOnClickListener(v -> {
            Toast.makeText(this, "Toggled favorite for Trip 2", Toast.LENGTH_SHORT).show();
        });
    }
}