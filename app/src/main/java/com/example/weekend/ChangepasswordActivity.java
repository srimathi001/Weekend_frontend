package com.example.weekend;

import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.weekend.databinding.ChangepasswordBinding;
import java.util.Objects;

public class ChangepasswordActivity extends AppCompatActivity {

    private ChangepasswordBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ChangepasswordBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        setupToolbar();
        binding.btnUpdatePassword.setOnClickListener(v -> validateAndSaveChanges());
    }

    private void setupToolbar() {
        setSupportActionBar(binding.toolbarChangePassword);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setDisplayShowHomeEnabled(true);
        }
        binding.toolbarChangePassword.setNavigationOnClickListener(v -> onBackPressed());
    }

    private void validateAndSaveChanges() {
        binding.tilCurrentPassword.setError(null);
        binding.tilNewPassword.setError(null);
        binding.tilConfirmPassword.setError(null);

        // --- UPDATED PART ---
        // Load the currently correct password
        String correctCurrentPassword = AdminAuthManager.getPassword(this);

        String currentPassword = Objects.requireNonNull(binding.etCurrentPassword.getText()).toString();
        String newPassword = Objects.requireNonNull(binding.etNewPassword.getText()).toString();
        String confirmPassword = Objects.requireNonNull(binding.etConfirmPassword.getText()).toString();

        if (!currentPassword.equals(correctCurrentPassword)) {
            binding.tilCurrentPassword.setError("Incorrect current password");
            return;
        }
        if (newPassword.isEmpty()) {
            binding.tilNewPassword.setError("New password cannot be empty");
            return;
        }
        if (!newPassword.equals(confirmPassword)) {
            binding.tilConfirmPassword.setError("Passwords do not match");
            return;
        }

        // --- UPDATED PART ---
        // If all checks pass, save the new password
        AdminAuthManager.savePassword(this, newPassword);

        Toast.makeText(this, "Password updated successfully!", Toast.LENGTH_SHORT).show();
        finish();
    }
}