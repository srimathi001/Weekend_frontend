package com.example.weekend;

import android.os.Bundle;
import android.view.MenuItem;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.weekend.adapters.TripListAdapter;
import com.example.weekend.models.Trip;
import com.google.android.material.appbar.MaterialToolbar;

import java.util.ArrayList;

public class FilteredTripsActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private TripListAdapter adapter;
    private ArrayList<Trip> tripList;
    private MaterialToolbar toolbar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_filtered_trips);

        // --- 1. Setup Toolbar ---
        toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        // --- 2. Setup RecyclerView ---
        recyclerView = findViewById(R.id.filtered_trips_recycler_view);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        tripList = new ArrayList<>();
        adapter = new TripListAdapter(this, tripList);
        recyclerView.setAdapter(adapter);

        // --- 3. Get Trip Type from Intent and Load Data ---
        String tripType = getIntent().getStringExtra(TripActivity.TRIP_TYPE_KEY);

        if (tripType != null) {
            if (tripType.equals(TripActivity.TYPE_FINISHED)) {
                getSupportActionBar().setTitle("Finished Trips");
                loadFinishedTripData();
            } else if (tripType.equals(TripActivity.TYPE_CANCELLED)) {
                getSupportActionBar().setTitle("Cancelled Trips");
                loadCancelledTripData();
            }
        } else {
            Toast.makeText(this, "Could not determine trip type.", Toast.LENGTH_SHORT).show();
            finish();
        }
    }

    // --- Data Loading Methods (Replace with your actual database calls) ---

    private void loadFinishedTripData() {
        // TODO: Load your actual FINISHED trips from your database here
        Trip finishedTrip = new Trip();
        finishedTrip.setTitle("Weekend in the Mountains");
        finishedTrip.setFromDate("Feb 10, 2025");
        finishedTrip.setToDate("Feb 12, 2025");
        finishedTrip.setStatus("COMPLETED");
        finishedTrip.setImageUrl("https://images.unsplash.com/photo-1551632811-561732d1e306");
        tripList.add(finishedTrip);
        adapter.notifyDataSetChanged();
    }

    private void loadCancelledTripData() {
        // TODO: Load your actual CANCELLED trips from your database here
        Trip cancelledTrip = new Trip();
        cancelledTrip.setTitle("New York Conference");
        cancelledTrip.setFromDate("Aug 05, 2025");
        cancelledTrip.setToDate("Aug 08, 2025");
        cancelledTrip.setStatus("CANCELLED");
        cancelledTrip.setImageUrl("https://images.unsplash.com/photo-1496442226666-8d4d0e62e6e9");
        tripList.add(cancelledTrip);
        adapter.notifyDataSetChanged();
    }

    // Handle the back button on the toolbar
    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}