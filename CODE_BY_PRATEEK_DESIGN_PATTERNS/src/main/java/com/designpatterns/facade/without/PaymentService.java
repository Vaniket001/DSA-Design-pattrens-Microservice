package com.designpatterns.facade.without;

//MicroService for Payment Management
public class PaymentService {
	
	public String getPaymentDetails(String paymentId) {
		//Simulate fetching payment details
		return "User details for paymentId: " + paymentId;
	}

}
