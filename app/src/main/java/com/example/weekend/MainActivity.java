package com.example.weekend;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Find button
        Button btnGetStarted = findViewById(R.id.btn_get_started);

        // Button click event
        btnGetStarted.setOnClickListener(v -> {
            // Example: navigate to another activity (e.g., HomeActivity)
            Intent intent = new Intent(MainActivity.this, SignupActivity.class);
            startActivity(intent);
            finish(); // Close splash screen
        });
    }
}
