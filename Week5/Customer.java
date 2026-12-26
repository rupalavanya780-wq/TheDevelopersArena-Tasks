package com.ecommerce.customers;

public class Customer {
    private final String customerId;
    private final String name;
    private final String email;

    public Customer(String customerId, String name, String email) {
        if (customerId == null || customerId.isBlank() || name == null || name.isBlank())
            throw new IllegalArgumentException("Customer ID and name are required.");
        this.customerId = customerId;
        this.name = name;
        this.email = email == null ? "" : email;
    }

    public String getCustomerId() { return customerId; }
    public String getName() { return name; }
    public String getEmail() { return email; }
}
