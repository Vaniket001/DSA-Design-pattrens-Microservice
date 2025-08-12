package com.designpatterns.builder.without;

public class Main {

    public static void main(String[] args) {
        // Creating a House object using the constructor
        // PROBLEM: The constructor has multiple parameters, making it difficult to understand their meaning.
        // For instance, it's unclear what `true` and `false` represent without referring to the constructor.
        House house = new House("Concrete", "Wood", "Single", true, false);

        // Printing the house details
        System.out.println(house);
    }
}
