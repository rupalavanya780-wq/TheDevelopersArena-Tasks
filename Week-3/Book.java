package com.library.model;

/**
 * Represents one book in the library catalogue.
 * Fields are private; callers interact through validated methods.
 */
public class Book {
    private String isbn;
    private String title;
    private String author;
    private String genre;
    private boolean available;

    public Book(String isbn, String title, String author, String genre) {
        setIsbn(isbn);
        setTitle(title);
        setAuthor(author);
        setGenre(genre);
        this.available = true;
    }

    public String getIsbn() { return isbn; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public String getGenre() { return genre; }
    public boolean isAvailable() { return available; }

    public void setIsbn(String isbn) { this.isbn = requireText(isbn, "ISBN"); }
    public void setTitle(String title) { this.title = requireText(title, "Title"); }
    public void setAuthor(String author) { this.author = requireText(author, "Author"); }
    public void setGenre(String genre) { this.genre = requireText(genre, "Genre"); }

    // Availability is changed through borrow/return operations, not a public setter.
    public boolean markBorrowed() {
        if (!available) return false;
        available = false;
        return true;
    }

    public void markReturned() { available = true; }

    private static String requireText(String value, String field) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(field + " cannot be empty.");
        }
        return value.trim();
    }

    public void displayInfo() {
        System.out.printf("ISBN: %s%nTitle: %s%nAuthor: %s%nGenre: %s%nStatus: %s%n%s%n",
                isbn, title, author, genre, available ? "Available" : "Borrowed",
                "-".repeat(40));
    }

    @Override
    public String toString() {
        return title + " by " + author + " [" + isbn + "] - "
                + (available ? "Available" : "Borrowed");
    }
}
