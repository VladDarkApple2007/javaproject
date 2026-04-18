package com.library.model;

public class Book {
    public String title;
    public String author;
    public String isbn;
    public boolean isBorrowed;
    public String borrowedBy;

    public Book() {}

    public Book(String title, String author, String isbn, boolean isBorrowed, String borrowedBy) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.isBorrowed = isBorrowed;
        this.borrowedBy = borrowedBy;
    }

    // Explicit getters/setters (Boilerplate - minor smell/verbosity)
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }
    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }
    public boolean isBorrowed() { return isBorrowed; }
    public void setBorrowed(boolean borrowed) { isBorrowed = borrowed; }
    public String getBorrowedBy() { return borrowedBy; }
    public void setBorrowedBy(String borrowedBy) { this.borrowedBy = borrowedBy; }

    public void printDetails() {
        System.out.println("Book: " + title + " by " + author + " [" + isbn + "]");
        if (isBorrowed) {
            System.out.println("Status: Borrowed by " + borrowedBy);
        } else {
            System.out.println("Status: Available");
        }
    }
}
