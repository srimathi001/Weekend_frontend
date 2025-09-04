package com.example.weekend;

import android.Manifest;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class HomeActivity extends AppCompatActivity {

    // Launcher to get the final media URI from our custom CameraActivity
    private final ActivityResultLauncher<Intent> cameraLauncher = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            result -> {
                if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                    String uriString = result.getData().getStringExtra("media_uri");
                    if (uriString != null) {
                        Uri mediaUri = Uri.parse(uriString);
                        showSaveDialog(mediaUri);
                    }
                }
            }
    );

    private BottomNavigationView bottomNavigationView;
    private ImageView settingsIcon;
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

        findViews();
        bottomNavigationView.setSelectedItemId(R.id.nav_home);

        ViewCompat.setOnApplyWindowInsetsListener(mainContentScrollView, (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        setupClickListeners();
    }

    private void findViews() {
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
    }

    private void setupClickListeners() {
        settingsIcon.setOnClickListener(v -> launchActivityWithLoading(UsettingsActivity.class));

        // This now launches our custom CameraActivity
        takePhotoLayout.setOnClickListener(v -> {
            Intent intent = new Intent(HomeActivity.this, CameraActivity.class);
            cameraLauncher.launch(intent);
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

        bottomNavigationView.setOnItemSelectedListener(item -> {
            int id = item.getItemId();
            if (id == R.id.nav_home) { return true; }
            Class<?> destinationActivity = null;
            if (id == R.id.nav_explore) destinationActivity = ExploreActivity.class;
            else if (id == R.id.nav_trip) destinationActivity = TripActivity.class;
            else if (id == R.id.nav_name) destinationActivity = ProfileActivity.class;
            if (destinationActivity != null) launchActivityWithLoading(destinationActivity);
            return true;
        });
    }

    // This method shows the dialog to save the media to an in-app folder
    private void showSaveDialog(Uri mediaUri) {
        SaveMediaDialogFragment dialog = SaveMediaDialogFragment.newInstance(mediaUri);
        dialog.show(getSupportFragmentManager(), "SaveMediaDialog");
    }

    private void launchActivityWithLoading(Class<?> activityClass) {
        loadingLayout.setVisibility(View.VISIBLE);
        Animation rotateAnimation = AnimationUtils.loadAnimation(this, R.anim.rotate_loading);
        loadingSpinner.startAnimation(rotateAnimation);
        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            loadingSpinner.clearAnimation();
            loadingLayout.setVisibility(View.GONE);
            Intent intent = new Intent(HomeActivity.this, activityClass);
            startActivity(intent);
            if (activityClass != DestinationDetailActivity.class && activityClass != UsettingsActivity.class) {
                overridePendingTransition(0, 0);
            }
        }, 500);
    }
}