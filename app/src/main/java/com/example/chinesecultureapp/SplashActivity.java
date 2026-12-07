package com.example.chinesecultureapp;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;

public class SplashActivity extends AppCompatActivity {

    private static final int SPLASH_DELAY = 3000; // 3 seconds timeout
    private final Handler handler = new Handler();
    private final Runnable goToMain = this::launchMain;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        // Auto-advance after timeout
        handler.postDelayed(goToMain, SPLASH_DELAY);

        // Click anywhere to advance immediately
        findViewById(R.id.splashRoot).setOnClickListener(v -> {
            handler.removeCallbacks(goToMain);
            launchMain();
        });
    }

    private void launchMain() {
        startActivity(new Intent(this, MainActivity.class));
        finish();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        handler.removeCallbacks(goToMain);
    }
}
