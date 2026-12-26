package com.ecommerce.payments;

public class UpiPayment implements PaymentMethod {
    @Override
    public boolean pay(double amount) {
        System.out.printf("UPI payment simulation successful: ₹%.2f%n", amount);
        return amount > 0;
    }

    @Override
    public String getMethodName() { return "UPI"; }
}
