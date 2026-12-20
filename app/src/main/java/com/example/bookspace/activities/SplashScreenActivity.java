package com.example.bookspace.activities;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;

import androidx.appcompat.app.AppCompatActivity;

import com.example.bookspace.R;

public class SplashScreenActivity extends AppCompatActivity {

    private final Handler handler = new Handler(Looper.getMainLooper());

    private final Runnable navigateToLogin = () -> {
        startActivity(new Intent(
                SplashScreenActivity.this,
                LoginActivity.class
        ));
        finish();
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash_screen);

        handler.postDelayed(navigateToLogin, 3000);
    }

    @Override
    protected void onDestroy() {
        handler.removeCallbacks(navigateToLogin);
        super.onDestroy();
    }
}