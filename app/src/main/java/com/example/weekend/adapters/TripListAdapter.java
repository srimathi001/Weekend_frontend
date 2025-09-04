package com.example.weekend.adapters;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.weekend.CancelledTripDetailsActivity;
import com.example.weekend.CompletedTripDetailsActivity;
import com.example.weekend.FutureTripDetailsActivity;
import com.example.weekend.R;
import com.example.weekend.models.Trip;

import java.util.ArrayList;

public class TripListAdapter extends RecyclerView.Adapter<TripListAdapter.TripViewHolder> {

    private final Context context;
    private final ArrayList<Trip> tripList;

    public TripListAdapter(Context context, ArrayList<Trip> tripList) {
        this.context = context;
        this.tripList = tripList;
    }

    @NonNull
    @Override
    public TripViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_trip_card, parent, false);
        return new TripViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull TripViewHolder holder, int position) {
        Trip currentTrip = tripList.get(position);

        holder.tripTitle.setText(currentTrip.getTitle());
        String dateRange = currentTrip.getFromDate() + " - " + currentTrip.getToDate();
        holder.tripDates.setText(dateRange);

        Glide.with(context)
                .load(currentTrip.getImageUrl())
                .placeholder(R.drawable.japan)
                .error(R.drawable.image_error)
                .into(holder.tripImage);

        holder.viewDetailsButton.setOnClickListener(view -> {
            Intent intent;
            switch (currentTrip.getStatus()) {
                case "COMPLETED":
                    intent = new Intent(context, CompletedTripDetailsActivity.class);
                    break;
                case "CANCELLED":
                    intent = new Intent(context, CancelledTripDetailsActivity.class);
                    break;
                case "FUTURE":
                default:
                    intent = new Intent(context, FutureTripDetailsActivity.class);
                    break;
            }
            intent.putExtra("TRIP_DATA", currentTrip);
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return tripList.size();
    }

    public static class TripViewHolder extends RecyclerView.ViewHolder {
        ImageView tripImage;
        TextView tripTitle, tripDates;
        Button viewDetailsButton;

        public TripViewHolder(@NonNull View itemView) {
            super(itemView);
            tripImage = itemView.findViewById(R.id.trip_image);
            tripTitle = itemView.findViewById(R.id.trip_title);
            tripDates = itemView.findViewById(R.id.trip_dates);
            viewDetailsButton = itemView.findViewById(R.id.view_details_button);
        }
    }
}