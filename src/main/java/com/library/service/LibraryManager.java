package com.library.service;

import com.library.model.Book;
import com.library.model.Member;
import java.util.ArrayList;
import java.util.List;

/**
 * GOD OBJECT: Handles data, logic, and could even handle UI if we let it.
 * Violates Single Responsibility Principle.
 */
public class LibraryManager {
    private static List<Book> books = new ArrayList<>();
    private static List<Member> members = new ArrayList<>();

    // Duplicated validation logic - smell
    public static void addBook(String title, String author, String isbn) {
        if (title == null || title.isEmpty()) {
            System.out.println("Error: Title cannot be empty");
            return;
        }
        for (Book b : books) {
            if (b.isbn.equals(isbn)) {
                System.out.println("Error: Book with ISBN " + isbn + " already exists");
                return;
            }
        }
        books.add(new Book(title, author, isbn, false, null));
    }

    public static void registerMember(String name, String email) {
        // No duplicate check for email - potential bug/smell
        members.add(new Member(name, email));
    }

    // Long method with nested logic and direct state manipulation - smell
    public static void borrowBook(String isbn, String memberEmail) {
        Book bookToBorrow = null;
        for (Book b : books) {
            if (b.isbn.equals(isbn)) {
                bookToBorrow = b;
                break;
            }
        }

        if (bookToBorrow == null) {
            System.out.println("Book not found!");
            return;
        }

        if (bookToBorrow.isBorrowed) {
            System.out.println("Book is already borrowed by " + bookToBorrow.borrowedBy);
            return;
        }

        Member member = null;
        for (Member m : members) {
            if (m.email.equals(memberEmail)) {
                member = m;
                break;
            }
        }

        if (member == null) {
            System.out.println("Member not found!");
            return;
        }

        // Hardcoded limit check - smell (should be configurable)
        if (member.booksBorrowedCount >= 5) {
            System.out.println("Member reached maximum borrow limit (5)!");
            return;
        }

        // Directly updating state instead of using proper methods - smell
        bookToBorrow.isBorrowed = true;
        bookToBorrow.borrowedBy = member.email;
        member.booksBorrowedCount++;
        
        System.out.println("Success! " + member.name + " borrowed " + bookToBorrow.title);
    }

    public static void returnBook(String isbn) {
        // Similar duplicated search logic - smell
        for (Book b : books) {
            if (b.isbn.equals(isbn)) {
                if (!b.isBorrowed) {
                    System.out.println("Book was not borrowed!");
                    return;
                }
                
                String email = b.borrowedBy;
                b.isBorrowed = false;
                b.borrowedBy = null;

                for (Member m : members) {
                    if (m.email.equals(email)) {
                        m.booksBorrowedCount--;
                        break;
                    }
                }
                System.out.println("Book returned successfully!");
                return;
            }
        }
        System.out.println("Book with ISBN " + isbn + " not found!");
    }

    public static void listAllBooks() {
        System.out.println("\n--- Library Catalog ---");
        for (Book b : books) {
            b.printDetails(); // Calling model's UI logic
        }
    }
}
