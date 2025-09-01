package com.example.weekend;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

// CRITICAL: You MUST ensure these imports exist in the final file:
// import com.example.weekend.FavoritePlace;
// import com.example.weekend.FavoritesAdapter;
// import com.example.weekend.TripActivity;


public class FilteredTripsActivity extends AppCompatActivity {
    private TextView filteredTitle;
    private RecyclerView filteredRecyclerView;
    private ImageView backArrow;

    public static final String TRIP_TYPE_KEY = "trip_type";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_filtered_trips);

        filteredTitle = findViewById(R.id.filteredTitle);
        filteredRecyclerView = findViewById(R.id.filteredRecyclerView);
        backArrow = findViewById(R.id.backArrow);

        filteredRecyclerView.setLayoutManager(new LinearLayoutManager(this));

        // --- Back Button Navigation ---
        if (backArrow != null) {
            backArrow.setOnClickListener(v -> {
                // Navigate back to the main TripActivity page
                Intent intent = new Intent(FilteredTripsActivity.this, TripActivity.class);
                startActivity(intent);
                finish();
            });
        }

        // 1. Get the trip type passed from the previous activity
        String tripType = getIntent().getStringExtra(TripActivity.TRIP_TYPE_KEY);

        // 2. Set the title and load data
        if (tripType != null) {
            // NOTE: Assuming constants TYPE_FINISHED and TYPE_CANCELLED exist in TripActivity
            if (tripType.equals(TripActivity.TYPE_FINISHED)) {
                filteredTitle.setText("Finished Trips");
                loadFinishedTripData();
            } else if (tripType.equals(TripActivity.TYPE_CANCELLED)) {
                filteredTitle.setText("Cancelled Trips");
                loadCancelledTripData();
            }
        }
    }

    // --- Data Loading Methods (Must be correctly defined here) ---
    private void loadFinishedTripData() {
        List<FavoritePlace> finishedTrips = new ArrayList<>();
        // Example Finished Trips (Ensure drawables exist)
        finishedTrips.add(new FavoritePlace("Swiss Alps Retreat", "Completed", "Aug 2024", R.drawable.moutain));
        finishedTrips.add(new FavoritePlace("Tokyo City Break", "Completed", "Apr 2024", R.drawable.city));
        finishedTrips.add(new FavoritePlace("Bali Resort", "Completed", "Feb 2024", R.drawable.sunset));

        FavoritesAdapter adapter = new FavoritesAdapter(this, finishedTrips);
        filteredRecyclerView.setAdapter(adapter);
    }

    private void loadCancelledTripData() {
        List<FavoritePlace> cancelledTrips = new ArrayList<>();
        // Example Cancelled Trips
        cancelledTrips.add(new FavoritePlace("Grand Canyon Tour", "Cancelled", "May 2025", R.drawable.sunset));
        cancelledTrips.add(new FavoritePlace("New York Visit", "Cancelled", "Jul 2025", R.drawable.city));

        FavoritesAdapter adapter = new FavoritesAdapter(this, cancelledTrips);
        filteredRecyclerView.setAdapter(adapter);
    }
}