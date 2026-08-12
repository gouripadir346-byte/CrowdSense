package com.example.crowdsense;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class CrowdDetailsActivity extends AppCompatActivity {

    private ImageView imgLocation;

    private TextView txtLocationName;
    private TextView txtPeople;
    private TextView txtStatus;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);

        setContentView(
                R.layout.activity_crowd_details
        );

        // =====================================================
        // FIND VIEWS
        // =====================================================

        imgLocation =
                findViewById(
                        R.id.imgLocation
                );

        txtLocationName =
                findViewById(
                        R.id.txtLocationName
                );

        txtPeople =
                findViewById(
                        R.id.txtPeople
                );

        txtStatus =
                findViewById(
                        R.id.txtStatus
                );

        // =====================================================
        // GET DATA FROM CARD
        // =====================================================

        String locationName =
                getIntent().getStringExtra(
                        "locationName"
                );

        String description =
                getIntent().getStringExtra(
                        "description"
                );

        int peopleCount =
                getIntent().getIntExtra(
                        "peopleCount",
                        0
                );

        String crowdStatus =
                getIntent().getStringExtra(
                        "crowdStatus"
                );

        int imageResource =
                getIntent().getIntExtra(
                        "imageResource",
                        R.drawable.cbuilding
                );

        // =====================================================
        // DISPLAY DATA
        // =====================================================

        if (locationName != null) {

            txtLocationName.setText(
                    locationName
            );
        }

        txtPeople.setText(
                peopleCount + " people detected"
        );

        if (crowdStatus == null ||
                crowdStatus.trim().isEmpty()) {

            crowdStatus = "UNKNOWN";
        }

        txtStatus.setText(
                crowdStatus.toUpperCase()
        );

        imgLocation.setImageResource(
                imageResource
        );
    }
}