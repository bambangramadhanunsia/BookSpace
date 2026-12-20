package com.example.bookspace.fragments;

import android.app.AlertDialog;
import android.os.Bundle;
import android.text.InputType;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.bookspace.R;
import com.example.bookspace.adapters.BookAdapter;
import com.example.bookspace.models.Book;
import com.example.bookspace.models.BookRepository;

import java.util.ArrayList;

public class CatalogFragment extends Fragment {

    private ArrayList<Book> books;
    private BookAdapter adapter;
    private boolean isAdmin;

    @Nullable
    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater,
            @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState
    ) {
        View view = inflater.inflate(
                R.layout.fragment_catalog,
                container,
                false
        );

        String role = "User";

        if (getArguments() != null) {
            role = getArguments().getString("role", "User");
        }

        isAdmin = "Admin".equals(role);

        books = BookRepository.getBooks();

        RecyclerView rvBooks = view.findViewById(R.id.rvBooks);
        Button btnAddBook = view.findViewById(R.id.btnAddBook);

        rvBooks.setLayoutManager(new LinearLayoutManager(requireContext()));

        adapter = new BookAdapter(
                books,
                isAdmin,
                new BookAdapter.BookActionListener() {
                    @Override
                    public void onEdit(Book book, int position) {
                        showBookDialog(book, position);
                    }

                    @Override
                    public void onDelete(Book book, int position) {
                        deleteBook(book, position);
                    }
                }
        );

        rvBooks.setAdapter(adapter);

        if (isAdmin) {
            btnAddBook.setVisibility(View.VISIBLE);
            btnAddBook.setOnClickListener(v -> showBookDialog(null, -1));
        }

        return view;
    }

    private void showBookDialog(Book book, int position) {
        LinearLayout form = new LinearLayout(requireContext());
        form.setOrientation(LinearLayout.VERTICAL);
        form.setPadding(24, 8, 24, 8);

        EditText etTitle = createInput("Judul buku", InputType.TYPE_CLASS_TEXT);
        EditText etAuthor = createInput("Nama penulis", InputType.TYPE_CLASS_TEXT);
        EditText etCategory = createInput("Kategori", InputType.TYPE_CLASS_TEXT);
        EditText etYear = createInput("Tahun terbit", InputType.TYPE_CLASS_NUMBER);

        CheckBox cbAvailable = new CheckBox(requireContext());
        cbAvailable.setText("Buku tersedia");

        form.addView(etTitle);
        form.addView(etAuthor);
        form.addView(etCategory);
        form.addView(etYear);
        form.addView(cbAvailable);

        if (book != null) {
            etTitle.setText(book.getTitle());
            etAuthor.setText(book.getAuthor());
            etCategory.setText(book.getCategory());
            etYear.setText(String.valueOf(book.getYear()));
            cbAvailable.setChecked(book.isAvailable());
        } else {
            cbAvailable.setChecked(true);
        }

        AlertDialog dialog = new AlertDialog.Builder(requireContext())
                .setTitle(book == null ? "Tambah Buku" : "Edit Buku")
                .setView(form)
                .setPositiveButton(
                        book == null ? "Tambah" : "Simpan",
                        null
                )
                .setNegativeButton("Batal", null)
                .create();

        dialog.setOnShowListener(d -> {
            dialog.getButton(AlertDialog.BUTTON_POSITIVE)
                    .setOnClickListener(v -> {
                        String title = etTitle.getText().toString().trim();
                        String author = etAuthor.getText().toString().trim();
                        String category = etCategory.getText().toString().trim();
                        String yearText = etYear.getText().toString().trim();

                        if (title.isEmpty()
                                || author.isEmpty()
                                || category.isEmpty()
                                || yearText.isEmpty()) {
                            Toast.makeText(
                                    requireContext(),
                                    "Semua data buku wajib diisi",
                                    Toast.LENGTH_SHORT
                            ).show();
                            return;
                        }

                        int year;

                        try {
                            year = Integer.parseInt(yearText);

                            if (year < 1 || year > 9999) {
                                throw new NumberFormatException();
                            }
                        } catch (NumberFormatException e) {
                            Toast.makeText(
                                    requireContext(),
                                    "Tahun terbit tidak valid",
                                    Toast.LENGTH_SHORT
                            ).show();
                            return;
                        }

                        if (book == null) {
                            books.add(new Book(
                                    title,
                                    author,
                                    category,
                                    year,
                                    cbAvailable.isChecked()
                            ));
                        } else {
                            book.setTitle(title);
                            book.setAuthor(author);
                            book.setCategory(category);
                            book.setYear(year);
                            book.setAvailable(cbAvailable.isChecked());
                        }

                        adapter.notifyDataSetChanged();
                        dialog.dismiss();

                        Toast.makeText(
                                requireContext(),
                                book == null
                                        ? "Buku berhasil ditambahkan"
                                        : "Data buku berhasil diperbarui",
                                Toast.LENGTH_SHORT
                        ).show();
                    });
        });

        dialog.show();
    }

    private EditText createInput(String hint, int inputType) {
        EditText editText = new EditText(requireContext());
        editText.setHint(hint);
        editText.setInputType(inputType);
        editText.setSingleLine(true);
        return editText;
    }

    private void deleteBook(Book book, int position) {
        new AlertDialog.Builder(requireContext())
                .setTitle("Hapus Buku")
                .setMessage(
                        "Apakah Anda yakin ingin menghapus buku "
                                + book.getTitle() + "?"
                )
                .setPositiveButton("Hapus", (dialog, which) -> {
                    books.remove(book);
                    adapter.notifyDataSetChanged();

                    Toast.makeText(
                            requireContext(),
                            "Buku berhasil dihapus",
                            Toast.LENGTH_SHORT
                    ).show();
                })
                .setNegativeButton("Batal", null)
                .show();
    }
}