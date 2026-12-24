package com.library.app;

import com.library.model.Book;
import com.library.model.Member;
import com.library.service.Library;
import java.util.List;
import java.util.Scanner;

/** Console entry point. */
public class LibrarySystem {
    private final Library library = new Library();
    private final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        new LibrarySystem().run();
    }

    private void run() {
        library.loadSampleData();
        System.out.println("Welcome! Sample books and members have been loaded.");
        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt("Enter your choice: ");
            switch (choice) {
                case 1 -> addBook();
                case 2 -> registerMember();
                case 3 -> displayBooks(library.getBooks(), "ALL BOOKS");
                case 4 -> displayBooks(library.getAvailableBooks(), "AVAILABLE BOOKS");
                case 5 -> searchBooks();
                case 6 -> borrowBook();
                case 7 -> returnBook();
                case 8 -> displayMembers();
                case 9 -> running = false;
                default -> System.out.println("Invalid choice. Please select 1-9.");
            }
        }
        System.out.println("Thank you for using the Library Management System.");
        scanner.close();
    }

    private void printMenu() {
        System.out.println("\\n=== LIBRARY MANAGEMENT SYSTEM ===");
        System.out.println("1. Add New Book");
        System.out.println("2. Register New Member");
        System.out.println("3. Display All Books");
        System.out.println("4. Display Available Books");
        System.out.println("5. Search Books");
        System.out.println("6. Borrow Book");
        System.out.println("7. Return Book");
        System.out.println("8. Display Members");
        System.out.println("9. Exit");
    }

    private void addBook() {
        System.out.println("\\n=== ADD NEW BOOK ===");
        try {
            String isbn = readText("Enter ISBN: ");
            String title = readText("Enter Title: ");
            String author = readText("Enter Author: ");
            String genre = readText("Enter Genre: ");
            if (library.addBook(new Book(isbn, title, author, genre))) {
                System.out.println("Book added successfully!");
            } else {
                System.out.println("A book with that ISBN already exists.");
            }
        } catch (IllegalArgumentException ex) {
            System.out.println("Could not add book: " + ex.getMessage());
        }
    }

    private void registerMember() {
        System.out.println("\\n=== REGISTER NEW MEMBER ===");
        try {
            String id = readText("Enter Member ID: ");
            String name = readText("Enter Name: ");
            String contact = readText("Enter Contact: ");
            if (library.addMember(new Member(id, name, contact))) {
                System.out.println("Member registered successfully!");
            } else {
                System.out.println("A member with that ID already exists.");
            }
        } catch (IllegalArgumentException ex) {
            System.out.println("Could not register member: " + ex.getMessage());
        }
    }

    private void searchBooks() {
        String keyword = readText("Enter title, author, or genre keyword: ");
        displayBooks(library.searchBooks(keyword), "SEARCH RESULTS");
    }

    private void borrowBook() {
        System.out.println("\\n=== BORROW BOOK ===");
        String memberId = readText("Enter Member ID: ");
        String isbn = readText("Enter Book ISBN: ");
        if (library.borrowBook(memberId, isbn)) {
            System.out.println("Book borrowed successfully!");
        } else {
            System.out.println("Borrow failed. Check the member ID, ISBN, and book availability.");
        }
    }

    private void returnBook() {
        System.out.println("\\n=== RETURN BOOK ===");
        String memberId = readText("Enter Member ID: ");
        String isbn = readText("Enter Book ISBN: ");
        if (library.returnBook(memberId, isbn)) {
            System.out.println("Book returned successfully!");
        } else {
            System.out.println("Return failed. Check that this member borrowed the specified book.");
        }
    }

    private void displayBooks(List<Book> books, String heading) {
        System.out.println("\\n=== " + heading + " ===");
        if (books.isEmpty()) {
            System.out.println("No books found.");
            return;
        }
        for (Book book : books) book.displayInfo();
    }

    private void displayMembers() {
        System.out.println("\\n=== REGISTERED MEMBERS ===");
        if (library.getMembers().isEmpty()) {
            System.out.println("No members registered.");
            return;
        }
        for (Member member : library.getMembers()) member.displayInfo();
    }

    private String readText(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    private int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException ex) {
                System.out.println("Please enter a valid number.");
            }
        }
    }
}
