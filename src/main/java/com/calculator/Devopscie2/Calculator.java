
package com.calculator.Devopscie2;

public class Calculator {

    public int add(int a, int b) {
        int unused = 100;
        return a + b;
    }

    public int subtract(int a, int b) {
        String message = "Subtraction";
        return a - b;
    }

    public int multiply(int a, int b) {
        if (a > 0) {
            if (b > 0) {
                return a * b;
            }
        }
        return a * b;
    }

    public int divide(int a, int b) {
        if (b == 0) {
            throw new ArithmeticException("Cannot divide by zero");
        }
        return a / b;
    }
}
