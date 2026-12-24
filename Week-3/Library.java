package com.library.service;

import com.library.model.Book;
import com.library.model.Member;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Coordinates catalogue, members, search, borrowing, and returning. */
public class Library {
    private final List<Book> books = new ArrayList<>();
    private final List<Member> members = new ArrayList<>();

    public boolean addBook(Book book) {
        if (book == null || findBookByIsbn(book.getIsbn()) != null) return false;
        books.add(book);
        return true;
    }

    public boolean addMember(Member member) {
        if (member == null || findMemberById(member.getMemberId()) != null) return false;
        members.add(member);
        return true;
    }

    public Book findBookByIsbn(String isbn) {
        if (isbn == null) return null;
        for (Book book : books) {
            if (book.getIsbn().equalsIgnoreCase(isbn.trim())) return book;
        }
        return null;
    }

    public Member findMemberById(String memberId) {
        if (memberId == null) return null;
        for (Member member : members) {
            if (member.getMemberId().equalsIgnoreCase(memberId.trim())) return member;
        }
        return null;
    }

    /** Searches partial title, author, or genre matches, ignoring case. */
    public List<Book> searchBooks(String keyword) {
        List<Book> results = new ArrayList<>();
        if (keyword == null || keyword.trim().isEmpty()) return results;
        String term = keyword.trim().toLowerCase();
        for (Book book : books) {
            if (book.getTitle().toLowerCase().contains(term)
                    || book.getAuthor().toLowerCase().contains(term)
                    || book.getGenre().toLowerCase().contains(term)) {
                results.add(book);
            }
        }
        return results;
    }

    // Overloaded search methods: search by ISBN or by a keyword.
    public Book searchBooksByIsbn(String isbn) { return findBookByIsbn(isbn); }
    public List<Book> searchBooks(String keyword, boolean availableOnly) {
        List<Book> results = new ArrayList<>();
        for (Book book : searchBooks(keyword)) {
            if (!availableOnly || book.isAvailable()) results.add(book);
        }
        return results;
    }

    public boolean borrowBook(String memberId, String isbn) {
        Member member = findMemberById(memberId);
        Book book = findBookByIsbn(isbn);
        return member != null && book != null && member.borrowBook(book);
    }

    public boolean returnBook(String memberId, String isbn) {
        Member member = findMemberById(memberId);
        Book book = findBookByIsbn(isbn);
        return member != null && book != null && member.returnBook(book);
    }

    public List<Book> getBooks() { return Collections.unmodifiableList(books); }
    public List<Member> getMembers() { return Collections.unmodifiableList(members); }

    public List<Book> getAvailableBooks() {
        List<Book> available = new ArrayList<>();
        for (Book book : books) if (book.isAvailable()) available.add(book);
        return available;
    }

    public void loadSampleData() {
        addBook(new Book("978-3-16-148410-0", "Java Programming Guide", "John Smith", "Programming"));
        addBook(new Book("978-0-262-03384-8", "Introduction to Algorithms", "Thomas Cormen", "Computer Science"));
        addBook(new Book("978-0-13-468599-1", "Effective Java", "Joshua Bloch", "Programming"));
        addBook(new Book("978-1-56619-909-4", "Clean Code", "Robert Martin", "Programming"));
        addMember(new Member("M001", "Alice Johnson", "alice@example.com"));
        addMember(new Member("M002", "Rahul Kumar", "rahul@example.com"));
    }
}
