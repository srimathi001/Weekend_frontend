package com.example.weekend;

import android.app.DatePickerDialog;
import android.content.Intent; // Import the Intent class
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.weekend.adapters.VehicleAdapter;
import com.example.weekend.models.Vehicle;
import com.google.android.material.switchmaterial.SwitchMaterial;
import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

public class EstimateOwnbudgetActivity extends AppCompatActivity implements VehicleAdapter.OnVehicleDataChangedListener {

    private int peopleCount = 2;
    private int dayCount = 1;
    private List<Vehicle> vehicleList;
    private VehicleAdapter vehicleAdapter;

    // UI Components
    private TextView tvPeopleCount, tvDayCount, tvBudgetSummary;
    private EditText etFuelPrice, etOtherExpenses, etFromDate, etToDate;
    private SwitchMaterial switchReturnTrip, switchMedical;
    private Spinner spinnerRestaurant, spinnerHotel;
    private RadioGroup rgFoodPref;

    // Cost Constants
    private final double TOTAL_DISTANCE = 250;
    private final double[] HOTEL_COSTS = {2000, 5000, 1200}; // Standard, High, Low
    private final double[][] FOOD_COSTS = {
            {600, 800, 700},   // Standard (Veg, Non-Veg, Combo)
            {1500, 2000, 1800},// High Standard (Veg, Non-Veg, Combo)
            {400, 500, 450}    // Low Budget (Veg, Non-Veg, Combo)
    };
    private final int MEDICAL_COST_PER_PERSON = 500;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_estimate_ownbudget);

        setupToolbar();
        findViews();
        setupCounters();
        setupDatePickers();
        setupVehicleRecyclerView();
        setupAdditionalExpenses();
        setupListeners();
        calculateBudget(); // Initial calculation
    }

    private void setupToolbar() {
        Toolbar toolbar = findViewById(R.id.toolbar_own_budget);
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        toolbar.setNavigationOnClickListener(v -> onBackPressed());
    }

    private void findViews() {
        // Counters
        View peopleCounterView = findViewById(R.id.counter_people);
        ((TextView) peopleCounterView.findViewById(R.id.counter_title)).setText("How many people are joining?");
        tvPeopleCount = peopleCounterView.findViewById(R.id.tv_count);

        View dayCounterView = findViewById(R.id.counter_days);
        ((TextView) dayCounterView.findViewById(R.id.counter_title)).setText("How many days are you staying?");
        tvDayCount = dayCounterView.findViewById(R.id.tv_count);

        // Date Pickers
        etFromDate = findViewById(R.id.et_from_date);
        etToDate = findViewById(R.id.et_to_date);

        // Route Details
        switchReturnTrip = findViewById(R.id.switch_return_trip);
        etFuelPrice = findViewById(R.id.et_fuel_price);
        ((TextView) findViewById(R.id.tv_total_distance)).setText(TOTAL_DISTANCE + " km");

        // Additional Expenses
        spinnerRestaurant = findViewById(R.id.spinner_restaurant_type);
        spinnerHotel = findViewById(R.id.spinner_hotel_type);
        rgFoodPref = findViewById(R.id.rg_food_pref);
        switchMedical = findViewById(R.id.switch_medical);
        etOtherExpenses = findViewById(R.id.et_other_expenses);

        // Summary
        tvBudgetSummary = findViewById(R.id.tv_budget_summary);
    }

    private void setupCounters() {
        // People Counter
        View peopleCounterView = findViewById(R.id.counter_people);
        ImageButton btnMinusPeople = peopleCounterView.findViewById(R.id.btn_minus);
        ImageButton btnPlusPeople = peopleCounterView.findViewById(R.id.btn_plus);
        tvPeopleCount.setText(String.valueOf(peopleCount));

        btnMinusPeople.setOnClickListener(v -> {
            if (peopleCount > 1) {
                peopleCount--;
                tvPeopleCount.setText(String.valueOf(peopleCount));
                calculateBudget();
            }
        });
        btnPlusPeople.setOnClickListener(v -> {
            peopleCount++;
            tvPeopleCount.setText(String.valueOf(peopleCount));
            calculateBudget();
        });

        // Day Counter
        View dayCounterView = findViewById(R.id.counter_days);
        ImageButton btnMinusDays = dayCounterView.findViewById(R.id.btn_minus);
        ImageButton btnPlusDays = dayCounterView.findViewById(R.id.btn_plus);
        tvDayCount.setText(String.valueOf(dayCount));

        btnMinusDays.setOnClickListener(v -> {
            if (dayCount > 1) {
                dayCount--;
                tvDayCount.setText(String.valueOf(dayCount));
                calculateBudget();
            }
        });
        btnPlusDays.setOnClickListener(v -> {
            dayCount++;
            tvDayCount.setText(String.valueOf(dayCount));
            calculateBudget();
        });
    }

    private void setupDatePickers() {
        etFromDate.setOnClickListener(v -> showDatePickerDialog(etFromDate));
        etToDate.setOnClickListener(v -> showDatePickerDialog(etToDate));
    }

    private void showDatePickerDialog(EditText dateField) {
        Calendar calendar = Calendar.getInstance();
        DatePickerDialog datePickerDialog = new DatePickerDialog(this, (view, year, month, dayOfMonth) -> {
            calendar.set(year, month, dayOfMonth);
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy", Locale.US);
            dateField.setText(sdf.format(calendar.getTime()));
            calculateDaysFromDates();
            calculateBudget();
        }, calendar.get(Calendar.YEAR), calendar.get(Calendar.MONTH), calendar.get(Calendar.DAY_OF_MONTH));
        datePickerDialog.show();
    }

    private void calculateDaysFromDates() {
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy", Locale.US);
        try {
            long fromDate = sdf.parse(etFromDate.getText().toString()).getTime();
            long toDate = sdf.parse(etToDate.getText().toString()).getTime();
            if (toDate > fromDate) {
                long diff = toDate - fromDate;
                dayCount = (int) TimeUnit.DAYS.convert(diff, TimeUnit.MILLISECONDS);
                if (dayCount == 0) dayCount = 1; // At least one day
                tvDayCount.setText(String.valueOf(dayCount));
            }
        } catch (Exception e) {
            // Ignore if dates are not valid
        }
    }

    private void setupVehicleRecyclerView() {
        RecyclerView recyclerView = findViewById(R.id.recycler_view_vehicles);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        vehicleList = new ArrayList<>();
        vehicleList.add(new Vehicle("Car", R.drawable.ic_car));
        vehicleList.add(new Vehicle("Bike", R.drawable.ic_bike));
        vehicleList.add(new Vehicle("Van", R.drawable.ic_van));
        vehicleAdapter = new VehicleAdapter(this, vehicleList, this);
        recyclerView.setAdapter(vehicleAdapter);
    }

    private void setupAdditionalExpenses() {
        // Setup for Restaurant Spinner
        ArrayAdapter<CharSequence> restaurantAdapter = ArrayAdapter.createFromResource(this, R.array.restaurant_options, android.R.layout.simple_spinner_item);
        restaurantAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerRestaurant.setAdapter(restaurantAdapter);

        // Setup for Hotel Spinner
        ArrayAdapter<CharSequence> hotelAdapter = ArrayAdapter.createFromResource(this, R.array.hotel_options, android.R.layout.simple_spinner_item);
        hotelAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerHotel.setAdapter(hotelAdapter);
    }

    private void setupListeners() {
        switchReturnTrip.setOnCheckedChangeListener((buttonView, isChecked) -> calculateBudget());
        etFuelPrice.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                calculateBudget();
            }
            @Override
            public void afterTextChanged(Editable s) {}
        });

        AdapterView.OnItemSelectedListener listener = new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                calculateBudget();
            }
            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                // Do nothing
            }
        };

        spinnerRestaurant.setOnItemSelectedListener(listener);
        spinnerHotel.setOnItemSelectedListener(listener);
        rgFoodPref.setOnCheckedChangeListener((group, checkedId) -> calculateBudget());
        switchMedical.setOnCheckedChangeListener((buttonView, isChecked) -> calculateBudget());
        etOtherExpenses.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                calculateBudget();
            }
            @Override
            public void afterTextChanged(Editable s) {}
        });

        // --- IMPORTANT CHANGE: Button Listeners ---
        Button btnAddToTrip = findViewById(R.id.btn_add_to_trip);
        Button btnGoToHome = findViewById(R.id.btn_go_to_home);

        btnAddToTrip.setOnClickListener(v -> {
            // Navigate to the TripActivity
            Intent intent = new Intent(EstimateOwnbudgetActivity.this, TripActivity.class);
            startActivity(intent);
        });

        btnGoToHome.setOnClickListener(v -> {
            Intent intent = new Intent(EstimateOwnbudgetActivity.this, HomeActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intent);
            finish();
        });
    }

    @Override
    public void onDataChanged() {
        calculateBudget();
    }

    private void calculateBudget() {
        // 1. Transport Cost
        double transportTotal = 0;
        double fuelPrice = 0;
        try {
            fuelPrice = Double.parseDouble(etFuelPrice.getText().toString());
        } catch (NumberFormatException e) { /* Price is 0 */ }

        double distance = TOTAL_DISTANCE;
        if (switchReturnTrip.isChecked()) {
            distance *= 2;
        }

        for (Vehicle vehicle : vehicleList) {
            if (vehicle.getQuantity() > 0 && vehicle.getMileage() > 0) {
                double fuelNeeded = (distance / vehicle.getMileage()) * vehicle.getQuantity();
                transportTotal += fuelNeeded * fuelPrice;
            }
        }

        // 2. Food Cost
        int restaurantIndex = spinnerRestaurant.getSelectedItemPosition();
        int foodPrefIndex = (rgFoodPref.getCheckedRadioButtonId() == R.id.rb_veg) ? 0 : (rgFoodPref.getCheckedRadioButtonId() == R.id.rb_nonveg) ? 1 : 2;
        double foodTotal = FOOD_COSTS[restaurantIndex][foodPrefIndex] * peopleCount * dayCount;

        // 3. Hotel Cost
        int hotelIndex = spinnerHotel.getSelectedItemPosition();
        double hotelTotal = HOTEL_COSTS[hotelIndex] * dayCount;

        // 4. Medical Cost
        double medicalTotal = switchMedical.isChecked() ? MEDICAL_COST_PER_PERSON * peopleCount : 0;

        // 5. Other Expenses
        double otherTotal = 0;
        try {
            otherTotal = Double.parseDouble(etOtherExpenses.getText().toString());
        } catch (NumberFormatException e) { /* 0 if empty */ }

        // 6. Final Calculation
        double totalBudget = transportTotal + foodTotal + hotelTotal + medicalTotal + otherTotal;

        // Update Summary UI
        NumberFormat currencyFormat = NumberFormat.getCurrencyInstance(new Locale("en", "IN"));
        String summary = "Transport: " + currencyFormat.format(transportTotal) + "\n"
                + "Food: " + currencyFormat.format(foodTotal) + "\n"
                + "Hotel: " + currencyFormat.format(hotelTotal) + "\n"
                + "Medical/Other: " + currencyFormat.format(medicalTotal + otherTotal) + "\n\n"
                + "Total Budget: " + currencyFormat.format(totalBudget);
        tvBudgetSummary.setText(summary);
    }
}