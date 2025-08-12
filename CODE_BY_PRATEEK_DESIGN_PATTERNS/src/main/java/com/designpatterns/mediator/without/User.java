package com.designpatterns.mediator.without;

public class User {
	
	private String name;
	
	public User(String name) {
		this.name = name;
	}
	
	public void sendMessage(String msg, User recipient) {
		System.out.println(this.name + " sending " + msg + " to " + recipient.name);
	}
	
	public String getName() {
		return this.name;
	}
}
