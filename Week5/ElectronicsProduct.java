package com.ecommerce.products;

public class ElectronicsProduct extends Product {
    private final String brand;
    private final int warrantyMonths;

    public ElectronicsProduct(String id, String name, double price, String description,
                              int stock, String brand, int warrantyMonths) {
        super(id, name, price, description, stock);
        this.brand = brand;
        this.warrantyMonths = warrantyMonths;
    }

    @Override
    public double calculateDiscount() { return getPrice() * 0.10; }

    @Override
    public String getCategory() { return "Electronics"; }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.printf("Brand: %s | Warranty: %d months%n", brand, warrantyMonths);
    }
}
