package com.example.weekend;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar; // Import Toolbar
import androidx.viewpager2.widget.ViewPager2;
import com.example.weekend.adapters.TripPagerAdapter;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

public class TripActivity extends AppCompatActivity {

    // Keys used to pass data between activities
    public static final String TRIP_TYPE_KEY = "TRIP_TYPE";
    public static final String TYPE_FUTURE = "FUTURE";
    public static final String TYPE_CANCELLED = "CANCELLED";
    public static final String TYPE_FINISHED = "FINISHED";


    private LinearLayout loadingLayout;
    private ImageView loadingSpinner;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_trip);

        initializeViews();
        setupToolbar(); // New method to setup the toolbar
        setupViewPagerWithTabs();
        setupBottomNavigation();
    }

    private void initializeViews() {
        loadingLayout = findViewById(R.id.loadingLayout);
        loadingSpinner = findViewById(R.id.loading_spinner);
    }

    // New method to find and set the Toolbar as the ActionBar
    private void setupToolbar() {
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        // Optional: Remove the default title if you want to use a custom one
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayShowTitleEnabled(true); // Ensure title is shown
        }
    }

    private void setupViewPagerWithTabs() {
        ViewPager2 viewPager = findViewById(R.id.view_pager);
        TabLayout tabLayout = findViewById(R.id.tab_layout);

        TripPagerAdapter adapter = new TripPagerAdapter(this);
        viewPager.setAdapter(adapter);

        // Link the TabLayout and ViewPager2
        new TabLayoutMediator(tabLayout, viewPager, (tab, position) -> {
            switch (position) {
                case 0:
                    tab.setText("Future");
                    break;
                case 1:
                    tab.setText("Cancelled");
                    break;
                case 2:
                    tab.setText("Finished");
                    break;
            }
        }).attach();
    }

    private void setupBottomNavigation() {
        BottomNavigationView bottomNavigationView = findViewById(R.id.bottom_navigation);
        bottomNavigationView.setSelectedItemId(R.id.nav_trip);

        bottomNavigationView.setOnItemSelectedListener(item -> {
            int itemId = item.getItemId();
            if (itemId == R.id.nav_trip) {
                return true; // Do nothing, we are already on this screen
            }
            // Navigate with loading animation for a consistent user experience
            navigateToActivity(itemId);
            return true;
        });
    }

    private void navigateToActivity(int itemId) {
        showLoading();
        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            Intent intent = null;
            if (itemId == R.id.nav_home) {
                intent = new Intent(this, HomeActivity.class);
            } else if (itemId == R.id.nav_explore) {
                intent = new Intent(this, ExploreActivity.class);
            } else if (itemId == R.id.nav_name) {
                intent = new Intent(this, ProfileActivity.class);
            }

            if (intent != null) {
                startActivity(intent);
                overridePendingTransition(0, 0); // No screen transition animation
            }
            hideLoading();
        }, 500); // 0.5 second delay to show loading animation
    }

    private void showLoading() {
        loadingLayout.setVisibility(View.VISIBLE);
        Animation rotate = AnimationUtils.loadAnimation(this, R.anim.rotate_loading);
        loadingSpinner.startAnimation(rotate);
    }

    private void hideLoading() {
        loadingSpinner.clearAnimation();
        loadingLayout.setVisibility(View.GONE);
    }
}