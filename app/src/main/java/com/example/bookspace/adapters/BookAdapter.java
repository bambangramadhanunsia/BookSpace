package com.example.bookspace.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.bookspace.R;
import com.example.bookspace.models.Book;

import java.util.ArrayList;

public class BookAdapter extends RecyclerView.Adapter<BookAdapter.BookViewHolder> {

    public interface BookActionListener {
        void onEdit(Book book, int position);
        void onDelete(Book book, int position);
    }

    private final ArrayList<Book> books;
    private final boolean isAdmin;
    private final BookActionListener listener;

    public BookAdapter(
            ArrayList<Book> books,
            boolean isAdmin,
            BookActionListener listener
    ) {
        this.books = books;
        this.isAdmin = isAdmin;
        this.listener = listener;
    }

    @NonNull
    @Override
    public BookViewHolder onCreateViewHolder(
            @NonNull ViewGroup parent,
            int viewType
    ) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_book, parent, false);

        return new BookViewHolder(view);
    }

    @Override
    public void onBindViewHolder(
            @NonNull BookViewHolder holder,
            int position
    ) {
        Book book = books.get(position);

        holder.tvTitle.setText(book.getTitle());
        holder.tvAuthor.setText(book.getAuthor());
        holder.tvCategory.setText(
                book.getCategory() + " • " + book.getYear()
        );

        if (book.isAvailable()) {
            holder.tvStatus.setText("Tersedia");
            holder.tvStatus.setTextColor(
                    holder.itemView.getContext().getColor(R.color.success)
            );
        } else {
            holder.tvStatus.setText("Dipinjam");
            holder.tvStatus.setTextColor(
                    holder.itemView.getContext().getColor(R.color.warning)
            );
        }

        holder.adminActions.setVisibility(
                isAdmin ? View.VISIBLE : View.GONE
        );

        holder.btnEdit.setOnClickListener(v -> {
            if (listener != null) {
                listener.onEdit(book, holder.getAdapterPosition());
            }
        });

        holder.btnDelete.setOnClickListener(v -> {
            if (listener != null) {
                listener.onDelete(book, holder.getAdapterPosition());
            }
        });
    }

    @Override
    public int getItemCount() {
        return books.size();
    }

    static class BookViewHolder extends RecyclerView.ViewHolder {

        TextView tvTitle;
        TextView tvAuthor;
        TextView tvCategory;
        TextView tvStatus;
        LinearLayout adminActions;
        Button btnEdit;
        Button btnDelete;

        public BookViewHolder(@NonNull View itemView) {
            super(itemView);

            tvTitle = itemView.findViewById(R.id.tvBookTitle);
            tvAuthor = itemView.findViewById(R.id.tvBookAuthor);
            tvCategory = itemView.findViewById(R.id.tvBookCategory);
            tvStatus = itemView.findViewById(R.id.tvBookStatus);
            adminActions = itemView.findViewById(R.id.adminActions);
            btnEdit = itemView.findViewById(R.id.btnEdit);
            btnDelete = itemView.findViewById(R.id.btnDelete);
        }
    }
}