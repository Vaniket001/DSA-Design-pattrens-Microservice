package com.designpatterns.strategy;

public class CreditCardPayment implements PaymentStrategy {

	@Override
	public void processPayment(double amount) {
		System.out.println("Making payment via Credit Card :: " + amount);
	}

}
