package com.example.bookspace.models;

public class Book {

    private String title;
    private String author;
    private String category;
    private int year;
    private boolean available;

    public Book(
            String title,
            String author,
            String category,
            int year,
            boolean available
    ) {
        this.title = title;
        this.author = author;
        this.category = category;
        this.year = year;
        this.available = available;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public String getCategory() {
        return category;
    }

    public int getYear() {
        return year;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }
}