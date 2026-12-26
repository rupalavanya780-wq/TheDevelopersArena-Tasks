package com.ecommerce.orders;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class OrderManager {
    private final List<Order> orders = new ArrayList<>();

    public void addOrder(Order order) {
        if (order != null) orders.add(order);
    }

    public List<Order> getOrders() {
        return Collections.unmodifiableList(orders);
    }

    public void displayOrders() {
        if (orders.isEmpty()) {
            System.out.println("No orders have been placed yet.");
            return;
        }
        for (Order order : orders) order.displayOrder();
    }
}
