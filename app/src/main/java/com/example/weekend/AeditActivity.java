package com.example.weekend;

import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import com.example.weekend.databinding.AeditBinding;
import java.util.ArrayList;

public class AeditActivity extends AppCompatActivity {

    private AeditBinding binding;
    private ActivityResultLauncher<String> imagePickerLauncher;
    private final String[] MONTHS = {"Jan", "Feb", "Mar", "Apr", "May", "Jun", "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = AeditBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        setupToolbar();
        setupButtonClickListeners();
        setupImagePicker();
        setupDynamicFeatures();
        populateMonthsGrid();

        populateWithSampleData();
    }

    // --- Setup and Listeners ---

    private void setupToolbar() {
        setSupportActionBar(binding.toolbarEdit);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }
        binding.toolbarEdit.setNavigationOnClickListener(v -> onBackPressed());
    }

    private void setupButtonClickListeners() {
        binding.btnSaveChanges.setOnClickListener(v -> {
            showLoadingAnimation();
            new Handler(Looper.getMainLooper()).postDelayed(() -> {
                hideLoadingAnimation();
                Toast.makeText(this, "Changes Saved!", Toast.LENGTH_SHORT).show();
                finish();
            }, 2000);
        });

        binding.btnResetForm.setOnClickListener(v -> {
            populateWithSampleData();
            Toast.makeText(this, "Form Reset", Toast.LENGTH_SHORT).show();
        });
    }

    // --- Dynamic Feature Logic ---

    private void setupImagePicker() {
        imagePickerLauncher = registerForActivityResult(new ActivityResultContracts.GetContent(), uri -> {
            if (uri != null) addImageToGallery(uri);
        });
    }

    private void setupDynamicFeatures() {
        binding.btnAddImage.setOnClickListener(v -> imagePickerLauncher.launch("image/*"));
        binding.btnAddSpot.setOnClickListener(v -> addSpotView(null, null));
    }

    private void populateMonthsGrid() {
        for (String month : MONTHS) {
            CheckBox checkBox = new CheckBox(this);
            checkBox.setText(month);
            binding.monthsGrid.addView(checkBox);
        }
    }

    private void addImageToGallery(Uri imageUri) {
        View thumbnailView = LayoutInflater.from(this).inflate(R.layout.item_image_thumbnail, binding.imageContainer, false);
        ((ImageView) thumbnailView.findViewById(R.id.image_thumbnail)).setImageURI(imageUri);
        thumbnailView.findViewById(R.id.image_delete_icon).setOnClickListener(v -> ((ViewGroup) thumbnailView.getParent()).removeView(thumbnailView));
        binding.imageContainer.addView(thumbnailView, binding.imageContainer.getChildCount() - 1);
    }

    private void addSpotView(String name, String time) {
        View spotView = LayoutInflater.from(this).inflate(R.layout.item_spot_edit, binding.spotsContainer, false);
        ((EditText) spotView.findViewById(R.id.et_spot_name)).setText(name);
        ((EditText) spotView.findViewById(R.id.et_spot_time)).setText(time);
        spotView.findViewById(R.id.spot_delete_button).setOnClickListener(v -> ((ViewGroup) spotView.getParent()).removeView(spotView));
        binding.spotsContainer.addView(spotView);
    }

    // --- Animation and Data Population ---

    private void showLoadingAnimation() {
        binding.loadingOverlay.setVisibility(View.VISIBLE);
        Animation rotate = AnimationUtils.loadAnimation(this, R.anim.rotate_loading);
        binding.loadingIcon.startAnimation(rotate);
    }

    private void hideLoadingAnimation() {
        binding.loadingIcon.clearAnimation();
        binding.loadingOverlay.setVisibility(View.GONE);
    }

    private void populateWithSampleData() {
        // Basic Info
        binding.etPlaceName.setText("Goa, India");
        binding.etPlaceLocation.setText("India");
        // Own Transport
        binding.etLatitude.setText("15.2993");
        binding.etLongitude.setText("74.1240");
        binding.etTollCost.setText("250");
        binding.etParkingCost.setText("100");
        // Public Transport
        binding.etTrainCost.setText("800");
        binding.etBusCost.setText("650");
        binding.etFlightCost.setText("4500");
        // Accommodation
        binding.etHotelCostStandard.setText("2500");
        binding.etHotelCostHigh.setText("5000");
        binding.etHotelCostLow.setText("1200");
        // Food
// Food - Standard
        binding.etFoodStdVeg.setText("600");
        binding.etFoodStdNonVeg.setText("800");
        binding.etFoodStdCombo.setText("700");
        // Food - High-End
        binding.etFoodHighVeg.setText("1500");
        binding.etFoodHighNonVeg.setText("2000");
        binding.etFoodHighCombo.setText("1800");
        // Food - Low-Budget
        binding.etFoodLowVeg.setText("400");
        binding.etFoodLowNonVeg.setText("500");
        binding.etFoodLowCombo.setText("450");

        // Set some months as checked
        for(int i = 0; i < binding.monthsGrid.getChildCount(); i++) {
            CheckBox cb = (CheckBox) binding.monthsGrid.getChildAt(i);
            if(i == 10 || i == 11) { // Nov, Dec
                cb.setChecked(true);
            } else {
                cb.setChecked(false);
            }
        }

        // Add some sample spots
        binding.spotsContainer.removeAllViews();
        addSpotView("Baga Beach", "7 AM - 6 PM");
        addSpotView("Dudhsagar Falls", "9 AM - 4 PM");
    }
}