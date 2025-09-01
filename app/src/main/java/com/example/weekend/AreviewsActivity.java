package com.example.weekend;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.widget.SearchView;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.example.weekend.adapters.ReviewAdapter;
import com.example.weekend.databinding.AreviewsBinding;
import com.example.weekend.models.Review;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;

public class AreviewsActivity extends AppCompatActivity {

    private AreviewsBinding binding;
    private ReviewAdapter adapter;
    private List<Review> fullReviewList;
    private String currentSearchText = "";
    private float currentRatingFilter = 0;
    private String currentDateFilter = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = AreviewsBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        setupToolbar();
        setupRecyclerView();
        setupListeners();
    }

    private void setupToolbar() {
        binding.toolbarReviews.setNavigationOnClickListener(v -> onBackPressed());
    }

    private void setupRecyclerView() {
        fullReviewList = new ArrayList<>();
        // Note: Dates are in "Month Day, Year" format for easy matching.
        fullReviewList.add(new Review("Suriya S", "SS", "July 14, 2025", "Tokyo City Break", "Tokyo, Japan", 4.5f, "Amazing experience in Tokyo! The city is full of surprises and the local cuisine was exceptional. Would definitely recommend"));
        fullReviewList.add(new Review("Michael R", "MR", "July 13, 2025", "Paris Weekend", "Paris, France", 5.0f, "Perfect weekend in Paris. The Eiffel Tower was breathtaking and the shopping district was fantastic. Highly recommend for"));
        fullReviewList.add(new Review("Emma L", "EL", "July 12, 2025", "Bali Adventure", "Bali, Indonesia", 3.5f, "Beautiful beaches and friendly locals. The food was great but some areas needed improvement in terms of cleanliness."));
        fullReviewList.add(new Review("Suriya S", "SS", "July 14, 2025", "Another Trip", "Someplace, USA", 2.0f, "It was an okay trip. Nothing special to write home about."));

        adapter = new ReviewAdapter(this, new ArrayList<>(fullReviewList));
        binding.recyclerViewReviews.setLayoutManager(new LinearLayoutManager(this));
        binding.recyclerViewReviews.setAdapter(adapter);
    }

    private void setupListeners() {
        binding.searchViewReviews.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) { return false; }

            @Override
            public boolean onQueryTextChange(String newText) {
                currentSearchText = newText;
                applyAllFilters();
                return true;
            }
        });

        binding.btnFilterDate.setOnClickListener(v -> showDatePicker());
        binding.btnFilterRating.setOnClickListener(v -> showRatingFilterDialog());
    }

    private void showDatePicker() {
        Calendar calendar = Calendar.getInstance();
        DatePickerDialog datePickerDialog = new DatePickerDialog(this,
                (view, year, month, dayOfMonth) -> {
                    // Format the selected date to match the format in your data
                    Calendar selectedCalendar = Calendar.getInstance();
                    selectedCalendar.set(year, month, dayOfMonth);
                    SimpleDateFormat sdf = new SimpleDateFormat("MMMM d, yyyy", Locale.ENGLISH);
                    currentDateFilter = sdf.format(selectedCalendar.getTime());
                    binding.btnFilterDate.setText(currentDateFilter); // Update button text
                    applyAllFilters();
                },
                calendar.get(Calendar.YEAR),
                calendar.get(Calendar.MONTH),
                calendar.get(Calendar.DAY_OF_MONTH));
        datePickerDialog.show();
    }

    private void showRatingFilterDialog() {
        String[] options = {"5 Stars", "4 Stars & up", "3 Stars & up", "2 Stars & up", "1 Star & up", "Show All"};
        float[] ratingValues = {5.0f, 4.0f, 3.0f, 2.0f, 1.0f, 0.0f};

        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Filter by Rating");
        builder.setItems(options, (dialog, which) -> {
            currentRatingFilter = ratingValues[which];
            binding.btnFilterRating.setText(options[which]); // Update button text
            applyAllFilters();
        });
        builder.show();
    }

    private void applyAllFilters() {
        List<Review> filteredList = new ArrayList<>();
        for (Review item : fullReviewList) {
            // Search Filter
            boolean matchesSearch = currentSearchText.isEmpty() ||
                    item.getUserName().toLowerCase(Locale.ROOT).contains(currentSearchText.toLowerCase(Locale.ROOT)) ||
                    item.getPlaceName().toLowerCase(Locale.ROOT).contains(currentSearchText.toLowerCase(Locale.ROOT));

            // Rating Filter
            boolean matchesRating = item.getRating() >= currentRatingFilter;

            // Date Filter
            boolean matchesDate = currentDateFilter.isEmpty() || item.getDate().equals(currentDateFilter);

            if (matchesSearch && matchesRating && matchesDate) {
                filteredList.add(item);
            }
        }
        adapter.filterList(filteredList);
    }
}