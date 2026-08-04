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

    private RecyclerView recyclerCategories;
    private CategoryAdapter categoryAdapter;
    private ArrayList<Category> categoryList;

    private TextView txtHello;

    private LinearLayout navHome;
    private LinearLayout navMap;
    private LinearLayout navAlerts;
    private LinearLayout navProfile;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        // Greeting TextView
        txtHello = findViewById(R.id.txtHello);

        SharedPreferences preferences =
                getSharedPreferences("CrowdSense", MODE_PRIVATE);

        String name = preferences.getString("name", "User");

        txtHello.setText("Hello, " + name + " 👋");

        // Nearby Card
        cardNearby = findViewById(R.id.cardNearby);

        cardNearby.setOnClickListener(v -> {
            Intent intent = new Intent(HomeActivity.this, MapActivity.class);
            startActivity(intent);
        });

        // Categories RecyclerView
        recyclerCategories = findViewById(R.id.recyclerCategories);

        recyclerCategories.setLayoutManager(
                new LinearLayoutManager(this,
                        LinearLayoutManager.HORIZONTAL,
                        false));

        categoryList = new ArrayList<>();

        categoryList.add(new Category("Main Gate", R.drawable.ic_flood));
        categoryList.add(new Category("Library", R.drawable.ic_flood));
        categoryList.add(new Category("Canteen", R.drawable.ic_flood));
        categoryList.add(new Category("Parking", R.drawable.ic_flood));
        categoryList.add(new Category("Hospital", R.drawable.ic_flood));
        categoryList.add(new Category("Bus Stop", R.drawable.ic_flood));

        categoryAdapter = new CategoryAdapter(categoryList);
        recyclerCategories.setAdapter(categoryAdapter);

        // Bottom Navigation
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