package com.designpatterns.strategy.without;

public class PaymentService {

    public void processPayment(String paymentMethod, double amount) {
        
        // The following if-else structure is a violation of the Strategy Pattern:
        // 1. Violates the Open/Closed Principle:
        //    - Adding a new payment method requires modifying this method, 
        //      which directly violates the open/closed principle of SOLID.
        //    - For example, adding "Wallet Payment" would require adding another `else if` block.

        // 2. Tight Coupling:
        //    - The method is tightly coupled with specific payment method implementations.
        //    - Each payment logic is embedded directly within the `processPayment` method, 
        //      making it harder to test, extend, and maintain.

        if ("Credit Card".equals(paymentMethod)) {
            // Payment logic is hardcoded, making it impossible to replace or extend dynamically.
            System.out.println("Making payment via Credit Card: " + amount);

        } else if ("Debit Card".equals(paymentMethod)) {
            // Adding another payment method increases complexity.
            System.out.println("Making payment via Debit Card: " + amount);

        } else if ("UPI".equals(paymentMethod)) {
            // Payment logic repetition can lead to errors and lack of consistency.
            System.out.println("Making payment via UPI: " + amount);

        } else {
            // Unsupported methods throw exceptions instead of being handled more gracefully.
            throw new UnsupportedOperationException("Unsupported payment system");
        }

        // 3. Lack of Extensibility:
        //    - Each time a new payment method is introduced, this method grows larger.
        //    - It makes it difficult to test each payment type independently.

        // 4. Strategy Pattern Solution:
        //    - Instead of using this conditional logic, the Strategy Pattern suggests using 
        //      polymorphism to encapsulate each payment logic in a separate class.
        //    - The context (e.g., `PaymentService`) should delegate the payment execution 
        //      to the appropriate payment strategy, avoiding tight coupling and repeated logic.
    }
}
