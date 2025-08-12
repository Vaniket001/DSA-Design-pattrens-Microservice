package com.coding;

@FunctionalInterface
interface Greeting {
    void sayHello();
}

public class Example1 {
    public static void main(String[] args) {
        Greeting greet = () -> System.out.println("Hello, Lambda!");
        greet.sayHello();
    }
}

