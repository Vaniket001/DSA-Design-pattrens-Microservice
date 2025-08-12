 package com.designpatterns.strategy;

public class Main {

	public static void main(String ...args) {
		
		PaymentService PaymentService = new PaymentService();
		
		PaymentService.setPaymentStrategy(new DebitCardPayment());
//		PaymentService.setPaymentStrategy(new UPIPayment());
//		PaymentService.setPaymentStrategy(new CreditCardPayment());
		PaymentService.pay(551);
	}
}
