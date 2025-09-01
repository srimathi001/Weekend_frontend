package com.example.weekend;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class FavoritesAdapter extends RecyclerView.Adapter<FavoritesAdapter.ViewHolder> {

    private final Context context;
    private final List<FavoritePlace> favoritePlaces;

    public FavoritesAdapter(Context context, List<FavoritePlace> favoritePlaces) {
        this.context = context;
        this.favoritePlaces = favoritePlaces;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.favorites_item, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        FavoritePlace place = favoritePlaces.get(position);
        holder.favoriteImage.setImageResource(place.getImageResId());
        holder.favoriteTitle.setText(place.getTitle());
        holder.favoriteDescription.setText(place.getDescription());
        holder.favoriteDistance.setText(place.getDistance());
    }

    @Override
    public int getItemCount() {
        return favoritePlaces.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView favoriteImage;
        TextView favoriteTitle;
        TextView favoriteDescription;
        TextView favoriteDistance;
        ImageView favoriteHeart;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            favoriteImage = itemView.findViewById(R.id.favoriteImage);
            favoriteTitle = itemView.findViewById(R.id.favoriteTitle);
            favoriteDescription = itemView.findViewById(R.id.favoriteDescription);
            favoriteDistance = itemView.findViewById(R.id.favoriteDistance);
            favoriteHeart = itemView.findViewById(R.id.favoritesHeart);
        }
    }
}