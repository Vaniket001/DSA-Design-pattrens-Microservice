package com.solidprinciples.ocp.good;

public class DebitCard implements PaymentMethod  {

	@Override
	public void pay(double amount) {
		
		/* Business logic */
		System.out.println("Making Payment via Debit Card " + amount);

	}

}
