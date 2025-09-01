package com.example.weekend;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

public class FavoritesActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_favorites);

        // Setup the toolbar and back navigation
        Toolbar toolbar = findViewById(R.id.toolbar_favorites);
        setSupportActionBar(toolbar);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setDisplayShowTitleEnabled(true); // Ensure title is shown
        }

        // Handle the toolbar's back arrow click
        toolbar.setNavigationOnClickListener(v -> {
            // Simply finish the activity to go back to the previous screen
            finish();
        });

        // The logic for RecyclerView, Adapter, and the data list has been removed
        // as the page is now static and empty.
    }

    // It's still good practice to handle the system back button
    @Override
    public void onBackPressed() {
        super.onBackPressed();
        // No need for an intent, finish() will close this activity
    }
}