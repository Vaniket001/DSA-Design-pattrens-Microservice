package com.designpatterns.adapter;

public class Client {

	public static void main(String[] args) {
		
		NotificationService email = new EmailNotificationService();
		email.send("customer@codingminutes.com", "Oreder Confirmation", "Your order has been recieved!");
		
		System.out.println();
		
		NotificationService emaiViaSendGrid = new SendGridAdapter(new SendGridService());
		emaiViaSendGrid.send("customer@codingminutes.com", "Oreder Confirmation", "Your order has been recieved!");
		
	}

}
