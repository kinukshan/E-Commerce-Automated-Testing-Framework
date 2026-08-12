package com.shopguard.unit;

import com.shopguard.calculations.ShoppingCartCalculator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CalculationTest {
    private ShoppingCartCalculator calculator;

    @BeforeEach
    public void setup() {
        calculator = new ShoppingCartCalculator();
    }

    @Test
    public void shouldCalculateSubtotalForValidPrices() {
        double[] prices = {10.0, 20.5, 5.25};
        assertEquals(35.75, calculator.calculateSubtotal(prices));
    }

    @Test
    public void shouldReturnZeroSubtotalForEmptyPriceArray() {
        double[] prices = {};
        assertEquals(0.0, calculator.calculateSubtotal(prices));
    }

    @Test
    public void shouldThrowExceptionForNegativePrice() {
        double[] prices = {10.0, -5.0};
        assertThrows(IllegalArgumentException.class, () -> calculator.calculateSubtotal(prices));
    }

    @Test
    public void shouldCalculateDiscountUsingBoundaryRate() {
        assertEquals(10.0, calculator.calculateDiscount(100.0, 0.1));
        assertEquals(0.0, calculator.calculateDiscount(100.0, 0.0));
        assertEquals(100.0, calculator.calculateDiscount(100.0, 1.0));
    }

    @Test
    public void shouldThrowExceptionForInvalidDiscountRate() {
        assertThrows(IllegalArgumentException.class, () -> calculator.calculateDiscount(100.0, -0.1));
        assertThrows(IllegalArgumentException.class, () -> calculator.calculateDiscount(100.0, 1.1));
    }

    @Test
    public void shouldCalculateFreeShippingAboveThreshold() {
        assertEquals(0.0, calculator.calculateShipping(50.00));
    }

    @Test
    public void shouldCalculateStandardShippingBelowThreshold() {
        assertEquals(5.0, calculator.calculateShipping(49.99));
    }

    @Test
    public void shouldCalculateTotalCorrectly() {
        assertEquals(95.0, calculator.calculateTotal(100.0, 5.0, 0.0));
    }

    @Test
    public void shouldThrowExceptionForNegativeTotalInputs() {
        assertThrows(IllegalArgumentException.class, () -> calculator.calculateTotal(-1.0, 0.0, 0.0));
    }
}
