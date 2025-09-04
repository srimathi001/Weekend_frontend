package com.example.weekend;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class AdminContactSupport extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_contact_support);

        Toolbar toolbar = findViewById(R.id.toolbar_contact);
        setSupportActionBar(toolbar);

        // Enable and handle the back button
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setDisplayShowTitleEnabled(false); // Hide default title
        }
        toolbar.setNavigationOnClickListener(v -> onBackPressed());

        // This handles potential status bar overlap
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(v.getPaddingLeft(), systemBars.top, v.getPaddingRight(), v.getPaddingBottom());
            return insets;
        });

        // Find buttons and set listeners
        Button startChatButton = findViewById(R.id.btn_start_chat);
        Button submitTicketButton = findViewById(R.id.btn_submit_ticket);

        startChatButton.setOnClickListener(v -> {
            Toast.makeText(this, "Start Chat Clicked", Toast.LENGTH_SHORT).show();
        });

        submitTicketButton.setOnClickListener(v -> {
            Toast.makeText(this, "Support Ticket Submitted", Toast.LENGTH_SHORT).show();
        });
    }
}