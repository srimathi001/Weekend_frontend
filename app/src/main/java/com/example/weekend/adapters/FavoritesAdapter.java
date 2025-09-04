package com.example.weekend.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.weekend.R;
import com.example.weekend.models.FavoritePlace;
import java.util.List;

public class FavoritesAdapter extends RecyclerView.Adapter<FavoritesAdapter.ViewHolder> {

    private Context context;
    private List<FavoritePlace> favoritePlaces;

    public FavoritesAdapter(Context context, List<FavoritePlace> favoritePlaces) {
        this.context = context;
        this.favoritePlaces = favoritePlaces;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_favorite_place, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        FavoritePlace place = favoritePlaces.get(position);
        holder.ivImage.setImageResource(place.getImageResId());
        holder.tvTitle.setText(place.getTitle());
        holder.tvDescription.setText(place.getDescription());
        holder.tvDistance.setText(place.getDistance());
    }

    @Override
    public int getItemCount() {
        return favoritePlaces.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView ivImage;
        TextView tvTitle, tvDescription, tvDistance;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            ivImage = itemView.findViewById(R.id.iv_place_image);
            tvTitle = itemView.findViewById(R.id.tv_place_title);
            tvDescription = itemView.findViewById(R.id.tv_place_description);
            tvDistance = itemView.findViewById(R.id.tv_place_distance);
        }
    }
}