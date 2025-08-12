package com.designpatterns.mediator;

public interface ChatMediator {
	
	void sendMessage(String msg, ChatUser user);
	
	void addUser(ChatUser user);

}
