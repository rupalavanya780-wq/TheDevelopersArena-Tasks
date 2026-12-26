package com.ecommerce.cart;

import com.ecommerce.products.Product;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

public class ShoppingCart {
    private final List<CartItem> items = new ArrayList<>();

    public boolean addItem(Product product, int quantity) {
        if (product == null || quantity <= 0 || quantity > product.getStockQuantity()) return false;
        for (CartItem item : items) {
            if (item.getProduct().getId().equals(product.getId())) {
                int updated = item.getQuantity() + quantity;
                if (updated > product.getStockQuantity()) return false;
                item.setQuantity(updated);
                return true;
            }
        }
        items.add(new CartItem(product, quantity));
        return true;
    }

    public boolean removeItem(String productId) {
        return items.removeIf(item -> item.getProduct().getId().equalsIgnoreCase(productId));
    }

    public boolean updateQuantity(String productId, int quantity) {
        for (Iterator<CartItem> it = items.iterator(); it.hasNext();) {
            CartItem item = it.next();
            if (item.getProduct().getId().equalsIgnoreCase(productId)) {
                if (quantity <= 0) it.remove();
                else if (quantity <= item.getProduct().getStockQuantity()) item.setQuantity(quantity);
                else return false;
                return true;
            }
        }
        return false;
    }

    public double getTotalAmount() {
        double total = 0;
        for (CartItem item : items) total += item.getItemTotal();
        return total;
    }

    public boolean isEmpty() { return items.isEmpty(); }
    public List<CartItem> getItems() { return Collections.unmodifiableList(items); }
    public void clear() { items.clear(); }

    public void displayCart() {
        System.out.println("\n========== SHOPPING CART ==========");
        if (items.isEmpty()) {
            System.out.println("Your cart is empty.");
            return;
        }
        System.out.printf("%-8s %-22s %10s %6s %12s%n", "ID", "Product", "Unit price", "Qty", "Total");
        for (CartItem item : items) {
            Product p = item.getProduct();
            System.out.printf("%-8s %-22s ₹%9.2f %6d ₹%11.2f%n",
                    p.getId(), p.getName(), p.getFinalPrice(), item.getQuantity(), item.getItemTotal());
        }
        System.out.printf("Subtotal: ₹%.2f%n", getTotalAmount());
    }
}
