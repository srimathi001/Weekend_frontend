package com.example.weekend;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class LoginActivity extends AppCompatActivity {

    private EditText emailEditText;
    private EditText passwordEditText;
    private Button loginButton;
    private TextView signUpTextView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        emailEditText = findViewById(R.id.emailEditText);
        passwordEditText = findViewById(R.id.passwordEditText);
        loginButton = findViewById(R.id.loginButton);
        signUpTextView = findViewById(R.id.signUpText);

        loginButton.setOnClickListener(v -> handleLogin());

        signUpTextView.setOnClickListener(v -> {
            Intent intent = new Intent(LoginActivity.this, SignupActivity.class);
            startActivity(intent);
        });
    }

    private void handleLogin() {
        String email = emailEditText.getText().toString().trim();
        String password = passwordEditText.getText().toString().trim();

        if (email.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, "Please enter email and password", Toast.LENGTH_SHORT).show();
            return;
        }

        // --- THIS IS THE UPDATED PART ---
        // Load the saved admin password
        String savedAdminPassword = AdminAuthManager.getPassword(this);

        Intent intent;
        // Check against the saved password instead of a hardcoded one
        if (email.equals("admin123@gmail.com") && password.equals(savedAdminPassword)) {
            // Admin Login
            Toast.makeText(this, "Admin Login Successful", Toast.LENGTH_SHORT).show();
            intent = new Intent(this, AdminhomeActivity.class);
        } else {
            // Regular User Login (Your existing logic)
            Toast.makeText(this, "Login Successful", Toast.LENGTH_SHORT).show();
            intent = new Intent(this, HomeActivity.class);
        }

        startActivity(intent);
        finish();
    }
}