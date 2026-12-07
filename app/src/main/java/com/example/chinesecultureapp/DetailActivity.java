package com.example.chinesecultureapp;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.RatingBar;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class DetailActivity extends AppCompatActivity {

    private static final String PREFS_NAME = "food_ratings";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        // Enable back arrow in action bar
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        int position = getIntent().getIntExtra("position", 0);
        FoodItem item = FoodData.getItems().get(position);

        // Bind views
        ImageView imgDetail  = findViewById(R.id.imgDetail);
        TextView  tvName     = findViewById(R.id.tvName);
        TextView  tvDesc     = findViewById(R.id.tvDesc);
        RatingBar ratingBar  = findViewById(R.id.ratingBar);

        imgDetail.setImageResource(item.getImageResId());
        tvName.setText(getString(item.getNameResId()));
        tvDesc.setText(getString(item.getDescResId()));

        // Load saved rating from SharedPreferences
        SharedPreferences prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);
        float savedRating = prefs.getFloat("rating_" + position, 0f);
        ratingBar.setRating(savedRating);

        // Save rating when user changes it
        ratingBar.setOnRatingBarChangeListener((bar, rating, fromUser) -> {
            if (fromUser) {
                prefs.edit().putFloat("rating_" + position, rating).apply();
            }
        });
    }

    // Handle action bar back button
    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
