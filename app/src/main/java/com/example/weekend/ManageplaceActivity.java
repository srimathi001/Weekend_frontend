package com.example.weekend;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.SearchView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.example.weekend.adapters.ManagePlaceAdapter;
import com.example.weekend.databinding.ActivityManagePlaceBinding;
import com.example.weekend.models.AdminPlace;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class ManageplaceActivity extends AppCompatActivity {

    private ActivityManagePlaceBinding binding;
    private ManagePlaceAdapter adapter;
    private List<AdminPlace> placeList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityManagePlaceBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // --- UPDATED: Fix for scrollable area ---
        // This listener ensures the last item in your list is never hidden by the navigation bar.
        ViewCompat.setOnApplyWindowInsetsListener(binding.main, (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            // Apply padding to the root for top and sides
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, 0);
            // Apply padding ONLY to the bottom of the RecyclerView
            binding.recyclerViewPlaces.setPadding(0, 0, 0, systemBars.bottom);
            return insets;
        });

        setupRecyclerView();
        setupBottomNavigation();
        setupSearch();
    }

    private void setupRecyclerView() {
        placeList = new ArrayList<>();
        placeList.add(new AdminPlace("Goa, India", R.drawable.goa_beach));
        placeList.add(new AdminPlace("Paris, France", R.drawable.france));
        placeList.add(new AdminPlace("Kyoto, Japan", R.drawable.japan));

        adapter = new ManagePlaceAdapter(this, new ArrayList<>(placeList));
        binding.recyclerViewPlaces.setLayoutManager(new LinearLayoutManager(this));
        binding.recyclerViewPlaces.setAdapter(adapter);
    }

    private void setupSearch() {
        binding.searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) { return false; }

            @Override
            public boolean onQueryTextChange(String newText) {
                filter(newText);
                return true;
            }
        });
    }

    private void filter(String text) {
        List<AdminPlace> filteredList = new ArrayList<>();
        for (AdminPlace item : placeList) {
            if (item.name.toLowerCase(Locale.ROOT).contains(text.toLowerCase(Locale.ROOT))) {
                filteredList.add(item);
            }
        }

        if (filteredList.isEmpty()) {
            binding.recyclerViewPlaces.setVisibility(View.GONE);
            binding.tvNotFound.setVisibility(View.VISIBLE);
        } else {
            binding.recyclerViewPlaces.setVisibility(View.VISIBLE);
            binding.tvNotFound.setVisibility(View.GONE);
            adapter.filterList(filteredList);
        }
    }

    // --- UPDATED: Full bottom navigation logic ---
    private void setupBottomNavigation() {
        binding.bottomNavigation.setSelectedItemId(R.id.nav_manage_place);
        binding.bottomNavigation.setOnItemSelectedListener(item -> {
            int id = item.getItemId();
            if (id == R.id.nav_admin_dashboard) {
                startActivity(new Intent(getApplicationContext(), AdminhomeActivity.class));
                overridePendingTransition(0, 0);
                finish();
                return true;
            } else if (id == R.id.nav_add_place) {
                startActivity(new Intent(getApplicationContext(), AddplaceActivity.class));
                overridePendingTransition(0, 0);
                finish();
                return true;
            } else if (id == R.id.nav_manage_place) {
                // Already on this page
                return true;
            } else if (id == R.id.nav_profile) {
                startActivity(new Intent(getApplicationContext(), AdminprofileActivity.class));
                overridePendingTransition(0, 0);
                finish();
                return true;
            }
            return false;
        });
    }
}