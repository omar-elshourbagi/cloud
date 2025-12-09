package com.example;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

/**
 * Unit tests for the {@link Calculator} class.
 */
public class CalculatorTest {

    private final Calculator calculator = new Calculator();

    @Test
    void testAdd() {
        Assertions.assertEquals(5, calculator.add(2, 3));
        Assertions.assertEquals(0, calculator.add(-2, 2));
    }

    @Test
    void testSubtract() {
        Assertions.assertEquals(1, calculator.subtract(3, 2));
        Assertions.assertEquals(-4, calculator.subtract(-2, 2));
    }

    @Test
    void testMultiply() {
        Assertions.assertEquals(6, calculator.multiply(2, 3));
        Assertions.assertEquals(0, calculator.multiply(0, 10));
    }

    @Test
    void testDivide() {
        Assertions.assertEquals(2, calculator.divide(6, 3));
        Assertions.assertEquals(-5, calculator.divide(-10, 2));
    }

    @Test
    void testDivideByZeroThrowsException() {
        Assertions.assertThrows(ArithmeticException.class,
                () -> calculator.divide(10, 0));
    }
}


