package com.ecommerce.payments;

/** Interface: every payment option must implement pay(). */
public interface PaymentMethod {
    boolean pay(double amount);
    String getMethodName();
}
