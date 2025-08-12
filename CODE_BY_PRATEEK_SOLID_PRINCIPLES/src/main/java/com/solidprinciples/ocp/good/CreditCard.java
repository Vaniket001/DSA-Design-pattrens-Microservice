package com.solidprinciples.ocp.good;

public class CreditCard implements PaymentMethod {

	@Override
	public void pay(double amount) {
		
		/* Business logic */
		System.out.println("Making Payment via Credit Card " + amount);	
	}

}
