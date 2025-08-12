package com.designpatterns.strategy;

public class DebitCardPayment implements PaymentStrategy {

	@Override
	public void processPayment(double amount) {
		System.out.println("Making payment via Debit Card :: " + amount);
	}

}
