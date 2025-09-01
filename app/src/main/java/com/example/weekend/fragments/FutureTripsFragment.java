package com.example.weekend.fragments;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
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

// --- IMPORTANT: Step 1 - Implement the listener interface ---
public class FutureTripsFragment extends Fragment implements TripListAdapter.OnTripInteractionListener {

    private ArrayList<Trip> futureTrips;
    private TripListAdapter adapter;
    private ActivityResultLauncher<Intent> tripDetailLauncher;

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // --- IMPORTANT: Step 2 - Register for the activity result ---
        tripDetailLauncher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                result -> {
                    if (result.getResultCode() == Activity.RESULT_OK && result.getData() != null) {
                        // Get the position of the deleted trip
                        int deletedPosition = result.getData().getIntExtra("DELETED_TRIP_POSITION", -1);
                        if (deletedPosition != -1) {
                            // Remove the trip from the list
                            futureTrips.remove(deletedPosition);
                            // Notify the adapter that an item was removed
                            adapter.notifyItemRemoved(deletedPosition);
                        }
                    }
                });
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_trip_list, container, false);
        RecyclerView recyclerView = view.findViewById(R.id.recycler_view_trip_list);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        futureTrips = new ArrayList<>();
        futureTrips.add(new Trip("Trip to Bali", "Dec 25, 2025", R.drawable.bali, TripActivity.TYPE_FUTURE));
        futureTrips.add(new Trip("Weekend in the Mountains", "Feb 10, 2026", R.drawable.moutain, TripActivity.TYPE_FUTURE));
        futureTrips.add(new Trip("City Exploration", "Mar 5, 2026", R.drawable.city, TripActivity.TYPE_FUTURE));

        // --- IMPORTANT: Step 3 - Pass 'this' as the listener to the adapter ---
        adapter = new TripListAdapter(futureTrips, this);
        recyclerView.setAdapter(adapter);

        return view;
    }

    // --- IMPORTANT: Step 4 - Implement the interface method ---
    @Override
    public void onViewDetailsClicked(Trip trip, int position) {
        Intent intent = new Intent(getActivity(), TripDetailActivity.class);
        intent.putExtra("TRIP_DETAILS", trip);
        intent.putExtra("TRIP_POSITION", position); // Pass the position
        tripDetailLauncher.launch(intent); // Launch the activity for a result
    }
}