package com.example.weekend.adapters;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.example.weekend.AviewtripsActivity;
import com.example.weekend.R;
import com.example.weekend.models.AdminTrip;

import java.util.List;

public class AdminTripAdapter extends RecyclerView.Adapter<AdminTripAdapter.TripViewHolder> {

    private Context context;
    private List<AdminTrip> tripList;

    public AdminTripAdapter(Context context, List<AdminTrip> tripList) {
        this.context = context;
        this.tripList = tripList;
    }

    @NonNull
    @Override
    public TripViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_admin_trip, parent, false);
        return new TripViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull TripViewHolder holder, int position) {
        AdminTrip trip = tripList.get(position);

        holder.tripName.setText(trip.getTripName());
        holder.userName.setText(trip.getUserName());
        holder.location.setText(trip.getLocation());
        holder.dateRange.setText(trip.getDateRange());

        // Reset visibility for view recycling
        holder.completedDetails.setVisibility(View.GONE);
        holder.cancelledDetails.setVisibility(View.GONE);

        switch (trip.getStatus()) {
            case UPCOMING:
                holder.tripStatus.setText("Upcoming");
                holder.tripStatus.setBackgroundResource(R.drawable.chip_background_blue);
                break;
            case COMPLETED:
                holder.tripStatus.setText("Completed");
                holder.tripStatus.setBackgroundResource(R.drawable.chip_background_green);
                holder.completedDetails.setVisibility(View.VISIBLE);
                holder.tvCompletedVisitors.setText("Total Visitors: " + trip.getTotalVisitors());
                holder.tvCompletedTransport.setText("Transport Type: " + trip.getTransportType());
                holder.tvCompletedCost.setText("Cost Summary: $" + trip.getCostSummary());
                break;
            case CANCELLED:
                holder.tripStatus.setText("Cancelled");
                holder.tripStatus.setBackgroundResource(R.drawable.chip_background_red);
                holder.cancelledDetails.setVisibility(View.VISIBLE);
                holder.tvCancelledBy.setText("Cancelled By: " + trip.getCancelledBy());
                holder.tvCancelledReason.setText("Reason: " + trip.getCancelReason());
                break;
        }

        holder.detailsButton.setOnClickListener(v -> {
            Intent intent = new Intent(context, AviewtripsActivity.class);
            intent.putExtra("TRIP_OBJECT", trip);
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return tripList.size();
    }

    public void filterList(List<AdminTrip> filteredList) {
        this.tripList = filteredList;
        notifyDataSetChanged();
    }

    public static class TripViewHolder extends RecyclerView.ViewHolder {
        TextView tripName, tripStatus, userName, location, dateRange;
        TextView tvCompletedVisitors, tvCompletedTransport, tvCompletedCost;
        TextView tvCancelledBy, tvCancelledReason;
        LinearLayout completedDetails, cancelledDetails;
        Button detailsButton;

        public TripViewHolder(@NonNull View itemView) {
            super(itemView);
            tripName = itemView.findViewById(R.id.tv_trip_name);
            tripStatus = itemView.findViewById(R.id.tv_trip_status);
            userName = itemView.findViewById(R.id.tv_user_name);
            location = itemView.findViewById(R.id.tv_location);
            dateRange = itemView.findViewById(R.id.tv_date_range);
            completedDetails = itemView.findViewById(R.id.layout_completed_details);
            cancelledDetails = itemView.findViewById(R.id.layout_cancelled_details);
            detailsButton = itemView.findViewById(R.id.btn_view_details);
            tvCompletedVisitors = itemView.findViewById(R.id.tv_completed_visitors);
            tvCompletedTransport = itemView.findViewById(R.id.tv_completed_transport);
            tvCompletedCost = itemView.findViewById(R.id.tv_completed_cost);
            tvCancelledBy = itemView.findViewById(R.id.tv_cancelled_by);
            tvCancelledReason = itemView.findViewById(R.id.tv_cancelled_reason);
        }
    }
}