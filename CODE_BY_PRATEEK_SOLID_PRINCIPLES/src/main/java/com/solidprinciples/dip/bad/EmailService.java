package com.solidprinciples.dip.bad;

public class EmailService {

	public void sendEmail(String message) {
		System.out.println("Sending email : " + message);
	}
}
