package com.designpatterns.strategy;

public class UPIPayment implements PaymentStrategy {

	@Override
	public void processPayment(double amount) {
		System.out.println("Making payment via UPI :: " + amount);
	}

}
