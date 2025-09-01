package com.example.weekend.adapters;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.PopupMenu;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.example.weekend.Averifyprofile;
import com.example.weekend.R;
import com.example.weekend.models.User;

import java.util.List;

public class UserAdapter extends RecyclerView.Adapter<UserAdapter.UserViewHolder> {

    // Interface to notify the activity when a user's status (active/blocked) changes
    public interface OnUserStatusChangedListener {
        void onStatusChanged();
    }

    // Interface to tell the activity to launch the profile screen for a result
    public interface OnViewDetailsClickListener {
        void onViewDetails(User user);
    }

    private Context context;
    private List<User> userList;
    private OnUserStatusChangedListener statusChangedListener;
    private OnViewDetailsClickListener viewDetailsClickListener;

    public UserAdapter(Context context, List<User> userList, OnUserStatusChangedListener statusListener, OnViewDetailsClickListener detailsListener) {
        this.context = context;
        this.userList = userList;
        this.statusChangedListener = statusListener;
        this.viewDetailsClickListener = detailsListener;
    }

    @NonNull
    @Override
    public UserViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_user, parent, false);
        return new UserViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull UserViewHolder holder, int position) {
        User user = userList.get(position);
        holder.tvName.setText(user.name);
        holder.tvEmail.setText(user.email);
        holder.tvInitials.setText(user.initials);

        if (user.isActive) {
            holder.tvStatus.setText("active");
            holder.statusIndicator.getBackground().setTint(ContextCompat.getColor(context, R.color.green));
            holder.tvStatus.setTextColor(ContextCompat.getColor(context, R.color.green));
        } else {
            holder.tvStatus.setText("blocked");
            holder.statusIndicator.getBackground().setTint(ContextCompat.getColor(context, R.color.red_500));
            holder.tvStatus.setTextColor(ContextCompat.getColor(context, R.color.red_500));
        }

        holder.btnMoreOptions.setOnClickListener(v -> {
            PopupMenu popup = new PopupMenu(context, holder.btnMoreOptions);

            if (user.isActive) {
                popup.getMenu().add("Block");
            } else {
                popup.getMenu().add("Activate");
            }
            popup.getMenu().add("View Details");

            popup.setOnMenuItemClickListener(item -> {
                String title = item.getTitle().toString();
                boolean statusWasChanged = false;

                if ("Block".equals(title)) {
                    user.isActive = false;
                    notifyItemChanged(holder.getAdapterPosition());
                    Toast.makeText(context, user.name + " has been blocked.", Toast.LENGTH_SHORT).show();
                    statusWasChanged = true;
                } else if ("Activate".equals(title)) {
                    user.isActive = true;
                    notifyItemChanged(holder.getAdapterPosition());
                    Toast.makeText(context, user.name + " has been activated.", Toast.LENGTH_SHORT).show();
                    statusWasChanged = true;
                } else if ("View Details".equals(title)) {
                    if (viewDetailsClickListener != null) {
                        viewDetailsClickListener.onViewDetails(user);
                    }
                }

                if (statusWasChanged && statusChangedListener != null) {
                    statusChangedListener.onStatusChanged();
                }
                return true;
            });

            popup.show();
        });
    }

    @Override
    public int getItemCount() {
        return userList.size();
    }

    public void filterList(List<User> filteredList) {
        this.userList = filteredList;
        notifyDataSetChanged();
    }

    public static class UserViewHolder extends RecyclerView.ViewHolder {
        TextView tvName, tvEmail, tvInitials, tvStatus;
        View statusIndicator;
        ImageButton btnMoreOptions;

        public UserViewHolder(@NonNull View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tv_user_name);
            tvEmail = itemView.findViewById(R.id.tv_user_email);
            tvInitials = itemView.findViewById(R.id.tv_initials);
            tvStatus = itemView.findViewById(R.id.tv_status);
            statusIndicator = itemView.findViewById(R.id.status_indicator);
            btnMoreOptions = itemView.findViewById(R.id.btn_more_options);
        }
    }
}