package com.example.crowdsense;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class RecentReportAdapter
        extends RecyclerView.Adapter<RecentReportAdapter.ViewHolder> {

    private final List<RecentReport> reportList;

    public RecentReportAdapter(List<RecentReport> reportList) {
        this.reportList = reportList;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(
            @NonNull ViewGroup parent,
            int viewType) {

        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_recent_report, parent, false);

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(
            @NonNull ViewHolder holder,
            int position) {

        RecentReport report = reportList.get(position);

        holder.imgReportPlace.setImageResource(report.getImage());

        holder.txtReportPlace.setText(
                report.getPlaceName()
        );

        holder.txtReportLocation.setText(
                report.getLocation()
        );

        holder.txtReportCrowd.setText(
                report.getCrowd().toUpperCase()
        );

        // Change status background
        String crowd = report.getCrowd().toLowerCase();

        if (crowd.equals("low")) {

            holder.txtReportCrowd.setBackgroundResource(
                    R.drawable.bg_status_low
            );

        } else if (crowd.equals("moderate")) {

            holder.txtReportCrowd.setBackgroundResource(
                    R.drawable.bg_status_medium
            );

        } else if (crowd.equals("high")) {

            holder.txtReportCrowd.setBackgroundResource(
                    R.drawable.bg_status_high
            );
        }
    }

    @Override
    public int getItemCount() {
        return reportList.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {

        ImageView imgReportPlace;
        TextView txtReportPlace;
        TextView txtReportLocation;
        TextView txtUpdated;
        TextView txtReportCrowd;

        ViewHolder(@NonNull View itemView) {
            super(itemView);

            imgReportPlace =
                    itemView.findViewById(R.id.imgReportPlace);

            txtReportPlace =
                    itemView.findViewById(R.id.txtReportPlace);

            txtReportLocation =
                    itemView.findViewById(R.id.txtReportLocation);

            txtUpdated =
                    itemView.findViewById(R.id.txtUpdated);

            txtReportCrowd =
                    itemView.findViewById(R.id.txtReportCrowd);
        }
    }
}