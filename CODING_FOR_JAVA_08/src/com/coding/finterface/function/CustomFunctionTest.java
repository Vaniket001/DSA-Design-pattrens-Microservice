package com.coding.finterface.function;

// A custom functional interface with generics
@FunctionalInterface
interface Function<T, K extends Object> {
    // Single abstract method in the functional interface
    T apply(K data); // 'apply' takes an argument of type K and returns a value of type T
}

public class CustomFunctionTest {

    public static void main(String[] args) {
    	
        Function<String, String> f = (str) -> str.toUpperCase();
        // Here, T = String (return type), K = String (parameter type)
        System.out.println(f.apply("Aniket")); 

        Function<Integer, String> f2 = str -> str.length();
        // Here, T = Integer (return type), K = String (parameter type)
        System.out.println("Length of String -> " + f2.apply("Aniket")); 
    }
}
