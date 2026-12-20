package com.example.bookspace.activities;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import com.example.bookspace.R;
import com.example.bookspace.fragments.HomeFragment;
import com.example.bookspace.fragments.CatalogFragment;
import com.example.bookspace.fragments.ProfileFragment;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class DashboardActivity extends AppCompatActivity {

    private TextView tvWelcome;
    private TextView tvRole;
    private BottomNavigationView bottomNavigation;

    private String username;
    private String role;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        username = getIntent().getStringExtra("username");
        role = getIntent().getStringExtra("role");

        if (username == null) {
            username = "Pengguna";
        }

        if (role == null) {
            role = "User";
        }

        tvWelcome = findViewById(R.id.tvWelcome);
        tvRole = findViewById(R.id.tvRole);
        bottomNavigation = findViewById(R.id.bottomNavigation);

        tvWelcome.setText("Halo, " + username);
        tvRole.setText(role);

        bottomNavigation.setOnItemSelectedListener(item -> {
            Fragment fragment = null;

            int itemId = item.getItemId();

            if (itemId == R.id.nav_home) {
                fragment = new HomeFragment();
            } else if (itemId == R.id.nav_catalog) {
                fragment = new CatalogFragment();
            } else if (itemId == R.id.nav_profile) {
                fragment = new ProfileFragment();
            }

            if (fragment != null) {
                Bundle args = new Bundle();
                args.putString("username", username);
                args.putString("role", role);
                fragment.setArguments(args);

                getSupportFragmentManager()
                        .beginTransaction()
                        .replace(R.id.fragmentContainer, fragment)
                        .commit();

                return true;
            }

            return false;
        });

        bottomNavigation.setSelectedItemId(R.id.nav_home);
    }
}