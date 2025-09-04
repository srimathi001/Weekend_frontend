package com.example.weekend.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.example.weekend.R;

public class FavPhotosFragment extends Fragment {
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        // For now, this just shows a placeholder message.
        TextView textView = new TextView(getContext());
        textView.setText("Favorite photos will appear here.");
        textView.setGravity(android.view.Gravity.CENTER);
        return textView;
    }
}