package com.ecommerce;

import com.ecommerce.cart.ShoppingCart;
import com.ecommerce.customers.Customer;
import com.ecommerce.orders.Order;
import com.ecommerce.orders.OrderManager;
import com.ecommerce.payments.CardPayment;
import com.ecommerce.payments.PaymentMethod;
import com.ecommerce.payments.UpiPayment;
import com.ecommerce.products.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final Scanner SCANNER = new Scanner(System.in);

    public static void main(String[] args) {
        List<Product> products = createProducts();
        ShoppingCart cart = new ShoppingCart();
        OrderManager orderManager = new OrderManager();
        Customer customer = new Customer("C001", "Demo Customer", "customer@example.com");

        System.out.println("Welcome, " + customer.getName() + "!");
        boolean running = true;
        while (running) {
            System.out.println("\n========== E-COMMERCE SYSTEM ==========");
            System.out.println("1. View products");
            System.out.println("2. Add product to cart");
            System.out.println("3. View cart");
            System.out.println("4. Remove product from cart");
            System.out.println("5. Checkout");
            System.out.println("6. View order history");
            System.out.println("7. Exit");
            int choice = readInt("Enter choice: ");

            switch (choice) {
                case 1 -> products.forEach(Product::displayInfo);
                case 2 -> addToCart(products, cart);
                case 3 -> cart.displayCart();
                case 4 -> {
                    String id = readText("Enter product ID to remove: ");
                    System.out.println(cart.removeItem(id) ? "Item removed." : "Product not found in cart.");
                }
                case 5 -> checkout(cart, customer, orderManager);
                case 6 -> orderManager.displayOrders();
                case 7 -> running = false;
                default -> System.out.println("Please choose a number from 1 to 7.");
            }
        }
        System.out.println("Goodbye!");
    }

    private static List<Product> createProducts() {
        List<Product> products = new ArrayList<>();
        products.add(new ElectronicsProduct("E001", "Smartphone X", 50000,
                "5G smartphone", 10, "TechBrand", 24));
        products.add(new ClothingProduct("C001", "Cotton T-Shirt", 1200,
                "Everyday cotton T-shirt", 25, "M", "Blue", "Cotton"));
        products.add(new BookProduct("B001", "Java Programming", 800,
                "Beginner Java guide", 30, "A. Writer", "978-0000000000", 400));
        return products;
    }

    private static void addToCart(List<Product> products, ShoppingCart cart) {
        String id = readText("Enter product ID: ");
        Product selected = null;
        for (Product product : products) {
            if (product.getId().equalsIgnoreCase(id)) {
                selected = product;
                break;
            }
        }
        if (selected == null) {
            System.out.println("Product ID not found.");
            return;
        }
        int quantity = readInt("Enter quantity: ");
        System.out.println(cart.addItem(selected, quantity)
                ? "Product added to cart." : "Unable to add item. Check quantity and available stock.");
    }

    private static void checkout(ShoppingCart cart, Customer customer, OrderManager manager) {
        if (cart.isEmpty()) {
            System.out.println("Your cart is empty.");
            return;
        }
        System.out.println("Choose payment: 1. UPI  2. Card");
        int choice = readInt("Payment option: ");
        PaymentMethod payment;
        if (choice == 1) payment = new UpiPayment();
        else if (choice == 2) payment = new CardPayment();
        else {
            System.out.println("Invalid payment option.");
            return;
        }
        try {
            Order order = new Order(cart, customer, payment);
            manager.addOrder(order);
            order.displayOrder();
        } catch (IllegalStateException | IllegalArgumentException ex) {
            System.out.println("Checkout could not be completed: " + ex.getMessage());
        }
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = SCANNER.nextLine();
            try {
                return Integer.parseInt(value.trim());
            } catch (NumberFormatException ex) {
                System.out.println("Please enter a valid whole number.");
            }
        }
    }

    private static String readText(String prompt) {
        System.out.print(prompt);
        return SCANNER.nextLine().trim();
    }
}
