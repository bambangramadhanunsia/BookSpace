package com.example.bookspace.fragments;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.bookspace.R;
import com.example.bookspace.activities.LoginActivity;

public class ProfileFragment extends Fragment {

    private String username;
    private String role;

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        if (getArguments() != null) {
            username = getArguments().getString("username", "Pengguna");
            role = getArguments().getString("role", "User");
        }
    }

    @Nullable
    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater,
            @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState
    ) {
        View view = inflater.inflate(
                R.layout.fragment_profile,
                container,
                false
        );

        TextView tvProfileUsername = view.findViewById(R.id.tvProfileUsername);
        TextView tvProfileRole = view.findViewById(R.id.tvProfileRole);
        TextView tvProfileAccess = view.findViewById(R.id.tvProfileAccess);
        Button btnLogout = view.findViewById(R.id.btnLogout);

        tvProfileUsername.setText(username);
        tvProfileRole.setText(role);

        if ("Admin".equals(role)) {
            tvProfileAccess.setText(
                    "Administrator memiliki akses penuh untuk melihat, " +
                            "menambah, mengubah, dan menghapus data buku."
            );
        } else {
            tvProfileAccess.setText(
                    "Pengguna dapat melihat katalog buku dan informasi " +
                            "koleksi perpustakaan."
            );
        }

        btnLogout.setOnClickListener(v -> {
            Intent intent = new Intent(
                    requireActivity(),
                    LoginActivity.class
            );

            intent.setFlags(
                    Intent.FLAG_ACTIVITY_NEW_TASK |
                            Intent.FLAG_ACTIVITY_CLEAR_TASK
            );

            startActivity(intent);
        });

        return view;
    }
}