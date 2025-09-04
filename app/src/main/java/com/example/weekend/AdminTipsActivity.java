package com.example.weekend;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.weekend.adapters.TravelTipsAdapter;
import com.example.weekend.models.TravelTip;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class AdminTipsActivity extends AppCompatActivity implements TravelTipsAdapter.OnTipInteractionListener {

    private RecyclerView recyclerView;
    private TravelTipsAdapter adapter;
    private List<TravelTip> tipList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_travel_tips);

        setupToolbar();
        setupRecyclerView();
        setupClickListeners();
    }

    private void setupToolbar() {
        ImageView backButton = findViewById(R.id.back_button);
        backButton.setOnClickListener(v -> onBackPressed());
    }

    private void setupRecyclerView() {
        recyclerView = findViewById(R.id.recycler_view_tips);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        tipList = new ArrayList<>();
        tipList.add(new TravelTip("Pack light for weekend train travel", "July 10, 2025", "Travel Essentials", "Keep one backpack with essentials..."));
        tipList.add(new TravelTip("Best time to visit beach destinations", "July 9, 2025", "Beach Tips", "Early morning or late afternoon..."));

        adapter = new TravelTipsAdapter(this, tipList, this);
        recyclerView.setAdapter(adapter);
    }

    private void setupClickListeners() {

        Button addTipFooter = findViewById(R.id.btn_add_new_tip);


        addTipFooter.setOnClickListener(v -> showAddEditTipDialog(null, -1));
    }

    @Override
    public void onEditClick(int position) {
        TravelTip tipToEdit = tipList.get(position);
        showAddEditTipDialog(tipToEdit, position);
    }

    @Override
    public void onDeleteClick(int position) {
        new AlertDialog.Builder(this)
                .setTitle("Delete Tip")
                .setMessage("Are you sure you want to delete this tip?")
                .setPositiveButton("Delete", (dialog, which) -> {
                    tipList.remove(position);
                    adapter.notifyItemRemoved(position);
                    Toast.makeText(this, "Tip deleted", Toast.LENGTH_SHORT).show();
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

    private void showAddEditTipDialog(final TravelTip tip, final int position) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        LayoutInflater inflater = getLayoutInflater();
        // This line will now work correctly
        View dialogView = inflater.inflate(R.layout.dialog_add_edit_tip, null);
        builder.setView(dialogView);

        final EditText etTitle = dialogView.findViewById(R.id.et_tip_title);
        final EditText etCategory = dialogView.findViewById(R.id.et_tip_category);
        final EditText etDescription = dialogView.findViewById(R.id.et_tip_description);

        builder.setTitle(tip == null ? "Add New Tip" : "Edit Tip");

        if (tip != null) {
            etTitle.setText(tip.getTitle());
            etCategory.setText(tip.getCategory());
            etDescription.setText(tip.getDescription());
        }

        builder.setPositiveButton(tip == null ? "Add" : "Save", (dialog, which) -> {
            String title = etTitle.getText().toString().trim();
            String category = etCategory.getText().toString().trim();
            String description = etDescription.getText().toString().trim();
            String date = new SimpleDateFormat("MMMM d, yyyy", Locale.getDefault()).format(new Date());

            if (title.isEmpty() || category.isEmpty() || description.isEmpty()) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                return;
            }

            if (position == -1) { // Add new tip
                tipList.add(0, new TravelTip(title, date, category, description));
                adapter.notifyItemInserted(0);
                recyclerView.scrollToPosition(0);
                Toast.makeText(this, "Tip added", Toast.LENGTH_SHORT).show();
            } else { // Edit existing tip
                TravelTip existingTip = tipList.get(position);
                existingTip.setTitle(title);
                existingTip.setCategory(category);
                existingTip.setDescription(description);
                existingTip.setDate(date);
                adapter.notifyItemChanged(position);
                Toast.makeText(this, "Tip updated", Toast.LENGTH_SHORT).show();
            }
        });
        builder.setNegativeButton("Cancel", (dialog, which) -> dialog.dismiss());

        AlertDialog dialog = builder.create();
        dialog.show();
    }
}