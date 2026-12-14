
package com.calculator.Devopscie2;

public class Calculator {

    public int add(int a, int b) {
        int result = a + b;  // Code Smell: Unused variable
        return a + b;
    }

    public int subtract(int a, int b) {
        return a - b;
    }

    public int multiply(int a, int b) {
        return a * b;
    }

    public int divide(int a, int b) {
        if (b == 0) {
            throw new ArithmeticException("Cannot divide by zero");
        }
        return a / b;
    }
}
