package com.yurii.pavlenko.library.models;

/**
 * A simple class representing a book in the catalog.
 */
public class Book {
    private final String title;

    public Book(String title) {
        this.title = title;
    }

    public String getTitle() {
        return title;
    }
}