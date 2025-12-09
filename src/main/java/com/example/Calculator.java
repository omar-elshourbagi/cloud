package com.example;

/**
 * A very simple calculator class with a few basic operations
 * to demonstrate unit testing.
 */
public class Calculator {

    public int add(int a, int b) {
        return a + b;
    }

    public int subtract(int a, int b) {
        return a - b;
    }

    public int multiply(int a, int b) {
        return a * b;
    }

    /**
     * Divide two integers, throwing an {@link ArithmeticException}
     * if division by zero is attempted.
     */
    public int divide(int a, int b) {
        if (b == 0) {
            throw new ArithmeticException("Cannot divide by zero");
        }
        return a / b;
    }

    /**
     * Simple demo so the class can be "Run" directly.
     */
    public static void main(String[] args) {
        Calculator calculator = new Calculator();

        int a = 10;
        int b = 5;

        System.out.println("a = " + a + ", b = " + b);
        System.out.println("add: " + calculator.add(a, b));
        System.out.println("subtract: " + calculator.subtract(a, b));
        System.out.println("multiply: " + calculator.multiply(a, b));
        System.out.println("divide: " + calculator.divide(a, b));
    }
}

