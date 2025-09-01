
package com.example.weekend;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.weekend.adapters.ExploreAdapter;
import com.example.weekend.models.ExploreDestination;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import java.util.ArrayList;
import java.util.List;

public class ExploreActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_explore);

        setupBottomNavigation();
        setupRecyclerView();
    }

    private void setupRecyclerView() {
        RecyclerView recyclerView = findViewById(R.id.recycler_view_explore);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // Create sample data matching the image
        List<ExploreDestination> destinations = new ArrayList<>();
        destinations.add(new ExploreDestination("Bali Beach Resort", "Bali, Indonesia", "28°C", "2h 30m", "Best in July", R.drawable.bali));
        // --- THIS IS THE CORRECTED LINE ---
        destinations.add(new ExploreDestination("Swiss Alps Adventure", "Switzerland", "18°C", "4h 15m", "Best in August", R.drawable.moutain)); // Fixed typo and added parenthesis
        destinations.add(new ExploreDestination("Tokyo City Break", "Tokyo, Japan", "22°C", "1h 45m", "Best in April", R.drawable.tokyo));

        ExploreAdapter adapter = new ExploreAdapter(this, destinations);
        recyclerView.setAdapter(adapter);
    }

    private void setupBottomNavigation() {
        BottomNavigationView bottomNavigationView = findViewById(R.id.bottom_navigation);
        bottomNavigationView.setSelectedItemId(R.id.nav_explore);

        bottomNavigationView.setOnItemSelectedListener(item -> {
            int itemId = item.getItemId();
            if (itemId == R.id.nav_explore) {
                return true;
            } else if (itemId == R.id.nav_home) {
                startActivity(new Intent(getApplicationContext(), HomeActivity.class));
                overridePendingTransition(0, 0);
                return true;
            } else if (itemId == R.id.nav_trip) {
                startActivity(new Intent(getApplicationContext(), TripActivity.class));
                overridePendingTransition(0, 0);
                return true;
            } else if (itemId == R.id.nav_name) {
                startActivity(new Intent(getApplicationContext(), ProfileActivity.class));
                overridePendingTransition(0, 0);
                return true;
            }
            return false;
        });
    }
}