package com.solidprinciples.ocp.bad;

public class PaymentProcessor {

	public void processPayment(String paymentMethod, double amount) throws IllegalArgumentException {

		if ("CreditCard".equals(paymentMethod)) {

			/* Business logic */
			System.out.println("Making Payment via Credit Card" + amount);

		} else if ("DebitCard".equals(paymentMethod)) {

			/* Business logic */
			System.out.println("Making Payment via Debit Card" + amount);

		} else if ("PayPal".equals(paymentMethod)) {

			/* Business logic */
			System.out.println("Making Payment via PayPal" + amount);

			/*
			 * Note: Adding a new payment method (e.g., UPI) in the future will violate the
			 * Open-Closed Principle (OCP). Consider re-factoring the design to make it open
			 * for extension and closed for modification.
			 */

		} else {
			throw new IllegalArgumentException("Unsupported payment method" + paymentMethod);
		}
	}

}
