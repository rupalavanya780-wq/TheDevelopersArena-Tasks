package com.ecommerce.orders;

import com.ecommerce.cart.CartItem;
import com.ecommerce.cart.ShoppingCart;
import com.ecommerce.customers.Customer;
import com.ecommerce.payments.PaymentMethod;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class Order {
    private static int orderCounter = 1000; // shared by every Order object
    private static final double GST_RATE = 0.18;

    private final String orderId;
    private final LocalDateTime orderDate;
    private final Customer customer;
    private final List<CartItem> purchasedItems;
    private final double subtotal;
    private final double tax;
    private final double finalAmount;
    private final String paymentMethod;

    public Order(ShoppingCart cart, Customer customer, PaymentMethod payment) {
        if (cart == null || cart.isEmpty()) throw new IllegalArgumentException("Cannot order an empty cart.");
        if (customer == null || payment == null) throw new IllegalArgumentException("Customer and payment are required.");

        // Validate and reduce stock before finalizing the order.
        for (CartItem item : cart.getItems()) {
            if (item.getQuantity() > item.getProduct().getStockQuantity())
                throw new IllegalStateException("Insufficient stock for " + item.getProduct().getName());
        }
        for (CartItem item : cart.getItems()) {
            if (!item.getProduct().reduceStock(item.getQuantity()))
                throw new IllegalStateException("Could not reserve stock.");
        }

        this.orderId = "ORD" + orderCounter++;
        this.orderDate = LocalDateTime.now();
        this.customer = customer;
        this.purchasedItems = new ArrayList<>(cart.getItems());
        this.subtotal = cart.getTotalAmount();
        this.tax = subtotal * GST_RATE;
        this.finalAmount = subtotal + tax;
        this.paymentMethod = payment.getMethodName();

        if (!payment.pay(finalAmount)) throw new IllegalStateException("Payment failed.");
        cart.clear();
    }

    public String getOrderId() { return orderId; }
    public double getFinalAmount() { return finalAmount; }

    public void displayOrder() {
        System.out.println("\n========== ORDER CONFIRMED ==========");
        System.out.println("Order ID: " + orderId);
        System.out.println("Date: " + orderDate.format(DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm")));
        System.out.println("Customer: " + customer.getName() + " (" + customer.getCustomerId() + ")");
        for (CartItem item : purchasedItems) {
            System.out.printf("%s x%d = ₹%.2f%n", item.getProduct().getName(),
                    item.getQuantity(), item.getItemTotal());
        }
        System.out.printf("Subtotal: ₹%.2f%nGST (18%%): ₹%.2f%nFinal amount: ₹%.2f%n",
                subtotal, tax, finalAmount);
        System.out.println("Payment: " + paymentMethod);
        System.out.println("Thank you for shopping!");
    }
}
