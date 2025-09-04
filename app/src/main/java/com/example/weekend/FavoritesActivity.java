package com.example.weekend;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.weekend.adapters.FavoritesAdapter;
import com.example.weekend.models.FavoritePlace;
import java.util.ArrayList;
import java.util.List;

public class FavoritesActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_favorites);

        // Setup Toolbar
        Toolbar toolbar = findViewById(R.id.toolbar_favorites);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }
        toolbar.setNavigationOnClickListener(v -> onBackPressed());

        // Setup RecyclerView
        RecyclerView recyclerView = findViewById(R.id.recycler_view_favorites);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // --- THIS IS THE UPDATED DATA SECTION ---
        // Create the list of favorite places with your specific images
        List<FavoritePlace> favoritePlaces = new ArrayList<>();
        favoritePlaces.add(new FavoritePlace("Trip to Japan", "Cultural Exploration", "8,120 km away", R.drawable.japan));
        favoritePlaces.add(new FavoritePlace("Swiss Alps Getaway", "Mountain Retreat", "6,800 km away", R.drawable.swiz));
        favoritePlaces.add(new FavoritePlace("Parisian Holiday", "City of Lights", "7,350 km away", R.drawable.paris));
        favoritePlaces.add(new FavoritePlace("Goa Beach Fun", "Coastal Paradise", "550 km away", R.drawable.goa));
        favoritePlaces.add(new FavoritePlace("Tour de France", "European Adventure", "7,400 km away", R.drawable.france));


        // Set the adapter to display the list
        FavoritesAdapter adapter = new FavoritesAdapter(this, favoritePlaces);
        recyclerView.setAdapter(adapter);
    }
}