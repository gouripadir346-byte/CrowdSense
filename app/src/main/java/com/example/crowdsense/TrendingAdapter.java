package com.example.crowdsense;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class TrendingAdapter extends RecyclerView.Adapter<TrendingAdapter.ViewHolder> {

    private final Context context;
    private final List<TrendingPlace> placeList;

    public TrendingAdapter(Context context, List<TrendingPlace> placeList) {
        this.context = context;
        this.placeList = placeList;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(context)
                .inflate(R.layout.item_trending, parent, false);

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {

        TrendingPlace place = placeList.get(position);

        holder.imgPlace.setImageResource(place.getImage());
        holder.txtPlaceName.setText(place.getName());
        holder.txtLocation.setText(place.getLocation());
        holder.txtRating.setText(place.getRating());
        holder.txtCrowd.setText(place.getCrowd());

        holder.itemView.setOnClickListener(v -> {

            Intent intent = new Intent(context, MapActivity.class);

            intent.putExtra("latitude", place.getLatitude());
            intent.putExtra("longitude", place.getLongitude());
            intent.putExtra("placeName", place.getName());

            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return placeList.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {

        ImageView imgPlace;
        TextView txtPlaceName, txtLocation, txtRating, txtCrowd;

        ViewHolder(@NonNull View itemView) {
            super(itemView);

            imgPlace = itemView.findViewById(R.id.imgPlace);
            txtPlaceName = itemView.findViewById(R.id.txtPlaceName);
            txtLocation = itemView.findViewById(R.id.txtLocation);
            txtRating = itemView.findViewById(R.id.txtRating);
            txtCrowd = itemView.findViewById(R.id.txtCrowd);
        }
    }
}