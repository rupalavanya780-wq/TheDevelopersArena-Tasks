package com.ecommerce.products;

public class BookProduct extends Product {
    private final String author;
    private final String isbn;
    private final int pages;

    public BookProduct(String id, String name, double price, String description,
                       int stock, String author, String isbn, int pages) {
        super(id, name, price, description, stock);
        this.author = author;
        this.isbn = isbn;
        this.pages = pages;
    }

    @Override
    public double calculateDiscount() { return getPrice() * 0.10; }

    @Override
    public String getCategory() { return "Books"; }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.printf("Author: %s | ISBN: %s | Pages: %d%n", author, isbn, pages);
    }
}
