package com.example.weekend; // Make sure this matches your package name

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class UsettingsActivity extends AppCompatActivity {

    private ImageView backArrow;
    private LinearLayout notificationsLayout, travelTipsLayout, savedTripsLayout, aboutLayout, contactLayout, termsLayout;
    private Button logoutButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.usettings);

        // Find views by their IDs
        backArrow = findViewById(R.id.backArrow);
        notificationsLayout = findViewById(R.id.notificationsLayout);
        travelTipsLayout = findViewById(R.id.travelTipsLayout);
        savedTripsLayout = findViewById(R.id.savedTripsLayout);
        aboutLayout = findViewById(R.id.aboutLayout);
        contactLayout = findViewById(R.id.contactLayout);
        termsLayout = findViewById(R.id.termsLayout);
        logoutButton = findViewById(R.id.logoutButton);

        // Set click listeners
        setupEventListeners();
    }

    private void setupEventListeners() {
        backArrow.setOnClickListener(v -> {
            onBackPressed();
        });

        notificationsLayout.setOnClickListener(v -> {
            Intent intent = new Intent(UsettingsActivity.this, UserNotificationActivity.class);
            startActivity(intent);
        });

        // UPDATED: Navigates to UtraveltripsActivity
        travelTipsLayout.setOnClickListener(v -> {
            Intent intent = new Intent(UsettingsActivity.this, UtraveltripsActivity.class);
            startActivity(intent);
        });

        // UPDATED: Navigates to SavedTripsActivity
        savedTripsLayout.setOnClickListener(v -> {
            Intent intent = new Intent(UsettingsActivity.this, SavedTripsActivity.class);
            startActivity(intent);
        });

        // UPDATED: Navigates to UaboutappActivity
        aboutLayout.setOnClickListener(v -> {
            Intent intent = new Intent(UsettingsActivity.this, UaboutappActivity.class);
            startActivity(intent);
        });

        // UPDATED: Navigates to UcontactActivity
        contactLayout.setOnClickListener(v -> {
            Intent intent = new Intent(UsettingsActivity.this, UcontactActivity.class);
            startActivity(intent);
        });

        // UPDATED: Navigates to UtermsActivity
        termsLayout.setOnClickListener(v -> {
            Intent intent = new Intent(UsettingsActivity.this, UtermsActivity.class);
            startActivity(intent);
        });

        logoutButton.setOnClickListener(v -> {
            Toast.makeText(UsettingsActivity.this, "Logout Clicked", Toast.LENGTH_SHORT).show();
        });
    }
}