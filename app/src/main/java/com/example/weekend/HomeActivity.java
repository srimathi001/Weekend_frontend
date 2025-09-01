package com.example.weekend;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.MenuItem;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import android.Manifest;
import android.content.pm.PackageManager;

public class HomeActivity extends AppCompatActivity {

    private static final int CAMERA_AND_AUDIO_PERMISSION_REQUEST_CODE = 100;
    private final String[] REQUIRED_PERMISSIONS = {Manifest.permission.CAMERA, Manifest.permission.RECORD_AUDIO};

    BottomNavigationView bottomNavigationView;
    ImageView settingsIcon;
    private LinearLayout loadingLayout;
    private ImageView loadingSpinner;
    private ScrollView mainContentScrollView;
    private LinearLayout takePhotoLayout;
    private LinearLayout myGalleryLayout;
    private LinearLayout favoritesLayout;
    private Button exploreNowButton;
    private LinearLayout baliCard;
    private LinearLayout veniceCard;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        // --- 1. Find Views ---
        bottomNavigationView = findViewById(R.id.bottom_navigation);
        settingsIcon = findViewById(R.id.settingsIcon);
        loadingLayout = findViewById(R.id.loadingLayout);
        loadingSpinner = findViewById(R.id.loading_spinner);
        mainContentScrollView = findViewById(R.id.main_content_scroll_view);
        takePhotoLayout = findViewById(R.id.takePhotoLayout);
        myGalleryLayout = findViewById(R.id.myGalleryLayout);
        favoritesLayout = findViewById(R.id.favoritesLayout);
        exploreNowButton = findViewById(R.id.exploreNowButton);
        baliCard = findViewById(R.id.baliCard);
        veniceCard = findViewById(R.id.veniceCard);

        bottomNavigationView.setSelectedItemId(R.id.nav_home);

        // --- 2. Apply Insets ---
        ViewCompat.setOnApplyWindowInsetsListener(mainContentScrollView, (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // --- 3. Set Click Listeners ---
        settingsIcon.setOnClickListener(v -> launchActivityWithLoading(UsettingsActivity.class));
        takePhotoLayout.setOnClickListener(v -> {
            if (allPermissionsGranted()) {
                launchActivityWithLoading(CameraActivity.class);
            } else {
                ActivityCompat.requestPermissions(this, REQUIRED_PERMISSIONS, CAMERA_AND_AUDIO_PERMISSION_REQUEST_CODE);
            }
        });
        myGalleryLayout.setOnClickListener(v -> launchActivityWithLoading(MyMemoriesActivity.class));
        favoritesLayout.setOnClickListener(v -> launchActivityWithLoading(FavoritesActivity.class));
        if (exploreNowButton != null) {
            exploreNowButton.setOnClickListener(v -> launchActivityWithLoading(DestinationDetailActivity.class));
        }
        if (baliCard != null) {
            baliCard.setOnClickListener(v -> launchActivityWithLoading(DestinationDetailActivity.class));
        }
        if (veniceCard != null) {
            veniceCard.setOnClickListener(v -> launchActivityWithLoading(DestinationDetailActivity.class));
        }

        // --- 4. Bottom Navigation Listener ---
        bottomNavigationView.setOnItemSelectedListener(item -> {
            int id = item.getItemId();
            if (id == R.id.nav_home) {
                return true; // Already on the home screen
            }

            // Determine which activity to launch
            Class<?> destinationActivity = null;
            if (id == R.id.nav_explore) {
                destinationActivity = ExploreActivity.class;
            } else if (id == R.id.nav_trip) {
                destinationActivity = TripActivity.class;
            } else if (id == R.id.nav_name) {
                destinationActivity = ProfileActivity.class; // This handles the profile button
            }

            if (destinationActivity != null) {
                launchActivityWithLoading(destinationActivity);
            }
            return true;
        });
    }

    // --- HELPER METHODS ---
    private void launchActivityWithLoading(Class<?> activityClass) {
        loadingLayout.setVisibility(View.VISIBLE);
        Animation rotateAnimation = AnimationUtils.loadAnimation(this, R.anim.rotate_loading);
        loadingSpinner.startAnimation(rotateAnimation);

        new Handler().postDelayed(() -> {
            loadingSpinner.clearAnimation();
            loadingLayout.setVisibility(View.GONE);
            Intent intent = new Intent(HomeActivity.this, activityClass);
            startActivity(intent);
            if (activityClass != DestinationDetailActivity.class && activityClass != UsettingsActivity.class) {
                overridePendingTransition(0, 0);
            }
        }, 500);
    }

    private boolean allPermissionsGranted() {
        for (String permission : REQUIRED_PERMISSIONS) {
            if (ContextCompat.checkSelfPermission(this, permission) != PackageManager.PERMISSION_GRANTED) {
                return false;
            }
        }
        return true;
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == CAMERA_AND_AUDIO_PERMISSION_REQUEST_CODE) {
            if (allPermissionsGranted()) {
                launchActivityWithLoading(CameraActivity.class);
            } else {
                Toast.makeText(this, "Camera and audio permissions are required.", Toast.LENGTH_SHORT).show();
            }
        }
    }
}