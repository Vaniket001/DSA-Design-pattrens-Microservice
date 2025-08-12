package com.designpatterns.adapter.without;

public class SendGridService {

	public void sendEmail(String recipient, String title, String content) {
		System.out.println("Sending email via SendGrid to " + recipient);
		System.out.println("Title : " + title);
		System.out.println("content : " + content);
	}
}
