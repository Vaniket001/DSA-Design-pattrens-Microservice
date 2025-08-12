package com.designpatterns.facade;

public class Client {

	public static void main(String[] args) {
		
		// Use the Facade to interact with the subsystems.
		// The client no longer needs to know about the individual services.
		Facade facade = new Facade();
		
		// Simplified interaction with the subsystems through the Facade.
		System.out.println(facade.getUserDetails("123"));
		System.out.println(facade.getOrderDetails("456"));
		System.out.println(facade.getPaymentDetails("789"));
	}
}