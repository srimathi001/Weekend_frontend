package com.example.weekend;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.example.weekend.databinding.AviewtripsBinding;
import com.example.weekend.models.AdminTrip;

public class AviewtripsActivity extends AppCompatActivity {

    private AviewtripsBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = AviewtripsBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        setupToolbar();
        populateData();
    }

    private void setupToolbar() {
        binding.toolbarViewTrip.setNavigationOnClickListener(v -> onBackPressed());
    }

    private void populateData() {
        // Get the trip object passed from the adapter
        AdminTrip trip = (AdminTrip) getIntent().getSerializableExtra("TRIP_OBJECT");

        if (trip != null) {
            // Populate all the TextViews with the data from the trip object
            binding.tvTripName.setText(trip.getTripName());
            binding.tvUserName.setText("by " + trip.getUserName());

            // For a complete implementation, you would pass all these details.
            // For this frontend demo, we use the data we have and some sample data.
            binding.tvPassengers.setText("Passengers: " + trip.getTotalVisitors());
            binding.tvDays.setText("Days: 3"); // Example data
            binding.tvTransportType.setText("Transport: " + trip.getTransportType());
            binding.tvHotelType.setText("Hotel: Standard"); // Example data
            binding.tvFoodType.setText("Food: Standard (Veg)"); // Example data
            binding.tvMedical.setText("Medical Expenses: No"); // Example data

            binding.tvTransportCost.setText("$" + (trip.getCostSummary() > 0 ? "300" : "0")); // Example data
            binding.tvHotelCost.setText("$" + (trip.getCostSummary() > 0 ? "300" : "0")); // Example data
            binding.tvFoodCost.setText("$" + (trip.getCostSummary() > 0 ? "250" : "0")); // Example data
            binding.tvTotalCost.setText("$" + trip.getCostSummary());
        }
    }
}