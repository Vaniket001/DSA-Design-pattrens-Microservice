package com.solidprinciples.dip.good;

public class Main {

	public static void main(String... args) {
		
		NotificationService emailNotification = new NotificationService(new EmailService());
		emailNotification.notify("You order has been shipped");
		
		NotificationService smsNotification = new NotificationService(new SMSService());
		smsNotification.notify("OTP 1234");
	}
}
