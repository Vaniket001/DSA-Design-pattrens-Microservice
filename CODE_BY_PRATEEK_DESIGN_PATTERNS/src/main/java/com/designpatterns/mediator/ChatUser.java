package com.designpatterns.mediator;


public class ChatUser {

	private String name;
	private ChatMediator mediator;

	public ChatUser(String name, ChatMediator mediator) {
		this.name = name;
		this.mediator = mediator;
	}

	public void sendMessage(String msg) {
		System.out.println(this.name + " sending a message : " + msg);
		mediator.sendMessage(msg, this);
	}
	
	public void recieveMessage(String msg, ChatUser sender) {
		System.out.println("Send by : " +  sender.getName() + ", Recieved By : " + this.name + ", Message : " + msg);
	}

	public String getName() {
		return this.name;
	}

}
