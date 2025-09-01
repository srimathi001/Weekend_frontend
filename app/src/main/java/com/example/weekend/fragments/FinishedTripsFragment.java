package com.example.weekend.fragments;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.weekend.R;
import com.example.weekend.TripActivity;
import com.example.weekend.TripDetailActivity;
import com.example.weekend.adapters.TripListAdapter;
import com.example.weekend.models.Trip;
import java.util.ArrayList;

// Implement the listener interface
public class FinishedTripsFragment extends Fragment implements TripListAdapter.OnTripInteractionListener {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_trip_list, container, false);
        RecyclerView recyclerView = view.findViewById(R.id.recycler_view_trip_list);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        ArrayList<Trip> finishedTrips = new ArrayList<>();
        finishedTrips.add(new Trip("Business Trip to Tokyo", "Jan 15, 2024", R.drawable.tokyo, TripActivity.TYPE_FINISHED));
        finishedTrips.add(new Trip("Sunset Beach Visit", "Aug 22, 2023", R.drawable.sunset, TripActivity.TYPE_FINISHED));

        // Pass 'this' as the listener
        TripListAdapter adapter = new TripListAdapter(finishedTrips, this);
        recyclerView.setAdapter(adapter);
        return view;
    }

    // Implement the method to handle clicks
    @Override
    public void onViewDetailsClicked(Trip trip, int position) {
        Intent intent = new Intent(getActivity(), TripDetailActivity.class);
        intent.putExtra("TRIP_DETAILS", trip);
        startActivity(intent);
    }
}