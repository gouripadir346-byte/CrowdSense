package com.example.crowdsense;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class CampusCrowdAdapter
        extends RecyclerView.Adapter<CampusCrowdAdapter.CrowdViewHolder> {

    private final Context context;
    private final ArrayList<CollegeCrowd> crowdList;


    // =====================================================
    // CONSTRUCTOR
    // =====================================================

    public CampusCrowdAdapter(
            Context context,
            ArrayList<CollegeCrowd> crowdList) {

        this.context = context;
        this.crowdList = crowdList;
    }


    // =====================================================
    // CREATE VIEW HOLDER
    // =====================================================

    @NonNull
    @Override
    public CrowdViewHolder onCreateViewHolder(
            @NonNull ViewGroup parent,
            int viewType) {

        View view = LayoutInflater.from(context).inflate(
                R.layout.item_campus_crowd,
                parent,
                false
        );

        return new CrowdViewHolder(view);
    }


    // =====================================================
    // BIND DATA
    // =====================================================

    @Override
    public void onBindViewHolder(
            @NonNull CrowdViewHolder holder,
            int position) {

        CollegeCrowd crowd = crowdList.get(position);


        // =================================================
        // LOCATION NAME
        // =================================================

        holder.txtLocationName.setText(
                crowd.getLocationName()
        );


        // =================================================
        // PEOPLE COUNT
        // =================================================

        holder.txtPeople.setText(
                crowd.getPeopleCount() + " people detected"
        );


        // =================================================
        // LIVE MONITORING
        // =================================================

        holder.txtLastUpdated.setText(
                "Live monitoring"
        );


        // =================================================
        // CROWD STATUS
        // =================================================

        String status = crowd.getCrowdStatus();

        if (status == null ||
                status.trim().isEmpty()) {

            status = "UNKNOWN";
        }

        status = status.trim().toUpperCase();

        holder.txtStatus.setText(status);


        // =================================================
        // GET STATUS COLOR
        // =================================================

        int backgroundColor;

        switch (status) {

            case "HIGH":

                // RED
                backgroundColor =
                        Color.parseColor("#E53935");

                break;


            case "MEDIUM":
            case "MODERATE":

                // GOLD / YELLOW
                backgroundColor =
                        Color.parseColor("#D9A520");

                break;


            case "LOW":

                // GREEN
                backgroundColor =
                        Color.parseColor("#7BAA25");

                break;


            case "EMPTY":

                // GREY
                backgroundColor =
                        Color.parseColor("#9E9E9E");

                break;


            default:

                // DARK GREY
                backgroundColor =
                        Color.parseColor("#757575");

                break;
        }


        // =================================================
        // CREATE ROUNDED PILL
        // =================================================

        GradientDrawable roundedBackground =
                new GradientDrawable();

        roundedBackground.setShape(
                GradientDrawable.RECTANGLE
        );

        roundedBackground.setColor(
                backgroundColor
        );


        // Very rounded corners
        roundedBackground.setCornerRadius(
                100f
        );


        // Apply background
        holder.txtStatus.setBackground(
                roundedBackground
        );


        // =================================================
        // STATUS TEXT
        // =================================================

        holder.txtStatus.setTextColor(
                Color.WHITE
        );

        holder.txtStatus.setGravity(
                android.view.Gravity.CENTER
        );


        // =================================================
        // LOCATION IMAGE
        // =================================================

        holder.imgLocation.setImageResource(
                crowd.getImageResource()
        );


        // =================================================
        // CARD CLICK
        // =================================================

        holder.itemView.setOnClickListener(v -> {

            Intent intent = new Intent(
                    context,
                    CrowdDetailsActivity.class
            );


            // Location name
            intent.putExtra(
                    "locationName",
                    crowd.getLocationName()
            );


            // Description
            intent.putExtra(
                    "description",
                    crowd.getDescription()
            );


            // People count
            intent.putExtra(
                    "peopleCount",
                    crowd.getPeopleCount()
            );


            // Crowd status
            intent.putExtra(
                    "crowdStatus",
                    crowd.getCrowdStatus()
            );


            // Image resource
            intent.putExtra(
                    "imageResource",
                    crowd.getImageResource()
            );


            context.startActivity(intent);
        });
    }


    // =====================================================
    // ITEM COUNT
    // =====================================================

    @Override
    public int getItemCount() {

        return crowdList.size();
    }


    // =====================================================
    // VIEW HOLDER
    // =====================================================

    public static class CrowdViewHolder
            extends RecyclerView.ViewHolder {

        ImageView imgLocation;

        TextView txtLocationName;
        TextView txtPeople;
        TextView txtLastUpdated;
        TextView txtStatus;


        public CrowdViewHolder(
                @NonNull View itemView) {

            super(itemView);


            imgLocation =
                    itemView.findViewById(
                            R.id.imgCrowdLocation
                    );


            txtLocationName =
                    itemView.findViewById(
                            R.id.txtCrowdLocationName
                    );


            txtPeople =
                    itemView.findViewById(
                            R.id.txtCrowdPeople
                    );


            txtLastUpdated =
                    itemView.findViewById(
                            R.id.txtLastUpdated
                    );


            txtStatus =
                    itemView.findViewById(
                            R.id.txtCrowdStatus
                    );
        }
    }
}