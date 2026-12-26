package com.ecommerce.payments;

public class CardPayment implements PaymentMethod {
    @Override
    public boolean pay(double amount) {
        System.out.printf("Card payment simulation successful: ₹%.2f%n", amount);
        return amount > 0;
    }

    @Override
    public String getMethodName() { return "Card"; }
}
