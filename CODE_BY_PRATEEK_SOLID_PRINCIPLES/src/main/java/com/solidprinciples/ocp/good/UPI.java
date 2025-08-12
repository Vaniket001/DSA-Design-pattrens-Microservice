package com.solidprinciples.ocp.good;

public class UPI implements PaymentMethod {

	@Override
	public void pay(double amount) {

		/* Business logic */
		System.out.println("Making Payment via UPI " + amount);	
	}

}
