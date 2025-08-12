package com.designpatterns.factory.without;

public class TransportServiceMain {

    public static void main(String... args) {
        
        // Creating transport objects directly
        Transport car = new Car();
        Transport bike = new Bike(); // Tightly coupled to the specific implementation of Bike
        
        // Adding a new transport type requires modifying client code
        // PROBLEM: The client code is responsible for knowing and creating specific transport types, leading to tight coupling.
        Transport bus = new Bus();

        // PROBLEM: Each time a new transport type is introduced, such as Ship or Train, 
        // you must modify this main class. This violates the Open-Closed Principle (OCP).
        car.deliver();
    }
}
