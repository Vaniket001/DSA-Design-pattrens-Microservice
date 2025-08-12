package com.coding;

@FunctionalInterface
interface Calculator {
    int calculate(int a, int b);
}

public class Example2 {
    public static void main(String[] args) {
    	Calculator addition = (a, b) -> a + b;
        System.out.println("Sum: " + addition.calculate(5, 3));
    }
}

