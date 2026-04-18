package com.library.model;

public class Member {
    public String name;
    public String email;
    public int booksBorrowedCount;

    public Member() {}

    public Member(String name, String email) {
        this.name = name;
        this.email = email;
        this.booksBorrowedCount = 0;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public int getBooksBorrowedCount() { return booksBorrowedCount; }
    public void setBooksBorrowedCount(int booksBorrowedCount) { this.booksBorrowedCount = booksBorrowedCount; }
}
