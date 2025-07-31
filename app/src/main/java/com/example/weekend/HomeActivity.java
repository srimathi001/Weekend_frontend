package com.example.weekend;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.bottomnavigation.BottomNavigationView;

public class HomeActivity extends AppCompatActivity {

    BottomNavigationView bottomNavigationView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        bottomNavigationView = findViewById(R.id.bottom_navigation);
        bottomNavigationView.setSelectedItemId(R.id.nav_home); // highlight Home tab

        // Handle bottom nav clicks
        bottomNavigationView.setOnItemSelectedListener(new BottomNavigationView.OnItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                int id = item.getItemId();

                if (id == R.id.nav_home) {
                    return true; // already on this screen
                } else if (id == R.id.nav_gallery) {
                    startActivity(new Intent(HomeActivity.this, ExploreActivity.class));
                    overridePendingTransition(0, 0);
                    return true;
                } else if (id == R.id.nav_trip) {
                    startActivity(new Intent(HomeActivity.this, TripActivity.class));
                    overridePendingTransition(0, 0);
                    return true;
                } else if (id == R.id.nav_name) {
                    startActivity(new Intent(HomeActivity.this, ProfileActivity.class));
                    overridePendingTransition(0, 0);
                    return true;
                }
                return false;
            }
        });
    }
}
