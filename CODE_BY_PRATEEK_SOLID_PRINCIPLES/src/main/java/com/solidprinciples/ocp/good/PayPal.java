package com.solidprinciples.ocp.good;

public class PayPal implements PaymentMethod {

	@Override
	public void pay(double amount) {
		
		/* Business logic */
		System.out.println("Making Payment via PayPal " + amount);

	}

}
