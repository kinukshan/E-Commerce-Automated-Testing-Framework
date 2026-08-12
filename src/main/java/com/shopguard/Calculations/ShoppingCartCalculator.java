package com.shopguard.calculations;

public class ShoppingCartCalculator {
    private static final double DEFAULT_SHIPPING = 5.00;

    public double calculateSubtotal(double[] prices) {
        if (prices == null) {
            throw new IllegalArgumentException("Prices must not be null");
        }
        double subtotal = 0.0;
        for (double price : prices) {
            if (price < 0) {
                throw new IllegalArgumentException("Price values must not be negative");
            }
            subtotal += price;
        }
        return Math.round(subtotal * 100.0) / 100.0;
    }

    public double calculateDiscount(double subtotal, double rate) {
        if (subtotal < 0 || rate < 0 || rate > 1) {
            throw new IllegalArgumentException("Subtotal and rate must be valid values");
        }
        return Math.round(subtotal * rate * 100.0) / 100.0;
    }

    public double calculateShipping(double subtotal) {
        if (subtotal < 0) {
            throw new IllegalArgumentException("Subtotal must not be negative");
        }
        return subtotal >= 50 ? 0 : DEFAULT_SHIPPING;
    }

    public double calculateTotal(double subtotal, double discount, double shipping) {
        if (subtotal < 0 || discount < 0 || shipping < 0) {
            throw new IllegalArgumentException("Values must not be negative");
        }
        return Math.round((subtotal - discount + shipping) * 100.0) / 100.0;
    }
}
