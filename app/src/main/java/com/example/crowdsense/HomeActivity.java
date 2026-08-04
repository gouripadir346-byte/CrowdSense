package com.example.crowdsense;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.card.MaterialCardView;

import java.util.ArrayList;

public class HomeActivity extends AppCompatActivity {

    private MaterialCardView cardNearby;

    // Categories
    private RecyclerView recyclerCategories;
    private CategoryAdapter categoryAdapter;
    private ArrayList<Category> categoryList;

    // Trending Places
    private RecyclerView recyclerTrending;
    private TrendingAdapter trendingAdapter;
    private ArrayList<TrendingPlace> trendingList;

    private TextView txtHello;

    private LinearLayout navHome;
    private LinearLayout navMap;
    private LinearLayout navAlerts;
    private LinearLayout navProfile;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        txtHello = findViewById(R.id.txtHello);

        SharedPreferences preferences =
                getSharedPreferences("CrowdSense", MODE_PRIVATE);

        String name = preferences.getString("name", "User");
        txtHello.setText("Hello, " + name + " 👋");

        // Nearby Card
        cardNearby = findViewById(R.id.cardNearby);
        cardNearby.setOnClickListener(v ->
                startActivity(new Intent(HomeActivity.this, MapActivity.class)));

        // ==========================
        // Categories RecyclerView
        // ==========================
        recyclerCategories = findViewById(R.id.recyclerCategories);

        recyclerCategories.setLayoutManager(
                new LinearLayoutManager(
                        this,
                        LinearLayoutManager.HORIZONTAL,
                        false));

        categoryList = new ArrayList<>();

        categoryList.add(new Category("Main Gate", R.drawable.ic_gate));
        categoryList.add(new Category("Canteen", R.drawable.ic_canteen));
        categoryList.add(new Category("Parking", R.drawable.ic_parking));
        categoryList.add(new Category("Hospital", R.drawable.ic_hospital));
        categoryList.add(new Category("Ground", R.drawable.ic_ground));

        categoryAdapter = new CategoryAdapter(categoryList);
        recyclerCategories.setAdapter(categoryAdapter);

        // ==========================
        // Trending RecyclerView
        // ==========================
        recyclerTrending = findViewById(R.id.recyclerTrending);

        recyclerTrending.setLayoutManager(
                new LinearLayoutManager(
                        this,
                        LinearLayoutManager.HORIZONTAL,
                        false));

        trendingList = new ArrayList<>();

        trendingList.add(new TrendingPlace(
                "MIT-WPU",
                "Kothrud, Pune",
                "4.8",
                "Moderate",
                R.drawable.mitwpu,
                18.520430,
                73.813890
        ));

        trendingList.add(new TrendingPlace(
                "COEP Technological University",
                "Shivajinagar, Pune",
                "4.9",
                "High",
                R.drawable.coep,
                18.529600,
                73.856700
        ));

        trendingList.add(new TrendingPlace(
                "PCCOE",
                "Akurdi, Pune",
                "4.7",
                "Low",
                R.drawable.pccoe,
                18.648950,
                73.761630
        ));

        trendingAdapter = new TrendingAdapter(this, trendingList);
        recyclerTrending.setAdapter(trendingAdapter);

        // ==========================
        // Bottom Navigation
        // ==========================
        navHome = findViewById(R.id.navHome);
        navMap = findViewById(R.id.navMap);
        navAlerts = findViewById(R.id.navAlerts);
        navProfile = findViewById(R.id.navProfile);

        navHome.setOnClickListener(v -> {
            // Already on Home
        });

        navMap.setOnClickListener(v ->
                startActivity(new Intent(HomeActivity.this, MapActivity.class)));

        navAlerts.setOnClickListener(v ->
                startActivity(new Intent(HomeActivity.this, AlertsActivity.class)));

        navProfile.setOnClickListener(v ->
                startActivity(new Intent(HomeActivity.this, ProfileActivity.class)));
    }
}