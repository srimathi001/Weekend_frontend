package com.example.weekend;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;

public class UviewdetailsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_uviewdetails);

        // Find the interactive views
        ImageView backButton = findViewById(R.id.back_button);
        ImageView heartButton = findViewById(R.id.heart_button);
        Button estimateBudgetButton = findViewById(R.id.estimate_budget_button);

        // Set click listener for the back button to finish the activity
        backButton.setOnClickListener(v -> {
            onBackPressed(); // or finish();
        });

        // Set click listener for the heart/favorite button
        heartButton.setOnClickListener(v -> {
            // TODO: Add logic to handle favoriting this place
            // For example, change the icon and save the state
            heartButton.setImageResource(R.drawable.ic_favorite_filled);
        });

        // Set click listener for the estimate budget button
        estimateBudgetButton.setOnClickListener(v -> {
            // Navigate to the EstimateBudgetActivity
            Intent intent = new Intent(UviewdetailsActivity.this, EstimateBudgetActivity.class);
            startActivity(intent);
        });
    }
}