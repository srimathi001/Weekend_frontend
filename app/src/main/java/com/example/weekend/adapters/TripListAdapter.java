package com.example.weekend.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.weekend.R;
import com.example.weekend.models.Trip;
import java.util.ArrayList;

public class TripListAdapter extends RecyclerView.Adapter<TripListAdapter.TripViewHolder> {

    // --- IMPORTANT: Step 1 - Create an interface ---
    public interface OnTripInteractionListener {
        void onViewDetailsClicked(Trip trip, int position);
    }

    private final ArrayList<Trip> tripList;
    private final OnTripInteractionListener listener; // Listener instance

    // --- IMPORTANT: Step 2 - Update the constructor ---
    public TripListAdapter(ArrayList<Trip> tripList, OnTripInteractionListener listener) {
        this.tripList = tripList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public TripViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_trip, parent, false);
        return new TripViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull TripViewHolder holder, int position) {
        Trip currentTrip = tripList.get(position);

        holder.tripTitle.setText(currentTrip.getTitle());
        holder.tripDate.setText(currentTrip.getDate());
        holder.tripImage.setImageResource(currentTrip.getImageResourceId());

        // --- IMPORTANT: Step 3 - Use the listener ---
        holder.viewDetailsButton.setOnClickListener(v -> {
            if (listener != null) {
                listener.onViewDetailsClicked(currentTrip, position);
            }
        });
    }

    @Override
    public int getItemCount() {
        return tripList.size();
    }

    static class TripViewHolder extends RecyclerView.ViewHolder {
        ImageView tripImage;
        TextView tripTitle;
        TextView tripDate;
        Button viewDetailsButton;

        public TripViewHolder(@NonNull View itemView) {
            super(itemView);
            tripImage = itemView.findViewById(R.id.trip_image);
            tripTitle = itemView.findViewById(R.id.trip_title);
            tripDate = itemView.findViewById(R.id.trip_date);
            viewDetailsButton = itemView.findViewById(R.id.view_details_button);
        }
    }
}