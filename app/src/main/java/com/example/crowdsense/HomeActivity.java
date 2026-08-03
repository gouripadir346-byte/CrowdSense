package com.example.crowdsense;

import android.content.Intent;
import android.os.Bundle;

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

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        // Nearby Card
        cardNearby = findViewById(R.id.cardNearby);

        cardNearby.setOnClickListener(v -> {
            Intent intent = new Intent(HomeActivity.this, MapActivity.class);
            startActivity(intent);
        });

        // Categories RecyclerView
        recyclerCategories = findViewById(R.id.recyclerCategories);

        recyclerCategories.setLayoutManager(
                new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));

        categoryList = new ArrayList<>();

        categoryList.add(new Category("Main Gate", R.drawable.ic_flood));
        categoryList.add(new Category("Library", R.drawable.ic_flood));
        categoryList.add(new Category("Canteen", R.drawable.ic_flood));
        categoryList.add(new Category("Parking", R.drawable.ic_flood));
        categoryList.add(new Category("Hospital", R.drawable.ic_flood));
        categoryList.add(new Category("Bus Stop", R.drawable.ic_flood));

        categoryAdapter = new CategoryAdapter(categoryList);
        recyclerCategories.setAdapter(categoryAdapter);
    }
}