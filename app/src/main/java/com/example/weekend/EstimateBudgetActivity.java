package com.example.weekend;

import android.app.DatePickerDialog; // Import DatePickerDialog
import android.content.Intent;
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
import com.google.android.material.switchmaterial.SwitchMaterial;
import java.text.NumberFormat;
import java.text.SimpleDateFormat; // Import SimpleDateFormat
import java.util.Calendar; // Import Calendar
import java.util.Locale;
import java.util.concurrent.TimeUnit; // Import TimeUnit

public class EstimateBudgetActivity extends AppCompatActivity {

    private int peopleCount = 2;
    private int dayCount = 1;

    // UI Components
    private TextView tvPeopleCount, tvDayCount, tvTransportCost, tvFoodCost, tvHotelCost, tvTotalBudget;
    private Spinner spinnerTransport, spinnerRestaurant, spinnerHotel;
    private RadioGroup rgFoodPref;
    private EditText etOtherExpenses, etFromDate, etToDate; // Added EditTexts for dates
    private SwitchMaterial switchMedical;

    // --- Cost Constants ---
    private final double[] TRANSPORT_COSTS = {500, 300, 4000}; // Train, Bus, Flight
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
        setContentView(R.layout.activity_estimate_budget);

        setupToolbar();
        findViews();
        setupCounters();
        setupDatePickers(); // New method call
        setupSpinners();
        setupListeners();
        calculateBudget(); // Perform initial calculation on load
    }

    private void setupToolbar() {
        Toolbar toolbar = findViewById(R.id.toolbar_budget);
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

        // --- NEW: Find Date EditTexts ---
        etFromDate = findViewById(R.id.et_from_date);
        etToDate = findViewById(R.id.et_to_date);

        // Spinners and RadioGroup
        spinnerTransport = findViewById(R.id.spinner_transport);
        spinnerRestaurant = findViewById(R.id.spinner_restaurant_type);
        spinnerHotel = findViewById(R.id.spinner_hotel_type);
        rgFoodPref = findViewById(R.id.rg_food_pref);

        // TextViews for costs
        tvTransportCost = findViewById(R.id.tv_transport_cost);
        tvFoodCost = findViewById(R.id.tv_food_cost);
        tvHotelCost = findViewById(R.id.tv_hotel_cost);
        tvTotalBudget = findViewById(R.id.tv_total_budget);

        // Other inputs
        switchMedical = findViewById(R.id.switch_medical);
        etOtherExpenses = findViewById(R.id.et_other_expenses);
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

    // --- NEW: Method to set up date pickers ---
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
            calculateDaysFromDates(); // Recalculate days after setting a date
        }, calendar.get(Calendar.YEAR), calendar.get(Calendar.MONTH), calendar.get(Calendar.DAY_OF_MONTH));
        datePickerDialog.show();
    }

    private void calculateDaysFromDates() {
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy", Locale.US);
        try {
            // Ensure both dates are selected before calculating
            if (!etFromDate.getText().toString().isEmpty() && !etToDate.getText().toString().isEmpty()) {
                long fromDateMillis = sdf.parse(etFromDate.getText().toString()).getTime();
                long toDateMillis = sdf.parse(etToDate.getText().toString()).getTime();

                if (toDateMillis > fromDateMillis) {
                    long diff = toDateMillis - fromDateMillis;
                    dayCount = (int) TimeUnit.DAYS.convert(diff, TimeUnit.MILLISECONDS);
                    if (dayCount == 0) dayCount = 1; // Minimum 1 day
                    tvDayCount.setText(String.valueOf(dayCount));
                    calculateBudget(); // Recalculate total budget
                }
            }
        } catch (Exception e) {
            // Ignore parse exceptions if dates are not fully entered
        }
    }

    private void setupSpinners() {
        // Setup for Transport Spinner
        ArrayAdapter<CharSequence> transportAdapter = ArrayAdapter.createFromResource(this, R.array.transport_options, android.R.layout.simple_spinner_item);
        transportAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerTransport.setAdapter(transportAdapter);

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
        // Generic listener for all spinners to recalculate on change
        AdapterView.OnItemSelectedListener recalculateListener = new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                calculateBudget();
            }
            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        };

        spinnerTransport.setOnItemSelectedListener(recalculateListener);
        spinnerRestaurant.setOnItemSelectedListener(recalculateListener);
        spinnerHotel.setOnItemSelectedListener(recalculateListener);

        // Listener for food preference RadioGroup
        rgFoodPref.setOnCheckedChangeListener((group, checkedId) -> calculateBudget());

        // Listener for medical switch
        switchMedical.setOnCheckedChangeListener((buttonView, isChecked) -> calculateBudget());

        // Listener for "Other Expenses" to recalculate as the user types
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

        // Listeners for bottom buttons
        Button btnAddToTrip = findViewById(R.id.btn_add_to_trip);
        btnAddToTrip.setOnClickListener(v -> {
            Toast.makeText(this, "Budget added to trip!", Toast.LENGTH_SHORT).show();
        });

        Button btnOwnTransport = findViewById(R.id.btn_calculate_own_transport);
        btnOwnTransport.setOnClickListener(v -> {
            Intent intent = new Intent(EstimateBudgetActivity.this, EstimateOwnbudgetActivity.class);
            startActivity(intent);
        });
    }

    private void calculateBudget() {
        // 1. Transport Cost
        int transportIndex = spinnerTransport.getSelectedItemPosition();
        double transportCostPerPerson = TRANSPORT_COSTS[transportIndex];
        double transportTotal = transportCostPerPerson * peopleCount;

        // 2. Food Cost
        int restaurantIndex = spinnerRestaurant.getSelectedItemPosition();
        int foodPrefIndex = getFoodPrefIndex();
        double foodCostPerPersonPerDay = FOOD_COSTS[restaurantIndex][foodPrefIndex];
        double foodTotal = foodCostPerPersonPerDay * peopleCount * dayCount;

        // 3. Hotel Cost
        int hotelIndex = spinnerHotel.getSelectedItemPosition();
        double hotelCostPerNight = HOTEL_COSTS[hotelIndex];
        double hotelTotal = hotelCostPerNight * dayCount;

        // 4. Medical Cost
        double medicalTotal = switchMedical.isChecked() ? MEDICAL_COST_PER_PERSON * peopleCount : 0;

        // 5. Other Expenses
        double otherTotal = 0;
        try {
            otherTotal = Double.parseDouble(etOtherExpenses.getText().toString());
        } catch (NumberFormatException e) {
            // This will be 0 if the EditText is empty
        }

        // 6. Final Calculation
        double totalBudget = transportTotal + foodTotal + hotelTotal + medicalTotal + otherTotal;

        // Update UI with calculated values
        NumberFormat currencyFormat = NumberFormat.getCurrencyInstance(new Locale("en", "IN"));
        tvTransportCost.setText(currencyFormat.format(transportCostPerPerson) + " per person");
        tvFoodCost.setText(currencyFormat.format(foodCostPerPersonPerDay) + " per person / day");
        tvHotelCost.setText(currencyFormat.format(hotelCostPerNight) + " per day");
        tvTotalBudget.setText(currencyFormat.format(totalBudget));
    }

    private int getFoodPrefIndex() {
        int selectedId = rgFoodPref.getCheckedRadioButtonId();
        if (selectedId == R.id.rb_veg) {
            return 0;
        } else if (selectedId == R.id.rb_nonveg) {
            return 1;
        } else { // rb_combo
            return 2;
        }
    }
}