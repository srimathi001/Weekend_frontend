package com.example.weekend.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RatingBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.weekend.R;
import com.example.weekend.models.Review;
import java.util.List;

public class ReviewAdapter extends RecyclerView.Adapter<ReviewAdapter.ReviewViewHolder> {

    private Context context;
    private List<Review> reviewList;

    public ReviewAdapter(Context context, List<Review> reviewList) {
        this.context = context;
        this.reviewList = reviewList;
    }

    @NonNull
    @Override
    public ReviewViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_review, parent, false);
        return new ReviewViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ReviewViewHolder holder, int position) {
        Review review = reviewList.get(position);
        holder.initials.setText(review.getUserInitials());
        holder.userName.setText(review.getUserName());
        holder.date.setText(review.getDate());
        holder.placeName.setText(review.getPlaceName());
        holder.location.setText(review.getLocation());
        holder.reviewText.setText(review.getReviewText());
        holder.ratingBar.setRating(review.getRating());
    }

    @Override
    public int getItemCount() {
        return reviewList.size();
    }

    public void filterList(List<Review> filteredList) {
        this.reviewList = filteredList;
        notifyDataSetChanged();
    }

    public static class ReviewViewHolder extends RecyclerView.ViewHolder {
        TextView initials, userName, date, placeName, location, reviewText;
        RatingBar ratingBar;
        // The buttons are removed from here

        public ReviewViewHolder(@NonNull View itemView) {
            super(itemView);
            initials = itemView.findViewById(R.id.tv_initials);
            userName = itemView.findViewById(R.id.tv_user_name);
            date = itemView.findViewById(R.id.tv_date);
            placeName = itemView.findViewById(R.id.tv_place_name);
            location = itemView.findViewById(R.id.tv_location);
            reviewText = itemView.findViewById(R.id.tv_review_text);
            ratingBar = itemView.findViewById(R.id.rating_bar);
            // The buttons are no longer found here
        }
    }
}