package com.designpatterns.facade.without;

public class Client {

	public static void main(String[] args) {
		
		// Violation: The client is directly interacting with multiple services.
		// This tightly couples the client to the subsystems, making the code harder to maintain
		// and more complex to use.
		UserService userService = new UserService();
		OrderService orderService = new OrderService();
		PaymentService paymentService =  new PaymentService();
		
		// Violation: The client is responsible for managing the interactions with the subsystems.
		// This increases the complexity of the client code and violates the principle of separation of concerns.
		System.out.println(userService.getUserDetails("123"));
		System.out.println(orderService.getOrderDetails("456"));
		System.out.println(paymentService.getPaymentDetails("789"));
	}
}