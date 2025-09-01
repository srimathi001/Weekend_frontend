package com.example.weekend;

import android.os.Bundle;
import android.view.View;
import android.widget.SearchView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.example.weekend.adapters.AdminTripAdapter;
import com.example.weekend.databinding.ActivityManageTripsBinding;
import com.example.weekend.models.AdminTrip;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class ManageTripsActivity extends AppCompatActivity {

    private ActivityManageTripsBinding binding;
    private AdminTripAdapter adapter;
    private List<AdminTrip> fullTripList; // To hold the original list

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityManageTripsBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        setupToolbar();
        setupRecyclerView();
        setupSearch(); // Call the new search setup method
    }

    private void setupToolbar() {
        binding.toolbarManageTrips.setNavigationOnClickListener(v -> onBackPressed());
    }

    private void setupRecyclerView() {
        fullTripList = new ArrayList<>();
        // Add sample data
        fullTripList.add(new AdminTrip("Tokyo City Break", "Suriya S", "Tokyo, Japan", "July 20-22, 2025", AdminTrip.Status.UPCOMING, 0, null, 0, null, null));
        fullTripList.add(new AdminTrip("Paris Weekend", "Alex M", "Paris, France", "June 15-17, 2025", AdminTrip.Status.COMPLETED, 3, "Train", 850, null, null));
        fullTripList.add(new AdminTrip("Bali Adventure", "Emma W", "Bali, Indonesia", "May 5-10, 2025", AdminTrip.Status.CANCELLED, 0, null, 0, "User", "Personal schedule change"));

        adapter = new AdminTripAdapter(this, new ArrayList<>(fullTripList)); // Pass a copy
        binding.recyclerViewTrips.setLayoutManager(new LinearLayoutManager(this));
        binding.recyclerViewTrips.setAdapter(adapter);
    }

    // --- UPDATED: New method for search logic ---
    private void setupSearch() {
        binding.searchViewTrips.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                return false;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                filter(newText);
                return true;
            }
        });
    }

    // --- UPDATED: New method with the filtering logic ---
    private void filter(String text) {
        List<AdminTrip> filteredList = new ArrayList<>();
        for (AdminTrip item : fullTripList) {
            // Check if trip name, user name, or location contains the search text
            if (item.getTripName().toLowerCase(Locale.ROOT).contains(text.toLowerCase(Locale.ROOT)) ||
                    item.getUserName().toLowerCase(Locale.ROOT).contains(text.toLowerCase(Locale.ROOT)) ||
                    item.getLocation().toLowerCase(Locale.ROOT).contains(text.toLowerCase(Locale.ROOT))) {
                filteredList.add(item);
            }
        }

        if (filteredList.isEmpty()) {
            binding.recyclerViewTrips.setVisibility(View.GONE);
            binding.tvNotFoundTrips.setVisibility(View.VISIBLE);
        } else {
            binding.recyclerViewTrips.setVisibility(View.VISIBLE);
            binding.tvNotFoundTrips.setVisibility(View.GONE);
        }

        adapter.filterList(filteredList);
    }
}