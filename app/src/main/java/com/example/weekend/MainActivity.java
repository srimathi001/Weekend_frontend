package com.example.weekend;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // --- Important Note ---
        // Firebase initialization and permission requests should ideally be moved to your
        // LoginActivity or SignupActivity to make this splash screen faster.
        // For example:
        // FirebaseApp.initializeApp(this);
        // if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) { ... }

        // Find views from the new layout
        ImageView appLogo = findViewById(R.id.appLogo);
        TextView appTitle = findViewById(R.id.appTitle);
        TextView appSlogan = findViewById(R.id.appSlogan);
        Button btnGetStarted = findViewById(R.id.btn_get_started);

        // Load animations
        Animation fadeIn = AnimationUtils.loadAnimation(this, R.anim.fade_in);
        Animation slideUp = AnimationUtils.loadAnimation(this, R.anim.slide_up);

        // Set initial visibility to GONE so they can animate in
        appLogo.setVisibility(View.GONE);
        appTitle.setVisibility(View.GONE);
        appSlogan.setVisibility(View.GONE);
        btnGetStarted.setVisibility(View.GONE);

        // Start animations with delays for a nice sequence
        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            appLogo.setVisibility(View.VISIBLE);
            appLogo.startAnimation(fadeIn);
        }, 300); // 0.3 second delay

        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            appTitle.setVisibility(View.VISIBLE);
            appSlogan.setVisibility(View.VISIBLE);
            appTitle.startAnimation(slideUp);
            appSlogan.startAnimation(slideUp);
        }, 600); // 0.6 second delay

        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            btnGetStarted.setVisibility(View.VISIBLE);
            btnGetStarted.startAnimation(fadeIn);
        }, 1200); // 1.2 second delay

        // Button click event remains the same
        btnGetStarted.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, SignupActivity.class);
            startActivity(intent);
            finish();
        });
    }
}