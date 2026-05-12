package com.yurii.pavlenko.app;

import com.yurii.pavlenko.library.models.Book;

/**
 * Application to demonstrate what happens when you call a method on a null reference.
 */
public class LibraryCrashApp {

    public static void main(String[] args) {
        // Declare a variable but don't assign a real Book object (it's null by default)
        Book libraryBook = null;

        // Display an informative message before the crash
        System.out.println("Attempting to get the title of a non-existent book...");

        // This line will cause a NullPointerException because libraryBook doesn't point to any object
        // It's like trying to read a page from a book that doesn't exist on the shelf.
        System.out.println("Title: " + libraryBook.getTitle());
    }
}