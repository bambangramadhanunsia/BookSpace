package com.example.bookspace.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.bookspace.R;
import com.example.bookspace.models.Book;
import com.example.bookspace.models.BookRepository;

import java.util.ArrayList;

public class HomeFragment extends Fragment {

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
                R.layout.fragment_home,
                container,
                false
        );

        TextView tvHomeSubtitle = view.findViewById(R.id.tvHomeSubtitle);
        TextView tvAccessInfo = view.findViewById(R.id.tvAccessInfo);

        TextView tvTotalBooks = view.findViewById(R.id.tvTotalBooks);
        TextView tvAvailableBooks = view.findViewById(R.id.tvAvailableBooks);
        TextView tvBorrowedBooks = view.findViewById(R.id.tvBorrowedBooks);

        if ("Admin".equals(role)) {
            tvHomeSubtitle.setText(
                    "Kelola dan pantau perpustakaan BookSpace."
            );

            tvAccessInfo.setText(
                    "Anda login sebagai Admin. " +
                            "Anda memiliki akses untuk mengelola koleksi buku dan anggota."
            );
        } else {
            tvHomeSubtitle.setText(
                    "Temukan buku dan perluas pengetahuanmu."
            );

            tvAccessInfo.setText(
                    "Anda login sebagai User. " +
                            "Anda dapat melihat katalog dan informasi koleksi buku."
            );
        }

        ArrayList<Book> books = BookRepository.getBooks();

        int totalBooks = books.size();
        int availableBooks = 0;
        int borrowedBooks = 0;

        for (Book book : books) {
            if (book.isAvailable()) {
                availableBooks++;
            } else {
                borrowedBooks++;
            }
        }

        tvTotalBooks.setText(String.valueOf(totalBooks));
        tvAvailableBooks.setText(String.valueOf(availableBooks));
        tvBorrowedBooks.setText(String.valueOf(borrowedBooks));

        return view;
    }
}