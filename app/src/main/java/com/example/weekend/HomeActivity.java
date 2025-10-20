package com.example.weekend;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;

import com.example.weekend.adapters.ImageSliderAdapter;
import com.example.weekend.adapters.PopularPlacesAdapter;
import com.example.weekend.models.HomeDataResponse;
import com.example.weekend.models.Place;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.button.MaterialButton;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class HomeActivity extends AppCompatActivity implements PopularPlacesAdapter.OnPlaceClickListener, FilterBottomSheetFragment.OnFiltersAppliedListener {

    private static final String TAG = "HomeActivity";

    // --- UI VIEWS ---
    private BottomNavigationView bottomNavigationView;
    private ImageView settingsIcon;
    private View photoLoadingLayout;
    private ImageView photoLoadingSpinner;
    private LinearLayout takePhotoLayout, myGalleryLayout, favoritesLayout;
    private Button exploreNowButton;
    private MaterialButton filterButton;
    private TextView greetingText, recommendedPlaceName, recommendedPlaceDetails, recommendedPlaceDescription, popularThisMonthTitle;
    private ViewPager2 recommendedPlaceImagePager;
    private RecyclerView popularPlacesRecyclerView;
    private View recommendedPlaceCard;

    // --- DATA & ADAPTERS ---
    private Place recommendedPlace;
    private PopularPlacesAdapter popularPlacesAdapter;
    private List<Place> popularPlacesList = new ArrayList<>();

    // --- LOCATION & PERMISSIONS ---
    private FusedLocationProviderClient fusedLocationClient;
    private final ActivityResultLauncher<String> requestPermissionLauncher =
            registerForActivityResult(new ActivityResultContracts.RequestPermission(), isGranted -> {
                if (isGranted) {
                    fetchNearbyPlaces();
                } else {
                    Toast.makeText(this, "Location permission is required to find nearby places.", Toast.LENGTH_LONG).show();
                }
            });

    private final ActivityResultLauncher<Intent> cameraLauncher = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            result -> {
                if (result.getResultCode() == RESULT_OK) {
                    Toast.makeText(this, "Media saved to gallery!", Toast.LENGTH_SHORT).show();
                } else {
                    Log.d(TAG, "Media capture was cancelled by user.");
                }
            }
    );

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        fusedLocationClient = LocationServices.getFusedLocationProviderClient(this);

        findViews();
        bottomNavigationView.setSelectedItemId(R.id.nav_home);

        setupClickListeners();
        setupPopularPlacesRecyclerView();

        fetchHomeData("current_month", null, null, null);
    }

    private void setupClickListeners() {
        settingsIcon.setOnClickListener(v -> launchActivity(UsettingsActivity.class));
        takePhotoLayout.setOnClickListener(v -> {
            showLoading(true);
            new Handler(Looper.getMainLooper()).postDelayed(() -> {
                Intent intent = new Intent(HomeActivity.this, CameraActivity.class);
                cameraLauncher.launch(intent);
            }, 200);
        });
        myGalleryLayout.setOnClickListener(v -> launchActivity(MyMemoriesActivity.class));

        // --- START: UPDATED PART ---
        // This now launches the renamed SavedTripsActivity
        favoritesLayout.setOnClickListener(v -> launchActivity(SavedTripsActivity.class));
        // --- END: UPDATED PART ---

        filterButton.setOnClickListener(v -> {
            FilterBottomSheetFragment filterSheet = new FilterBottomSheetFragment();
            filterSheet.show(getSupportFragmentManager(), filterSheet.getTag());
        });

        if (exploreNowButton != null) {
            exploreNowButton.setOnClickListener(v -> {
                if (recommendedPlace != null) {
                    onPlaceClick(recommendedPlace);
                } else {
                    Toast.makeText(HomeActivity.this, "Place details not available yet.", Toast.LENGTH_SHORT).show();
                }
            });
        }

        bottomNavigationView.setOnItemSelectedListener(item -> {
            int id = item.getItemId();
            if (id == R.id.nav_home) return true;
            Class<?> destinationActivity = null;
            if (id == R.id.nav_explore) destinationActivity = ExploreActivity.class;
            else if (id == R.id.nav_trip) destinationActivity = TripActivity.class;
            else if (id == R.id.nav_name) destinationActivity = ProfileActivity.class;
            if (destinationActivity != null) launchActivity(destinationActivity);
            return false;
        });
    }

    // --- NO CHANGES to other methods ---
    // The rest of your HomeActivity.java code remains the same.
    private void findViews() {
        bottomNavigationView = findViewById(R.id.bottom_navigation);
        settingsIcon = findViewById(R.id.settingsIcon);
        photoLoadingLayout = findViewById(R.id.loadingLayout);
        photoLoadingSpinner = findViewById(R.id.loading_spinner);
        takePhotoLayout = findViewById(R.id.takePhotoLayout);
        myGalleryLayout = findViewById(R.id.myGalleryLayout);
        favoritesLayout = findViewById(R.id.favoritesLayout);
        exploreNowButton = findViewById(R.id.exploreNowButton);
        greetingText = findViewById(R.id.greetingText);
        recommendedPlaceCard = findViewById(R.id.recommended_place_card);
        recommendedPlaceImagePager = findViewById(R.id.recommendedPlaceImagePager);
        recommendedPlaceName = findViewById(R.id.recommendedPlaceName);
        recommendedPlaceDetails = findViewById(R.id.recommendedPlaceDetails);
        recommendedPlaceDescription = findViewById(R.id.recommendedPlaceDescription);
        popularPlacesRecyclerView = findViewById(R.id.popular_places_recycler_view);
        popularThisMonthTitle = findViewById(R.id.popular_this_month_title);
        filterButton = findViewById(R.id.filter_button);
    }

    private void fetchHomeData(String filterType, String month, Double userLat, Double userLng) {
        showLoading(true);
        ApiService apiService = RetrofitClient.getClient(this).create(ApiService.class);
        Call<HomeDataResponse> call = apiService.getPlaces(filterType, month, userLat, userLng);
        call.enqueue(new Callback<HomeDataResponse>() {
            @Override
            public void onResponse(@NonNull Call<HomeDataResponse> call, @NonNull Response<HomeDataResponse> response) {
                showLoading(false);
                if (response.isSuccessful() && response.body() != null) {
                    HomeDataResponse data = response.body();
                    if (filterType.equals("current_month") && data.getRecommendedPlace() != null) {
                        updateRecommendedPlaceUI(data.getRecommendedPlace());
                    }
                    updatePopularPlacesUI(data.getPopularPlaces());
                } else {
                    Toast.makeText(HomeActivity.this, "No places found for this filter.", Toast.LENGTH_SHORT).show();
                    updatePopularPlacesUI(new ArrayList<>());
                }
            }
            @Override
            public void onFailure(@NonNull Call<HomeDataResponse> call, @NonNull Throwable t) {
                showLoading(false);
                Log.e(TAG, "API call failed: " + t.getMessage());
                Toast.makeText(HomeActivity.this, "Network Error: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    public void onFiltersApplied(FilterBottomSheetFragment.FilterOptions options) {
        if ("nearby".equals(options.filterType)) {
            checkLocationPermissionAndFetch();
        } else {
            fetchHomeData(options.filterType, options.month, null, null);
        }
    }

    private void checkLocationPermissionAndFetch() {
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) == PackageManager.PERMISSION_GRANTED) {
            fetchNearbyPlaces();
        } else {
            requestPermissionLauncher.launch(Manifest.permission.ACCESS_FINE_LOCATION);
        }
    }

    private void fetchNearbyPlaces() {
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
            return;
        }
        showLoading(true);
        fusedLocationClient.getLastLocation()
                .addOnSuccessListener(this, location -> {
                    if (location != null) {
                        fetchHomeData("nearby", null, location.getLatitude(), location.getLongitude());
                    } else {
                        showLoading(false);
                        Toast.makeText(this, "Could not get your location. Please ensure location is enabled.", Toast.LENGTH_SHORT).show();
                    }
                })
                .addOnFailureListener(e -> {
                    showLoading(false);
                    Toast.makeText(this, "Failed to get location.", Toast.LENGTH_SHORT).show();
                });
    }

    private void showLoading(boolean isLoading) {
        if(isLoading) {
            if(photoLoadingLayout != null) photoLoadingLayout.setVisibility(View.VISIBLE);
            if(photoLoadingSpinner != null) {
                photoLoadingSpinner.startAnimation(AnimationUtils.loadAnimation(this, R.anim.rotate_loading));
            }
        } else {
            if(photoLoadingLayout != null) photoLoadingLayout.setVisibility(View.GONE);
            if(photoLoadingSpinner != null) {
                photoLoadingSpinner.clearAnimation();
            }
        }
    }

    private void updateRecommendedPlaceUI(Place place) {
        this.recommendedPlace = place;
        recommendedPlaceCard.setVisibility(View.VISIBLE);
        recommendedPlaceName.setText(place.getName() + ", " + place.getLocation());
        recommendedPlaceDetails.setText("Best Time: " + place.getSuitableMonths());
        recommendedPlaceDescription.setText("A wonderful destination to explore.");
        if (place.getImages() != null && !place.getImages().isEmpty()) {
            ImageSliderAdapter sliderAdapter = new ImageSliderAdapter(HomeActivity.this, place.getImages());
            recommendedPlaceImagePager.setAdapter(sliderAdapter);
        }
    }

    private void setupPopularPlacesRecyclerView() {
        popularPlacesRecyclerView.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));
        popularPlacesAdapter = new PopularPlacesAdapter(this, popularPlacesList, this);
        popularPlacesRecyclerView.setAdapter(popularPlacesAdapter);
    }

    private void updatePopularPlacesUI(List<Place> popularPlaces) {
        if (popularPlaces == null || popularPlaces.isEmpty()) {
            popularThisMonthTitle.setText("No Places Found");
            popularPlacesRecyclerView.setVisibility(View.GONE);
        } else {
            popularThisMonthTitle.setText("Popular Places");
            popularPlacesRecyclerView.setVisibility(View.VISIBLE);
        }
        popularPlacesList.clear();
        if(popularPlaces != null) {
            popularPlacesList.addAll(popularPlaces);
        }
        popularPlacesAdapter.notifyDataSetChanged();
    }

    @Override
    public void onPlaceClick(Place place) {
        Intent intent = new Intent(HomeActivity.this, UviewdetailsActivity.class);
        intent.putExtra("PLACE_ID", place.getId());
        startActivity(intent);
    }

    @Override
    protected void onResume() {
        super.onResume();
        showLoading(false);
        bottomNavigationView.setSelectedItemId(R.id.nav_home);
    }

    private void launchActivity(Class<?> activityClass) {
        Intent intent = new Intent(HomeActivity.this, activityClass);
        startActivity(intent);
        if (activityClass != UviewdetailsActivity.class && activityClass != UsettingsActivity.class) {
            overridePendingTransition(0, 0);
        }
    }
}