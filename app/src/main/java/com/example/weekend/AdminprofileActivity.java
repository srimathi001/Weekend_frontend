package com.example.weekend;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.provider.MediaStore;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.example.weekend.databinding.ActivityAdminProfileBinding;

public class AdminprofileActivity extends AppCompatActivity {

    private ActivityAdminProfileBinding binding;
    private ActivityResultLauncher<Intent> cameraLauncher;
    private ActivityResultLauncher<String> galleryLauncher;

    // UPDATED: New launcher for handling the permission request
    private ActivityResultLauncher<String> requestCameraPermissionLauncher;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityAdminProfileBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        ViewCompat.setOnApplyWindowInsetsListener(binding.main, (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, 0);
            binding.scrollViewContent.setPadding(0, 0, 0, systemBars.bottom);
            return insets;
        });

        setupImagePickers();
        setupClickListeners();
        setupBottomNavigation();
        populateProfileData();
    }

    private void populateProfileData() {
        binding.etProfileName.setText("Suriya");
        binding.etProfileEmail.setText("admin@weekendholiday.com");
        binding.etProfilePhone.setText("+1 5551 123-4567");
    }

    private void setupClickListeners() {
        binding.btnEditImage.setOnClickListener(v -> showImagePickerDialog());

        binding.btnChangePassword.setOnClickListener(v -> {
            startActivity(new Intent(AdminprofileActivity.this, ChangepasswordActivity.class));
        });

        binding.btnSaveChanges.setOnClickListener(v -> {
            showLoadingAnimation();
            new Handler(Looper.getMainLooper()).postDelayed(() -> {
                hideLoadingAnimation();
                Toast.makeText(this, "Profile Changes Saved!", Toast.LENGTH_SHORT).show();
            }, 2000);
        });
    }

    private void showLoadingAnimation() {
        binding.loadingOverlay.setVisibility(View.VISIBLE);
        Animation rotate = AnimationUtils.loadAnimation(this, R.anim.rotate_loading);
        binding.loadingIcon.startAnimation(rotate);
    }

    private void hideLoadingAnimation() {
        binding.loadingIcon.clearAnimation();
        binding.loadingOverlay.setVisibility(View.GONE);
    }

    private void setupImagePickers() {
        cameraLauncher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                result -> {
                    if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                        Bundle extras = result.getData().getExtras();
                        if (extras != null) {
                            Bitmap imageBitmap = (Bitmap) extras.get("data");
                            binding.ivProfileImage.setImageBitmap(imageBitmap);
                        }
                    }
                });

        galleryLauncher = registerForActivityResult(
                new ActivityResultContracts.GetContent(),
                uri -> {
                    if (uri != null) {
                        binding.ivProfileImage.setImageURI(uri);
                    }
                });

        // UPDATED: Initialize the new permission launcher to handle the result of the permission dialog.
        requestCameraPermissionLauncher = registerForActivityResult(
                new ActivityResultContracts.RequestPermission(),
                isGranted -> {
                    if (isGranted) {
                        // Permission was granted, now we can safely open the camera.
                        Intent takePictureIntent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
                        cameraLauncher.launch(takePictureIntent);
                    } else {
                        // Permission was denied. Show a message to the user.
                        Toast.makeText(this, "Camera permission is required to take a photo.", Toast.LENGTH_SHORT).show();
                    }
                });
    }

    // UPDATED: This method now calls a new helper method to check for permissions first.
    private void showImagePickerDialog() {
        String[] options = {"Take Photo", "Choose from Gallery"};
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Set Profile Image");
        builder.setItems(options, (dialog, which) -> {
            if (which == 0) { // "Take Photo" was clicked
                checkCameraPermissionAndLaunch();
            } else if (which == 1) { // "Choose from Gallery" was clicked
                galleryLauncher.launch("image/*");
            }
        });
        builder.show();
    }

    // UPDATED: This new helper method contains the permission checking logic.
    private void checkCameraPermissionAndLaunch() {
        // Check if the camera permission is already granted
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA) == PackageManager.PERMISSION_GRANTED) {
            // If it is, launch the camera directly
            Intent takePictureIntent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
            cameraLauncher.launch(takePictureIntent);
        } else {
            // If it's not, request the permission.
            // This will show the system popup "Allow Weekend to take pictures...?"
            requestCameraPermissionLauncher.launch(Manifest.permission.CAMERA);
        }
    }

    private void setupBottomNavigation() {
        binding.bottomNavigation.setSelectedItemId(R.id.nav_profile);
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
                startActivity(new Intent(getApplicationContext(), ManageplaceActivity.class));
                overridePendingTransition(0, 0);
                finish();
                return true;
            } else if (id == R.id.nav_profile) {
                return true;
            }
            return false;
        });
    }
}