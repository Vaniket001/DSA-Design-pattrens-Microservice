package com.solidprinciples.dip.good;

public class EmailService implements NotificationChannel {

	@Override
	public void send(String msg) {
		System.out.println("Sending Email : " + msg);
	}

}
