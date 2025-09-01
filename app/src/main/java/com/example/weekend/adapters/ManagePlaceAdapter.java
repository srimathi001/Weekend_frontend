package com.example.weekend.adapters;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.weekend.AeditActivity; // Import the AeditActivity
import com.example.weekend.R;
import com.example.weekend.models.AdminPlace;
import java.util.List;

public class ManagePlaceAdapter extends RecyclerView.Adapter<ManagePlaceAdapter.PlaceViewHolder> {

    private Context context;
    private List<AdminPlace> placeList;

    public ManagePlaceAdapter(Context context, List<AdminPlace> placeList) {
        this.context = context;
        this.placeList = placeList;
    }

    @NonNull
    @Override
    public PlaceViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_place_admin, parent, false);
        return new PlaceViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull PlaceViewHolder holder, int position) {
        AdminPlace place = placeList.get(position);
        holder.tvPlaceName.setText(place.name);
        holder.ivPlaceImage.setImageResource(place.imageResId);

        // --- UPDATED: Edit button functionality ---
        holder.btnEdit.setOnClickListener(v -> {
            // Create an Intent to open the AeditActivity
            Intent intent = new Intent(context, AeditActivity.class);

            // (Optional but recommended) Pass the name of the place to the edit screen
            intent.putExtra("PLACE_NAME", place.name);

            // Start the activity
            context.startActivity(intent);
        });

        holder.btnDelete.setOnClickListener(v -> {
            int currentPosition = holder.getAdapterPosition();
            if (currentPosition != RecyclerView.NO_POSITION) {
                AdminPlace removedPlace = placeList.remove(currentPosition);
                notifyItemRemoved(currentPosition);
                Toast.makeText(context, removedPlace.name + " deleted", Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    public int getItemCount() {
        return placeList.size();
    }

    public void filterList(List<AdminPlace> filteredList) {
        this.placeList = filteredList;
        notifyDataSetChanged();
    }

    public static class PlaceViewHolder extends RecyclerView.ViewHolder {
        ImageView ivPlaceImage;
        TextView tvPlaceName;
        ImageButton btnEdit, btnDelete;

        public PlaceViewHolder(@NonNull View itemView) {
            super(itemView);
            ivPlaceImage = itemView.findViewById(R.id.iv_place_image);
            tvPlaceName = itemView.findViewById(R.id.tv_place_name);
            btnEdit = itemView.findViewById(R.id.btn_edit_place);
            btnDelete = itemView.findViewById(R.id.btn_delete_place);
        }
    }
}