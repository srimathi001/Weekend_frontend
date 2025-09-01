package com.example.weekend;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import com.example.weekend.databinding.AverifyprofileBinding;

public class Averifyprofile extends AppCompatActivity {

    private AverifyprofileBinding binding;
    private boolean currentUserStatus;
    private String currentUserName;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = AverifyprofileBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        setupToolbar();
        populateData();
    }

    private void setupToolbar(){
        binding.toolbarVerifyProfile.setNavigationOnClickListener(v -> onBackPressed());
    }

    private void populateData() {
        // Get data passed from the adapter's intent
        currentUserName = getIntent().getStringExtra("USER_NAME");
        String email = getIntent().getStringExtra("USER_EMAIL");
        String initials = getIntent().getStringExtra("USER_INITIALS");
        currentUserStatus = getIntent().getBooleanExtra("USER_STATUS", false);

        // Populate the views
        binding.tvUserName.setText(currentUserName);
        binding.tvUserEmail.setText(email);
        binding.tvInitials.setText(initials);
        binding.tvUserPhone.setText("+1 555-123-4567");

        updateButton();
    }

    private void updateButton() {
        if (currentUserStatus) {
            binding.btnBlockUnblock.setText("Block User");
            binding.btnBlockUnblock.setBackgroundColor(ContextCompat.getColor(this, R.color.red_500));
        } else {
            binding.btnBlockUnblock.setText("Unblock User");
            binding.btnBlockUnblock.setBackgroundColor(ContextCompat.getColor(this, R.color.green));
        }

        binding.btnBlockUnblock.setOnClickListener(v -> {
            showLoadingAnimation();

            new Handler(Looper.getMainLooper()).postDelayed(() -> {
                hideLoadingAnimation();

                // --- UPDATED: Pass data back to the previous screen ---
                Intent resultIntent = new Intent();
                resultIntent.putExtra("USER_NAME", currentUserName);
                resultIntent.putExtra("NEW_STATUS", !currentUserStatus); // Send the *new* status back
                setResult(Activity.RESULT_OK, resultIntent);
                finish();
            }, 1500);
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
}