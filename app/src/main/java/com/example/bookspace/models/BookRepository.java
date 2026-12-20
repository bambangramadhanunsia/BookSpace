package com.example.bookspace.models;

import java.util.ArrayList;

public class BookRepository {

    private static final ArrayList<Book> books = new ArrayList<>();

    static {
        books.add(new Book(
                "Laskar Pelangi",
                "Andrea Hirata",
                "Novel",
                2005,
                true
        ));

        books.add(new Book(
                "Bumi",
                "Tere Liye",
                "Fantasi",
                2014,
                false
        ));

        books.add(new Book(
                "Atomic Habits",
                "James Clear",
                "Self Improvement",
                2018,
                true
        ));

        books.add(new Book(
                "Filosofi Teras",
                "Henry Manampiring",
                "Filsafat",
                2018,
                true
        ));

        books.add(new Book(
                "Rich Dad Poor Dad",
                "Robert T. Kiyosaki",
                "Keuangan",
                1997,
                false
        ));

        books.add(new Book(
                "The Psychology of Money",
                "Morgan Housel",
                "Keuangan",
                2020,
                true
        ));
    }

    public static ArrayList<Book> getBooks() {
        return books;
    }
}