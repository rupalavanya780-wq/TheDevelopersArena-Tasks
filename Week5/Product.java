package com.ecommerce.products;

/** Common parent for every product sold by the store. */
public abstract class Product {
    private final String id;
    private final String name;
    private final double price;
    private final String description;
    private int stockQuantity;

    protected Product(String id, String name, double price, String description, int stockQuantity) {
        if (id == null || id.isBlank()) throw new IllegalArgumentException("Product ID is required.");
        if (name == null || name.isBlank()) throw new IllegalArgumentException("Product name is required.");
        if (price < 0 || stockQuantity < 0) throw new IllegalArgumentException("Price and stock cannot be negative.");
        this.id = id;
        this.name = name;
        this.price = price;
        this.description = description;
        this.stockQuantity = stockQuantity;
    }

    public abstract double calculateDiscount();
    public abstract String getCategory();

    public double getFinalPrice() {
        return Math.max(0, price - calculateDiscount());
    }

    public boolean reduceStock(int quantity) {
        if (quantity <= 0 || quantity > stockQuantity) return false;
        stockQuantity -= quantity;
        return true;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public double getPrice() { return price; }
    public String getDescription() { return description; }
    public int getStockQuantity() { return stockQuantity; }

    public void displayInfo() {
        System.out.printf("%n[%s] %s (%s)%n", id, name, getCategory());
        System.out.printf("Price: ₹%.2f | Discount: ₹%.2f | Final: ₹%.2f | Stock: %d%n",
                price, calculateDiscount(), getFinalPrice(), stockQuantity);
        System.out.println("Description: " + description);
    }
}
