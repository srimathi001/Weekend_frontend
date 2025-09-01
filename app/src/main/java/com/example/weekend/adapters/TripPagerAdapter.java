package com.example.weekend.adapters;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.example.weekend.fragments.CancelledTripsFragment;
import com.example.weekend.fragments.FinishedTripsFragment;
import com.example.weekend.fragments.FutureTripsFragment;

public class TripPagerAdapter extends FragmentStateAdapter {

    public TripPagerAdapter(@NonNull FragmentActivity fragmentActivity) {
        super(fragmentActivity);
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        switch (position) {
            case 0:
                return new FutureTripsFragment();
            case 1:
                return new CancelledTripsFragment();
            case 2:
                return new FinishedTripsFragment();
            default:
                // Fallback to the first fragment, though this should not be reached.
                return new FutureTripsFragment();
        }
    }

    @Override
    public int getItemCount() {
        return 3; // The total number of tabs/pages
    }
}