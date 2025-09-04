package com.example.weekend; // Make sure this matches your package name

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class AdminSettingActivity extends AppCompatActivity {

    private ImageView backArrow;
    private LinearLayout notificationLayout, travelTipsLayout, analysisLayout, aboutAppLayout, contactSupportLayout, termsLayout;
    private Button logoutButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Ensure your layout file is named activity_admin_setting.xml
        setContentView(R.layout.activity_admin_setting);

        // Initialize all the views
        backArrow = findViewById(R.id.backArrow);
        notificationLayout = findViewById(R.id.notificationLayout);
        travelTipsLayout = findViewById(R.id.travelTipsLayout);
        analysisLayout = findViewById(R.id.analysisLayout);
        aboutAppLayout = findViewById(R.id.aboutAppLayout);
        contactSupportLayout = findViewById(R.id.contactSupportLayout);
        termsLayout = findViewById(R.id.termsLayout);
        logoutButton = findViewById(R.id.logoutButton);

        setupClickListeners();
    }

    private void setupClickListeners() {
        backArrow.setOnClickListener(v -> onBackPressed());

        notificationLayout.setOnClickListener(v -> {
            Intent intent = new Intent(AdminSettingActivity.this, AdminNotificationActivity.class);
            startActivity(intent);
        });

        travelTipsLayout.setOnClickListener(v -> {
            Intent intent = new Intent(AdminSettingActivity.this, AdminTravelTripsActivity.class);
            startActivity(intent);
        });

        analysisLayout.setOnClickListener(v -> {
            Intent intent = new Intent(AdminSettingActivity.this, AdminAnalysis.class);
            startActivity(intent);
        });

        aboutAppLayout.setOnClickListener(v -> {
            Intent intent = new Intent(AdminSettingActivity.this, AboutAppActivity.class);
            startActivity(intent);
        });

        contactSupportLayout.setOnClickListener(v -> {
            Intent intent = new Intent(AdminSettingActivity.this, AdminContactSupport.class);
            startActivity(intent);
        });

        termsLayout.setOnClickListener(v -> {
            Intent intent = new Intent(AdminSettingActivity.this, TermsPolicyActivity.class);
            startActivity(intent);
        });

        logoutButton.setOnClickListener(v -> {
            Toast.makeText(this, "Logout Clicked", Toast.LENGTH_SHORT).show();
            // TODO: Add your logout logic here
        });
    }
}