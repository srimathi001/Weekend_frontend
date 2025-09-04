package com.example.weekend.fragments;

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
import com.example.weekend.adapters.TripListAdapter;
import com.example.weekend.models.Trip;
import java.util.ArrayList;

public class CancelledTripsFragment extends Fragment {

    private RecyclerView recyclerView;
    private TripListAdapter adapter;
    private ArrayList<Trip> cancelledTripList;

    public CancelledTripsFragment() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_cancelled_trips, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        recyclerView = view.findViewById(R.id.cancelled_trips_recycler_view);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        loadSampleData();

        adapter = new TripListAdapter(getActivity(), cancelledTripList);
        recyclerView.setAdapter(adapter);
    }

    private void loadSampleData() {
        cancelledTripList = new ArrayList<>();
        // TODO: Replace with your actual data fetching logic.
        Trip cancelledTrip = new Trip();
        cancelledTrip.setTitle("New York Conference");
        // --- UPDATED: Using the correct date methods ---
        cancelledTrip.setFromDate("Aug 05, 2025");
        cancelledTrip.setToDate("Aug 08, 2025");
        cancelledTrip.setStatus("CANCELLED");
        cancelledTrip.setImageUrl("https://images.unsplash.com/photo-1496442226666-8d4d0e62e6e9");

        cancelledTripList.add(cancelledTrip);
    }
}