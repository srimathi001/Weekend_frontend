package com.example.weekend.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.example.weekend.R;
import com.example.weekend.RetrofitClient;
import com.example.weekend.models.PlaceImage; // Import the new PlaceImage class
import java.util.List;

public class ImageSliderAdapter extends RecyclerView.Adapter<ImageSliderAdapter.ViewHolder> {
    private final Context context;
    // --- START: UPDATED PART ---
    // Changed the list type from List<String> to List<PlaceImage>
    private final List<PlaceImage> images;

    public ImageSliderAdapter(Context context, List<PlaceImage> images) {
        this.context = context;
        this.images = images;
    }
    // --- END: UPDATED PART ---

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_image_slider, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        // --- START: UPDATED PART ---
        // 1. Get the PlaceImage object for the current position.
        PlaceImage image = images.get(position);

        // 2. Get the URL string from the object and build the full URL.
        String imageUrl = RetrofitClient.BASE_URL + image.getImageUrl();

        // 3. Load the image using Glide (this part remains the same).
        Glide.with(context)
                .load(imageUrl)
                .centerCrop()
                .placeholder(R.drawable.default_placeholder) // Using the placeholder we made earlier
                .error(R.drawable.default_placeholder)       // Show placeholder on error
                .into(holder.imageView);
        // --- END: UPDATED PART ---
    }

    @Override
    public int getItemCount() {
        // --- START: UPDATED PART ---
        // Added a null check to prevent crashes if the list is missing
        return images != null ? images.size() : 0;
        // --- END: UPDATED PART ---
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView imageView;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            imageView = itemView.findViewById(R.id.slider_image_view);
        }
    }
}