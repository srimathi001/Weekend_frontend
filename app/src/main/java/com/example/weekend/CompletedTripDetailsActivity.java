package com.example.weekend;

import android.os.Bundle;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.bumptech.glide.Glide;
import com.example.weekend.models.Trip;
import com.google.android.material.appbar.MaterialToolbar;

import java.util.Locale;

public class CompletedTripDetailsActivity extends AppCompatActivity {

    private Trip trip;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_completed_trip_details);

        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        trip = (Trip) getIntent().getSerializableExtra("TRIP_DATA");

        if (trip != null) {
            populateUI();
        } else {
            Toast.makeText(this, "Error: Trip data not found.", Toast.LENGTH_SHORT).show();
            finish();
        }

        Button viewGalleryButton = findViewById(R.id.view_gallery_button);
        viewGalleryButton.setOnClickListener(view -> {
            // TODO: Add your logic to start a GalleryActivity for this trip.
            Toast.makeText(this, "Opening gallery for " + trip.getTitle(), Toast.LENGTH_SHORT).show();
        });
    }

    private void populateUI() {
        ImageView tripImage = findViewById(R.id.trip_image_detail);
        TextView tripTitle = findViewById(R.id.trip_title_detail);
        TextView tripDates = findViewById(R.id.trip_dates_detail);
        TextView estimatedBudget = findViewById(R.id.estimated_budget_detail);

        tripTitle.setText(trip.getTitle());

        // --- UPDATED: Combine fromDate and toDate for display ---
        String dateRange = trip.getFromDate() + " - " + trip.getToDate();
        tripDates.setText(dateRange);

        Glide.with(this)
                .load(trip.getImageUrl())
                .placeholder(R.drawable.japan)
                .error(R.drawable.image_error)
                .into(tripImage);

        double total = trip.getTransportCost() + trip.getFoodCost() + trip.getHotelCost();
        estimatedBudget.setText(String.format(Locale.US, "₹%,.0f", total));
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}