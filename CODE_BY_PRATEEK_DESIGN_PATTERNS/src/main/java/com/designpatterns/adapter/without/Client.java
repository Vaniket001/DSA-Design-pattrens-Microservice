package com.designpatterns.adapter.without;

public class Client {

	public static void main(String[] args) {
		
		// Using the EmailNotificationService that implements NotificationService
        NotificationService email = new EmailNotificationService();
        email.send("customer@codingminutes.com", "Order Confirmation", "Your order has been received!");
        
     // NotificationService emailWithSendGrid = new SendGridService(); // This line gives an error
     // Reason: SendGridService is an external service and does not implement the NotificationService interface.
     // As a result, the client cannot directly use SendGridService with NotificationService's expected methods.


        /*
         * Violation of the Adapter Pattern:
         * 
         * 1. **Direct Dependency on External Services**:
         *    - The client code attempts to use `SendGridService`, which is an external service, but it does not conform to the `NotificationService` interface.
         *    - This creates a coupling issue as the client cannot work with any service that does not adhere to the `NotificationService` interface.
         * 
         * 2. **Lack of Abstraction**:
         *    - The client directly interacts with `SendGridService`, which tightly couples it to the implementation of the external service.
         *    - If `SendGridService` changes its API or is replaced by another service, the client code must also be updated, violating the Open-Closed Principle (OCP).
         * 
         * 3. **No Adapter Implementation**:
         *    - An adapter should have been implemented to bridge the gap between `SendGridService` and the `NotificationService` interface.
         *    - The adapter would allow the client to use `SendGridService` as if it were a `NotificationService` without modifying the client code.
         */
        
        // NotificationService emailWithSendGrid = new SendGridService(); // This line gives an error
        // Because `SendGridService` does not implement `NotificationService`.

        /*
         * **Solution**:
         * - Create a `SendGridAdapter` that implements `NotificationService`.
         * - Inside the adapter, delegate the `send()` method to `SendGridService`.
         * - This allows the client to use `SendGridService` seamlessly through the `NotificationService` interface.
         */
		

	}

}
