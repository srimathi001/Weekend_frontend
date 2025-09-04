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

public class FutureTripsFragment extends Fragment {

    private RecyclerView recyclerView;
    private TripListAdapter adapter;
    private ArrayList<Trip> futureTripList;

    public FutureTripsFragment() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_future_trips, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        recyclerView = view.findViewById(R.id.future_trips_recycler_view);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        loadSampleData();

        adapter = new TripListAdapter(getActivity(), futureTripList);
        recyclerView.setAdapter(adapter);
    }

    private void loadSampleData() {
        futureTripList = new ArrayList<>();
        // TODO: Replace with your actual data fetching logic.
        Trip futureTrip = new Trip();
        futureTrip.setTitle("Trip to Bali");
        // --- UPDATED: Using the correct date methods ---
        futureTrip.setFromDate("Dec 25, 2025");
        futureTrip.setToDate("Dec 30, 2025");
        futureTrip.setStatus("FUTURE");
        futureTrip.setImageUrl("https://images.unsplash.com/photo-1577717903315-1691ae25ab3f");

        futureTripList.add(futureTrip);
    }
}