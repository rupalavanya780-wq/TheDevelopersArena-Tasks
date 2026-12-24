package com.library.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Represents a registered library member and the books borrowed by them. */
public class Member {
    private String memberId;
    private String name;
    private String contact;
    private final List<Book> borrowedBooks;

    public Member(String memberId, String name, String contact) {
        setMemberId(memberId);
        setName(name);
        setContact(contact);
        this.borrowedBooks = new ArrayList<>();
    }

    public String getMemberId() { return memberId; }
    public String getName() { return name; }
    public String getContact() { return contact; }

    public void setMemberId(String memberId) { this.memberId = requireText(memberId, "Member ID"); }
    public void setName(String name) { this.name = requireText(name, "Name"); }
    public void setContact(String contact) { this.contact = requireText(contact, "Contact"); }

    /** Returns a read-only view so outside code cannot modify the internal list. */
    public List<Book> getBorrowedBooks() {
        return Collections.unmodifiableList(borrowedBooks);
    }

    public boolean borrowBook(Book book) {
        if (book == null || !book.markBorrowed()) return false;
        borrowedBooks.add(book);
        return true;
    }

    public boolean returnBook(Book book) {
        if (book == null || !borrowedBooks.remove(book)) return false;
        book.markReturned();
        return true;
    }

    public void displayInfo() {
        System.out.printf("Member ID: %s%nName: %s%nContact: %s%nBooks borrowed: %d%n",
                memberId, name, contact, borrowedBooks.size());
        for (Book book : borrowedBooks) {
            System.out.println(" - " + book.getTitle());
        }
        System.out.println("-".repeat(40));
    }

    private static String requireText(String value, String field) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(field + " cannot be empty.");
        }
        return value.trim();
    }
}
