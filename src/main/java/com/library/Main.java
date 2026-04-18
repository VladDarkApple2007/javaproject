package com.library;

import com.library.service.LibraryManager;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Hardcoded initialization - smell
        LibraryManager.addBook("Java Clean Code (Haha)", "Robert Martin", "123");
        LibraryManager.addBook("Effective Java", "Joshua Bloch", "456");
        LibraryManager.registerMember("User One", "user1@example.com");

        Scanner scanner = new Scanner(System.in);
        System.out.println("Welcome to the Smelly Library System!");

        while (true) {
            System.out.println("\nOptions: 1. List 2. Borrow 3. Return 4. Exit");
            String choice = scanner.nextLine();

            // Switch on strings without proper command pattern - smell (for large systems)
            if (choice.equals("1")) {
                LibraryManager.listAllBooks();
            } else if (choice.equals("2")) {
                System.out.print("ISBN: ");
                String isbn = scanner.nextLine();
                System.out.print("Email: ");
                String email = scanner.nextLine();
                LibraryManager.borrowBook(isbn, email);
            } else if (choice.equals("3")) {
                System.out.print("ISBN: ");
                String isbn = scanner.nextLine();
                LibraryManager.returnBook(isbn);
            } else if (choice.equals("4")) {
                System.out.println("Bye!");
                break;
            } else {
                System.out.println("Invalid choice!");
            }
        }
    }
}
