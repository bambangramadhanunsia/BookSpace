package com.example.bookspace.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.bookspace.R;

public class LoginActivity extends AppCompatActivity {

    private EditText etUsername;
    private EditText etPassword;
    private Spinner spinnerStatus;
    private Button btnLogin;
    private TextView tvRegister;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        etUsername = findViewById(R.id.etUsername);
        etPassword = findViewById(R.id.etPassword);
        spinnerStatus = findViewById(R.id.spinnerStatus);
        btnLogin = findViewById(R.id.btnLogin);
        tvRegister = findViewById(R.id.tvRegister);

        String[] roles = {"Pilih Status", "Admin", "User"};

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                roles
        );

        adapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );

        spinnerStatus.setAdapter(adapter);

        btnLogin.setOnClickListener(v -> login());

        tvRegister.setOnClickListener(v -> {
            Intent intent = new Intent(
                    LoginActivity.this,
                    RegisterActivity.class
            );
            startActivity(intent);
        });
    }

    private void login() {
        String username = etUsername.getText().toString().trim();
        String password = etPassword.getText().toString().trim();
        String role = spinnerStatus.getSelectedItem().toString();

        if (username.isEmpty() || password.isEmpty()) {
            Toast.makeText(
                    this,
                    "Username dan password wajib diisi",
                    Toast.LENGTH_SHORT
            ).show();
            return;
        }

        if (role.equals("Pilih Status")) {
            Toast.makeText(
                    this,
                    "Silakan pilih status terlebih dahulu",
                    Toast.LENGTH_SHORT
            ).show();
            return;
        }

        boolean validAdmin = username.equals("admin")
                && password.equals("admin123")
                && role.equals("Admin");

        boolean validUser = username.equals("user")
                && password.equals("user123")
                && role.equals("User");


        if (validAdmin || validUser) {
            Intent intent = new Intent(
                    LoginActivity.this,
                    DashboardActivity.class
            );

            intent.putExtra("username", username);
            intent.putExtra("role", role);

            startActivity(intent);
            finish();
        } else {
            Toast.makeText(
                    this,
                    "Username, password, atau status salah",
                    Toast.LENGTH_SHORT
            ).show();
        }
    }
}