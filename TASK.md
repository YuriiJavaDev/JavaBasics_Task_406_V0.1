### Imagine you're a librarian maintaining an online book catalog.

#### - You already have a "blueprint" for books defined somewhere — a Book class, accessible to everyone. Your task is to see what happens if you try to interact with a book you've declared in your catalog but haven't physically placed on the shelf yet, meaning you haven't instantiated it.

#### - Declare a variable, say, libraryBook, that references a Book object, but intentionally don't assign it any real object, leaving it "empty." Then, try "taking" this "non-existent" book and attempting to do something with it, such as getting its title or calling any of its methods. You'll see the program "stumble" and throw a runtime error — a NullPointerException — meaning you've tried to interact with something that simply doesn't exist.

```java
// A simple "Book" category class with one field and method.
// This is needed so that the Book type is accessible to the project and compiles.
public class Book {
    private final String title;
    
    public Book(String title) {
        this.title = title;
    }
    
    // The method we'll try to call on the null reference
    public String getTitle() {
        return title;
    }
}
```