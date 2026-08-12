package com.example.crowdsense;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.card.MaterialCardView;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;

public class HomeActivity extends AppCompatActivity {

    private static final String TAG = "CROWD_FIREBASE";

    /*
     * IMPORTANT:
     * This must be the Firebase project containing your
     * crowdsense/data/count data.
     */
    private static final String FIREBASE_URL =
            "https://crowdsense-86dae-default-rtdb.firebaseio.com/";

    // Nearby
    private MaterialCardView cardNearby;

    // Categories
    private RecyclerView recyclerCategories;
    private CategoryAdapter categoryAdapter;
    private ArrayList<Category> categoryList;

    // Trending
    private RecyclerView recyclerTrending;
    private TrendingAdapter trendingAdapter;
    private ArrayList<TrendingPlace> trendingList;

    // Live College Crowd
    private RecyclerView recyclerCollegeCrowd;
    private CampusCrowdAdapter campusCrowdAdapter;
    private ArrayList<CollegeCrowd> collegeCrowdList;

    // Greeting
    private TextView txtHello;

    // Bottom Navigation
    private LinearLayout navHome;
    private LinearLayout navMap;
    private LinearLayout navAlerts;
    private LinearLayout navProfile;

    // Firebase
    private DatabaseReference crowdReference;
    private ValueEventListener crowdListener;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_home);

        // =====================================================
        // GREETING
        // =====================================================

        txtHello = findViewById(R.id.txtHello);

        SharedPreferences preferences =
                getSharedPreferences(
                        "CrowdSense",
                        MODE_PRIVATE
                );

        String name =
                preferences.getString(
                        "name",
                        "User"
                );

        txtHello.setText(
                "Hello, " + name + " 👋"
        );


        // =====================================================
        // NEARBY
        // =====================================================

        cardNearby = findViewById(R.id.cardNearby);

        cardNearby.setOnClickListener(v -> {

            Intent intent =
                    new Intent(
                            HomeActivity.this,
                            MapActivity.class
                    );

            startActivity(intent);
        });


        // =====================================================
        // CATEGORIES
        // =====================================================

        recyclerCategories =
                findViewById(R.id.recyclerCategories);

        recyclerCategories.setLayoutManager(
                new LinearLayoutManager(
                        this,
                        LinearLayoutManager.HORIZONTAL,
                        false
                )
        );

        categoryList = new ArrayList<>();

        categoryList.add(
                new Category(
                        "Main Gate",
                        R.drawable.ic_gate
                )
        );

        categoryList.add(
                new Category(
                        "Canteen",
                        R.drawable.ic_canteen
                )
        );

        categoryList.add(
                new Category(
                        "Parking",
                        R.drawable.ic_parking
                )
        );

        categoryList.add(
                new Category(
                        "Hospital",
                        R.drawable.ic_hospital
                )
        );

        categoryList.add(
                new Category(
                        "Ground",
                        R.drawable.ic_ground
                )
        );

        categoryAdapter =
                new CategoryAdapter(categoryList);

        recyclerCategories.setAdapter(
                categoryAdapter
        );


        // =====================================================
        // TRENDING
        // =====================================================

        recyclerTrending =
                findViewById(R.id.recyclerTrending);

        recyclerTrending.setLayoutManager(
                new LinearLayoutManager(
                        this,
                        LinearLayoutManager.HORIZONTAL,
                        false
                )
        );

        trendingList = new ArrayList<>();

        trendingList.add(
                new TrendingPlace(
                        "MIT-WPU",
                        "Kothrud, Pune",
                        "4.8",
                        "Moderate",
                        R.drawable.mitwpu,
                        18.5179187,
                        73.8148944
                )
        );

        trendingList.add(
                new TrendingPlace(
                        "COEP Technological University",
                        "Shivajinagar, Pune",
                        "4.9",
                        "High",
                        R.drawable.coep,
                        18.5307464,
                        73.8572631
                )
        );

        trendingList.add(
                new TrendingPlace(
                        "PCCOE",
                        "Akurdi, Pune",
                        "4.7",
                        "Low",
                        R.drawable.pccoe,
                        18.6518362,
                        73.7616398
                )
        );

        trendingAdapter =
                new TrendingAdapter(
                        this,
                        trendingList
                );

        recyclerTrending.setAdapter(
                trendingAdapter
        );


        // =====================================================
        // LIVE COLLEGE CROWD
        // =====================================================

        recyclerCollegeCrowd =
                findViewById(
                        R.id.recyclerCollegeCrowd
                );

        recyclerCollegeCrowd.setLayoutManager(
                new LinearLayoutManager(
                        this,
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );

        collegeCrowdList = new ArrayList<>();


        // =====================================================
        // C BUILDING
        // =====================================================

        collegeCrowdList.add(
                new CollegeCrowd(
                        "C Building",
                        "Academic Block",
                        0,
                        "LOADING",
                        R.drawable.cbuilding
                )
        );


        // =====================================================
        // GATE NUMBER 1
        // =====================================================

        collegeCrowdList.add(
                new CollegeCrowd(
                        "Gate Number 1",
                        "Main Entrance",
                        68,
                        "HIGH",
                        R.drawable.gate1
                )
        );


        // =====================================================
        // CANTEEN
        // =====================================================

        collegeCrowdList.add(
                new CollegeCrowd(
                        "Canteen",
                        "College Campus",
                        35,
                        "LOW",
                        R.drawable.canteen
                )
        );


        // =====================================================
        // ADAPTER
        // =====================================================

        campusCrowdAdapter =
                new CampusCrowdAdapter(
                        this,
                        collegeCrowdList
                );

        recyclerCollegeCrowd.setAdapter(
                campusCrowdAdapter
        );


        // =====================================================
        // FIREBASE
        // =====================================================

        loadCrowdData();


        // =====================================================
        // BOTTOM NAVIGATION
        // =====================================================

        navHome = findViewById(R.id.navHome);
        navMap = findViewById(R.id.navMap);
        navAlerts = findViewById(R.id.navAlerts);
        navProfile = findViewById(R.id.navProfile);


        navHome.setOnClickListener(v -> {
            // Already on Home
        });


        navMap.setOnClickListener(v -> {

            startActivity(
                    new Intent(
                            HomeActivity.this,
                            MapActivity.class
                    )
            );
        });


        navAlerts.setOnClickListener(v -> {

            startActivity(
                    new Intent(
                            HomeActivity.this,
                            AlertsActivity.class
                    )
            );
        });


        navProfile.setOnClickListener(v -> {

            startActivity(
                    new Intent(
                            HomeActivity.this,
                            ProfileActivity.class
                    )
            );
        });
    }


    // =====================================================
    // FIREBASE
    // =====================================================

    private void loadCrowdData() {

        Log.d(TAG, "Starting Firebase...");

        FirebaseDatabase database =
                FirebaseDatabase.getInstance(
                        FIREBASE_URL
                );

        database.goOnline();

        /*
         * Firebase path:
         *
         * crowdsense
         *      └── data
         *           ├── count
         *           ├── status
         *           └── lastEvent
         */

        crowdReference =
                database
                        .getReference()
                        .child("crowdsense")
                        .child("data");

        Log.d(
                TAG,
                "Firebase path = " +
                        crowdReference.toString()
        );


        crowdListener =
                new ValueEventListener() {

                    @Override
                    public void onDataChange(
                            @NonNull DataSnapshot snapshot) {

                        Log.d(
                                TAG,
                                "Firebase data received: " +
                                        snapshot
                        );


                        // =================================================
                        // DATA DOES NOT EXIST
                        // =================================================

                        if (!snapshot.exists()) {

                            Log.e(
                                    TAG,
                                    "No data at /crowdsense/data"
                            );

                            Toast.makeText(
                                    HomeActivity.this,
                                    "No Firebase data found",
                                    Toast.LENGTH_LONG
                            ).show();

                            return;
                        }


                        // =================================================
                        // COUNT
                        // =================================================

                        int crowdCount = 0;

                        DataSnapshot countSnapshot =
                                snapshot.child("count");

                        if (countSnapshot.exists()) {

                            Object value =
                                    countSnapshot.getValue();

                            Log.d(
                                    TAG,
                                    "Raw count = " + value
                            );

                            if (value != null) {

                                try {

                                    crowdCount =
                                            Integer.parseInt(
                                                    value.toString()
                                            );

                                } catch (Exception e) {

                                    Log.e(
                                            TAG,
                                            "Count conversion error",
                                            e
                                    );
                                }
                            }
                        }


                        // =================================================
                        // STATUS
                        // =================================================

                        String crowdStatus =
                                snapshot
                                        .child("status")
                                        .getValue(
                                                String.class
                                        );

                        if (crowdStatus == null ||
                                crowdStatus.trim().isEmpty()) {

                            crowdStatus =
                                    getStatusFromCount(
                                            crowdCount
                                    );
                        }

                        crowdStatus =
                                crowdStatus
                                        .trim()
                                        .toUpperCase();


                        // =================================================
                        // LAST EVENT
                        // =================================================

                        String lastEvent =
                                snapshot
                                        .child("lastEvent")
                                        .getValue(
                                                String.class
                                        );

                        if (lastEvent == null) {
                            lastEvent = "NONE";
                        }


                        // =================================================
                        // LOG
                        // =================================================

                        Log.d(
                                TAG,
                                "COUNT = " +
                                        crowdCount
                        );

                        Log.d(
                                TAG,
                                "STATUS = " +
                                        crowdStatus
                        );

                        Log.d(
                                TAG,
                                "LAST EVENT = " +
                                        lastEvent
                        );


                        // =================================================
                        // UPDATE C BUILDING
                        // =================================================

                        if (collegeCrowdList != null &&
                                !collegeCrowdList.isEmpty() &&
                                campusCrowdAdapter != null) {

                            CollegeCrowd cBuilding =
                                    collegeCrowdList.get(0);

                            cBuilding.setPeopleCount(
                                    crowdCount
                            );

                            cBuilding.setCrowdStatus(
                                    crowdStatus
                            );

                            campusCrowdAdapter
                                    .notifyItemChanged(0);

                            Log.d(
                                    TAG,
                                    "C Building updated: " +
                                            crowdCount +
                                            " / " +
                                            crowdStatus
                            );
                        }


                        // =================================================
                        // SUCCESS TOAST
                        // =================================================

                        Toast.makeText(
                                HomeActivity.this,
                                "Live Crowd: " +
                                        crowdCount +
                                        " people",
                                Toast.LENGTH_SHORT
                        ).show();
                    }


                    @Override
                    public void onCancelled(
                            @NonNull DatabaseError error) {

                        Log.e(
                                TAG,
                                "Firebase Error: " +
                                        error.getMessage()
                        );

                        Toast.makeText(
                                HomeActivity.this,
                                "Firebase Error: " +
                                        error.getMessage(),
                                Toast.LENGTH_LONG
                        ).show();
                    }
                };


        crowdReference.addValueEventListener(
                crowdListener
        );
    }


    // =====================================================
    // STATUS
    // =====================================================

    private String getStatusFromCount(int count) {

        if (count == 0) {
            return "EMPTY";

        } else if (count <= 10) {
            return "LOW";

        } else if (count <= 25) {
            return "MEDIUM";

        } else {
            return "HIGH";
        }
    }


    // =====================================================
    // RESUME
    // =====================================================

    @Override
    protected void onResume() {

        super.onResume();

        try {

            FirebaseDatabase
                    .getInstance(FIREBASE_URL)
                    .goOnline();

        } catch (Exception e) {

            Log.e(
                    TAG,
                    "Firebase goOnline error",
                    e
            );
        }
    }


    // =====================================================
    // DESTROY
    // =====================================================

    @Override
    protected void onDestroy() {

        super.onDestroy();

        if (crowdReference != null &&
                crowdListener != null) {

            crowdReference.removeEventListener(
                    crowdListener
            );
        }
    }
}