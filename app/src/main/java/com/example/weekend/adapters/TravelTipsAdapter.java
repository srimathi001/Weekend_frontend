package com.example.weekend.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.weekend.R;
import com.example.weekend.models.TravelTip;
import java.util.List;

public class TravelTipsAdapter extends RecyclerView.Adapter<TravelTipsAdapter.ViewHolder> {

    public interface OnTipInteractionListener {
        void onEditClick(int position);
        void onDeleteClick(int position);
    }

    private Context context;
    private List<TravelTip> tipList;
    private OnTipInteractionListener listener;

    public TravelTipsAdapter(Context context, List<TravelTip> tipList, OnTipInteractionListener listener) {
        this.context = context;
        this.tipList = tipList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_travel_tip, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        TravelTip tip = tipList.get(position);
        holder.tvTitle.setText(tip.getTitle());
        holder.tvDate.setText(tip.getDate());
        holder.tvCategory.setText(tip.getCategory());
        holder.tvDescription.setText(tip.getDescription());

        holder.btnEdit.setOnClickListener(v -> listener.onEditClick(position));
        holder.btnDelete.setOnClickListener(v -> listener.onDeleteClick(position));
    }

    @Override
    public int getItemCount() {
        return tipList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvTitle, tvDate, tvCategory, tvDescription;
        ImageButton btnEdit, btnDelete;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTitle = itemView.findViewById(R.id.tv_tip_title);
            tvDate = itemView.findViewById(R.id.tv_tip_date);
            tvCategory = itemView.findViewById(R.id.tv_tip_category);
            tvDescription = itemView.findViewById(R.id.tv_tip_description);
            btnEdit = itemView.findViewById(R.id.btn_edit);
            btnDelete = itemView.findViewById(R.id.btn_delete);
        }
    }
}