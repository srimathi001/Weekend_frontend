package com.example.weekend.adapters;

import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.weekend.R;
import com.example.weekend.models.Vehicle;
import java.util.List;

public class VehicleAdapter extends RecyclerView.Adapter<VehicleAdapter.VehicleViewHolder> {

    public interface OnVehicleDataChangedListener {
        void onDataChanged();
    }

    private List<Vehicle> vehicleList;
    private Context context;
    private OnVehicleDataChangedListener listener;

    public VehicleAdapter(Context context, List<Vehicle> vehicleList, OnVehicleDataChangedListener listener) {
        this.context = context;
        this.vehicleList = vehicleList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public VehicleViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_vehicle_selection, parent, false);
        return new VehicleViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull VehicleViewHolder holder, int position) {
        Vehicle vehicle = vehicleList.get(position);
        holder.bind(vehicle);
    }

    @Override
    public int getItemCount() {
        return vehicleList.size();
    }

    class VehicleViewHolder extends RecyclerView.ViewHolder {
        ImageView ivIcon;
        TextView tvName, tvCount;
        ImageButton btnMinus, btnPlus;
        LinearLayout detailsLayout;
        EditText etMileage;
        Spinner spinnerFuel;

        public VehicleViewHolder(@NonNull View itemView) {
            super(itemView);
            ivIcon = itemView.findViewById(R.id.iv_vehicle_icon);
            tvName = itemView.findViewById(R.id.tv_vehicle_name);
            tvCount = itemView.findViewById(R.id.tv_vehicle_count);
            btnMinus = itemView.findViewById(R.id.btn_vehicle_minus);
            btnPlus = itemView.findViewById(R.id.btn_vehicle_plus);
            detailsLayout = itemView.findViewById(R.id.layout_vehicle_details);
            etMileage = itemView.findViewById(R.id.et_mileage);
            spinnerFuel = itemView.findViewById(R.id.spinner_fuel_type);
        }

        void bind(Vehicle vehicle) {
            ivIcon.setImageResource(vehicle.getIconResId());
            tvName.setText(vehicle.getName());
            tvCount.setText(String.valueOf(vehicle.getQuantity()));

            ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(context,
                    R.array.fuel_types, android.R.layout.simple_spinner_item);
            adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
            spinnerFuel.setAdapter(adapter);

            if (vehicle.getQuantity() > 0) {
                detailsLayout.setVisibility(View.VISIBLE);
            } else {
                detailsLayout.setVisibility(View.GONE);
            }

            btnMinus.setOnClickListener(v -> {
                if (vehicle.getQuantity() > 0) {
                    vehicle.setQuantity(vehicle.getQuantity() - 1);
                    tvCount.setText(String.valueOf(vehicle.getQuantity()));
                    if (vehicle.getQuantity() == 0) detailsLayout.setVisibility(View.GONE);
                    listener.onDataChanged();
                }
            });

            btnPlus.setOnClickListener(v -> {
                vehicle.setQuantity(vehicle.getQuantity() + 1);
                tvCount.setText(String.valueOf(vehicle.getQuantity()));
                if (vehicle.getQuantity() > 0) detailsLayout.setVisibility(View.VISIBLE);
                listener.onDataChanged();
            });

            etMileage.addTextChangedListener(new TextWatcher() {
                @Override
                public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
                @Override
                public void onTextChanged(CharSequence s, int start, int before, int count) {
                    try {
                        vehicle.setMileage(Double.parseDouble(s.toString()));
                    } catch (NumberFormatException e) {
                        vehicle.setMileage(0);
                    }
                    listener.onDataChanged();
                }
                @Override
                public void afterTextChanged(Editable s) {}
            });

            spinnerFuel.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                    vehicle.setFuelTypeIndex(position);
                    listener.onDataChanged();
                }
                @Override
                public void onNothingSelected(AdapterView<?> parent) {}
            });
        }
    }
}