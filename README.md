# Library Catalog: Understanding Null References (JavaBasics_Task_406_V0.1)

## 📖 Description
In Java, declaring a variable only creates a reference, not the object itself. This project explores the **Null Reference Concept** by simulating a scenario where a librarian attempts to access a book that has been declared but not instantiated. By intentionally triggering a `NullPointerException` (NPE), we learn the critical difference between an object reference and the actual object in memory. This is a fundamental lesson in defensive programming and memory management.

## 📋 Requirements Compliance
- **Reference Declaration**: Created a `Book` variable without assigning an object to it (`null`).
- **NPE Simulation**: Attempted to call `getTitle()` on the null reference to trigger a runtime error.
- **Model Definition**: Provided a basic `Book` class with a constructor and getter to make the code compilable.
- **Clean Code Practice**: Used clear naming conventions to distinguish between the reference (`libraryBook`) and the class type (`Book`).

## 🚀 Architectural Stack
- Java 8+ (Memory Management, Exception Handling)

## 🏗️ Implementation Details
- **Book**: A simple model class with a `title` field.
- **LibraryCrashApp**: The main class that demonstrates the runtime crash.

## 📋 Expected result
The program will terminate with the following error:
```
Attempting to get the title of a non-existent book...
Exception in thread "main" java.lang.NullPointerException: Cannot invoke "com.yurii.pavlenko.library.models.Book.getTitle()" because "libraryBook" is null
	at com.yurii.pavlenko.app.LibraryCrashApp.main(LibraryCrashApp.java:19)

Process finished with exit code 1
```

## 💻 Code Example

Project Structure:

    JavaBasics_Task_406/
    ├── src/
    │   └── com/yurii/pavlenko/
    │                   ├── app/
    │                   │   └── LibraryCrashApp.java
    │                   └── library/
    │                       └── models/
    │                           └── Book.java
    ├── LICENSE
    ├── TASK.md
    ├── THEORY.md
    └── README.md

Code
```java
package com.yurii.pavlenko.app;

import com.yurii.pavlenko.library.models.Book;

public class LibraryCrashApp {

    public static void main(String[] args) {

        Book libraryBook = null;

        System.out.println("Attempting to get the title of a non-existent book...");
        System.out.println("Title: " + libraryBook.getTitle());
    }
}
```
```java
package com.yurii.pavlenko.library.models;

public class Book {
    private final String title;

    public Book(String title) {
        this.title = title;
    }

    public String getTitle() {
        return title;
    }
}
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
