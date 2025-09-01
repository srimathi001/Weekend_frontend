package com.example.weekend;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.weekend.databinding.ActivityAdminHomeBinding;
import com.github.mikephil.charting.charts.BarChart;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.data.BarData;
import com.github.mikephil.charting.data.BarDataSet;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.formatter.IndexAxisValueFormatter;

import java.util.ArrayList;

public class AdminhomeActivity extends AppCompatActivity {

    private ActivityAdminHomeBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        binding = ActivityAdminHomeBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        ViewCompat.setOnApplyWindowInsetsListener(binding.main, (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, 0);
            binding.scrollViewContent.setPadding(0, 0, 0, systemBars.bottom);
            return insets;
        });

        setupButtonClickListeners();
        setupBottomNavigation();
        setupBarChart();
    }

    private void setupBarChart() {
        BarChart barChart = binding.barChart;

        ArrayList<BarEntry> entries = new ArrayList<>();
        entries.add(new BarEntry(0, 50f));
        entries.add(new BarEntry(1, 45f));
        entries.add(new BarEntry(2, 55f));
        entries.add(new BarEntry(3, 48f));
        entries.add(new BarEntry(4, 42f));

        BarDataSet dataSet = new BarDataSet(entries, "Budget Spots");
        dataSet.setColor(ContextCompat.getColor(this, R.color.teal_200)); // Or your desired bar color
        dataSet.setDrawValues(false);

        BarData barData = new BarData(dataSet);
        barData.setBarWidth(0.6f); // Adjust bar width
        barChart.setData(barData);

        // Customize X-axis
        final String[] labels = new String[]{"Beach Resort", "City Hotel", "Forest Cabin", "Mountain Lodge", "River Camp"};
        XAxis xAxis = barChart.getXAxis();
        xAxis.setValueFormatter(new IndexAxisValueFormatter(labels));
        xAxis.setPosition(XAxis.XAxisPosition.BOTTOM);
        xAxis.setDrawGridLines(false);
        xAxis.setTextColor(Color.GRAY);
        xAxis.setGranularity(1f);
        xAxis.setGranularityEnabled(true);

        // General Chart Styling
        barChart.getDescription().setEnabled(false);
        barChart.getLegend().setEnabled(false);
        barChart.getAxisRight().setEnabled(false);
        barChart.getAxisLeft().setDrawGridLines(false);
        barChart.getAxisLeft().setDrawAxisLine(false);
        barChart.getAxisLeft().setAxisMinimum(0f);
        barChart.setDrawGridBackground(false);
        barChart.setDrawBorders(false);
        barChart.setTouchEnabled(false);
        barChart.invalidate(); // Refresh chart
    }

    private void setupButtonClickListeners() {
        binding.btnViewAllUsers.setOnClickListener(v -> {
            startActivity(new Intent(AdminhomeActivity.this, ManageUserActivity.class));
        });
        binding.btnViewAllTrips.setOnClickListener(v -> {
            startActivity(new Intent(AdminhomeActivity.this, ManageTripsActivity.class));
        });

        binding.btnViewAllReviews.setOnClickListener(v -> {
            startActivity(new Intent(AdminhomeActivity.this, AreviewsActivity.class));
        });
        binding.settingsIcon.setOnClickListener(v -> {
            startActivity(new Intent(AdminhomeActivity.this, AdminSettingActivity.class));
        });
    }

    private void setupBottomNavigation() {
        binding.bottomNavigation.setSelectedItemId(R.id.nav_admin_dashboard);
        binding.bottomNavigation.setOnItemSelectedListener(item -> {
            int id = item.getItemId();
            if (id == R.id.nav_admin_dashboard) {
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
                startActivity(new Intent(getApplicationContext(), AdminprofileActivity.class));
                overridePendingTransition(0, 0);
                finish();
                return true;
            }
            return false;
        });
    }
}