package com.example.weekend; // Make sure this matches your package name

import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

public class AdminTravelTripsActivity extends AppCompatActivity {

    // Declare the views that exist in your XML
    private Toolbar toolbar;
    private TextView addTipTextView;
    private Button addNewTipButton;
    private ImageView tipEdit1, tipDelete1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_travel_trips); // Assuming this is your layout file name

        // Initialize the views using their correct IDs
        toolbar = findViewById(R.id.toolbar);
        addTipTextView = findViewById(R.id.addTip);
        addNewTipButton = findViewById(R.id.addNewTipBtn);
        tipEdit1 = findViewById(R.id.tipEdit1);
        tipDelete1 = findViewById(R.id.tipDelete1);

        // Set up the toolbar and click listeners
        setupToolbar();
        setupClickListeners();
    }

    private void setupToolbar() {
        setSupportActionBar(toolbar);
        // You can add a back arrow if you have one in the toolbar
        // if (getSupportActionBar() != null) {
        //     getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        // }
        // toolbar.setNavigationOnClickListener(v -> onBackPressed());
    }

    private void setupClickListeners() {
        addTipTextView.setOnClickListener(v -> {
            Toast.makeText(this, "Add Tip Clicked", Toast.LENGTH_SHORT).show();
        });

        addNewTipButton.setOnClickListener(v -> {
            Toast.makeText(this, "Add New Travel Tip Button Clicked", Toast.LENGTH_SHORT).show();
        });

        tipEdit1.setOnClickListener(v -> {
            Toast.makeText(this, "Edit Tip 1 Clicked", Toast.LENGTH_SHORT).show();
        });

        tipDelete1.setOnClickListener(v -> {
            Toast.makeText(this, "Delete Tip 1 Clicked", Toast.LENGTH_SHORT).show();
        });
    }
}