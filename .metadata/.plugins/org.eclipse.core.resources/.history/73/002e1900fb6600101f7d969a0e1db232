package com.solidprinciples.ocp.good;

public class Main {

	public static void main(String... args) {
		
		PaymentMethod debitCard = new DebitCard();
		PaymentMethod creditCard = new CreditCard();
		PaymentMethod payPal = new PayPal();
		
		/* Adding one additional payment method = UPI */
		PaymentMethod upi = new UPI();
		
		PaymentProcessor paymentProcessor = new PaymentProcessor();
		paymentProcessor.processPayment(payPal, 121.0);
		paymentProcessor.processPayment(debitCard, 201.0);
		paymentProcessor.processPayment(creditCard, 90.0);
		   
		paymentProcessor.processPayment(upi, 1000.0);
		
	}
}
