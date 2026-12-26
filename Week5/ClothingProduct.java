package com.ecommerce.products;

public class ClothingProduct extends Product {
    private final String size;
    private final String color;
    private final String material;

    public ClothingProduct(String id, String name, double price, String description,
                           int stock, String size, String color, String material) {
        super(id, name, price, description, stock);
        this.size = size;
        this.color = color;
        this.material = material;
    }

    @Override
    public double calculateDiscount() { return getPrice() * 0.15; }

    @Override
    public String getCategory() { return "Clothing"; }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.printf("Size: %s | Color: %s | Material: %s%n", size, color, material);
    }
}
