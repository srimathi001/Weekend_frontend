package com.example.weekend;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.weekend.databinding.ActivityAddPlaceBinding;

import java.util.ArrayList;
import java.util.List;

public class AddplaceActivity extends AppCompatActivity {

    private ActivityAddPlaceBinding binding;
    private ActivityResultLauncher<String> imagePickerLauncher;
    private final String[] MONTHS = {"Jan", "Feb", "Mar", "Apr", "May", "Jun", "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityAddPlaceBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        ViewCompat.setOnApplyWindowInsetsListener(binding.main, (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, 0);
            binding.scrollViewContent.setPadding(0, 0, 0, systemBars.bottom);
            return insets;
        });

        setupImagePicker();
        setupDynamicFeatures();
        populateMonthsGrid();
        setupButtonClickListeners();
        setupBottomNavigation();
    }

    private void setupImagePicker() {
        imagePickerLauncher = registerForActivityResult(new ActivityResultContracts.GetContent(), uri -> {
            if (uri != null) addImageToGallery(uri);
        });
    }

    private void setupDynamicFeatures() {
        binding.btnAddImage.setOnClickListener(v -> imagePickerLauncher.launch("image/*"));
        binding.btnAddSpot.setOnClickListener(v -> addSpotView());
        addSpotView(); // Add one empty spot view to start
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

    private void addSpotView() {
        View spotView = LayoutInflater.from(this).inflate(R.layout.item_spot_edit, binding.spotsContainer, false);
        spotView.findViewById(R.id.spot_delete_button).setOnClickListener(v -> ((ViewGroup) spotView.getParent()).removeView(spotView));
        binding.spotsContainer.addView(spotView);
    }

    private void setupButtonClickListeners() {
        binding.btnSavePlace.setOnClickListener(v -> savePlaceData());
        binding.btnClearForm.setOnClickListener(v -> clearForm());
    }

    private void setupBottomNavigation() {
        binding.bottomNavigation.setSelectedItemId(R.id.nav_add_place);
        binding.bottomNavigation.setOnItemSelectedListener(item -> {
            int id = item.getItemId();
            if (id == R.id.nav_admin_dashboard) {
                startActivity(new Intent(getApplicationContext(), AdminhomeActivity.class));
                overridePendingTransition(0, 0);
                finish();
                return true;
            } else if (id == R.id.nav_add_place) {
                return true;
            } else if (id == R.id.nav_manage_place) {
                startActivity(new Intent(getApplicationContext(), ManageplaceActivity.class));
                overridePendingTransition(0, 0);
                finish();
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

    private void savePlaceData() {
        if (!validateEditTexts(
                binding.etPlaceName, binding.etPlaceLocation,
                binding.etLatitude, binding.etLongitude, binding.etTollCost, binding.etParkingCost,
                binding.etTrainCost, binding.etBusCost, binding.etFlightCost,
                binding.etHotelCostStandard, binding.etHotelCostHigh, binding.etHotelCostLow,
                binding.etFoodStdVeg, binding.etFoodStdNonVeg, binding.etFoodStdCombo,
                binding.etFoodHighVeg, binding.etFoodHighNonVeg, binding.etFoodHighCombo,
                binding.etFoodLowVeg, binding.etFoodLowNonVeg, binding.etFoodLowCombo
        )) {
            Toast.makeText(this, "Please fill all required text fields", Toast.LENGTH_SHORT).show();
            return;
        }

        Toast.makeText(this, "All data collected successfully! (Frontend Demo)", Toast.LENGTH_LONG).show();
        startActivity(new Intent(AddplaceActivity.this, AdminhomeActivity.class));
        finish();
    }

    private void clearForm() {
        // Clear standard text fields
        binding.etPlaceName.setText("");
        binding.etPlaceLocation.setText("");
        binding.etLatitude.setText("");
        binding.etLongitude.setText("");
        binding.etTollCost.setText("");
        binding.etParkingCost.setText("");
        binding.etTrainCost.setText("");
        binding.etBusCost.setText("");
        binding.etFlightCost.setText("");
        binding.etHotelCostStandard.setText("");
        binding.etHotelCostHigh.setText("");
        binding.etHotelCostLow.setText("");
        binding.etFoodStdVeg.setText("");
        binding.etFoodStdNonVeg.setText("");
        binding.etFoodStdCombo.setText("");
        binding.etFoodHighVeg.setText("");
        binding.etFoodHighNonVeg.setText("");
        binding.etFoodHighCombo.setText("");
        binding.etFoodLowVeg.setText("");
        binding.etFoodLowNonVeg.setText("");
        binding.etFoodLowCombo.setText("");

        // Clear dynamic fields
        for (int i = 0; i < binding.monthsGrid.getChildCount(); i++) {
            ((CheckBox) binding.monthsGrid.getChildAt(i)).setChecked(false);
        }
        binding.switchMonsoon.setChecked(false);

        while (binding.imageContainer.getChildCount() > 1) {
            binding.imageContainer.removeViewAt(0);
        }

        binding.spotsContainer.removeAllViews();
        addSpotView();

        binding.etPlaceName.requestFocus();
    }



    private boolean validateEditTexts(EditText... editTexts) {
        for (EditText editText : editTexts) {
            if (TextUtils.isEmpty(editText.getText().toString().trim())) {
                editText.setError("This field cannot be empty");
                editText.requestFocus();
                return false;
            }
        }
        return true;
    }
}