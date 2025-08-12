package com.designpatterns.strategy.without;

public class Main {

	public static void main(String... args) {
		
		PaymentService paymentService = new PaymentService();
		
//		paymentService.processPayment("UPI", 125.0);
//		paymentService.processPayment("Credit Card", 550.0);
		paymentService.processPayment("Debit Card", 200.0);
//		paymentService.processPayment("Pay Pal", 350.0);
	}
}
