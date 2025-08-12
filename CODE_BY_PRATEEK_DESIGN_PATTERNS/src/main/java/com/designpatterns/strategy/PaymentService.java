package com.designpatterns.strategy;

public class PaymentService {

	private PaymentStrategy paymentStrategy;
	
	public void setPaymentStrategy(PaymentStrategy paymentStrategy) {
		this.paymentStrategy = paymentStrategy;
	}
	
	public void pay(double amount) {
		paymentStrategy.processPayment(amount);
	}
}
