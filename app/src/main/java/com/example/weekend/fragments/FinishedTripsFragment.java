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

public class FinishedTripsFragment extends Fragment {

    private RecyclerView recyclerView;
    private TripListAdapter adapter;
    private ArrayList<Trip> finishedTripList;

    public FinishedTripsFragment() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_finished_trips, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        recyclerView = view.findViewById(R.id.finished_trips_recycler_view);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        loadSampleData();

        adapter = new TripListAdapter(getActivity(), finishedTripList);
        recyclerView.setAdapter(adapter);
    }

    private void loadSampleData() {
        finishedTripList = new ArrayList<>();
        // TODO: Replace with your actual data fetching logic.
        Trip finishedTrip = new Trip();
        finishedTrip.setTitle("Weekend in the Mountains");
        // --- UPDATED: Using the correct date methods ---
        finishedTrip.setFromDate("Feb 10, 2025");
        finishedTrip.setToDate("Feb 12, 2025");
        finishedTrip.setStatus("COMPLETED");
        finishedTrip.setImageUrl("https://images.unsplash.com/photo-1551632811-561732d1e306");

        finishedTripList.add(finishedTrip);
    }
}