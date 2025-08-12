package com.designpatterns.mediator;

public class Main {

	public static void main(String[] args) {

		ChatMediator chatRoom1 = new ChatRoom();

		ChatUser rahul = new ChatUser("Rahul", chatRoom1);
		ChatUser amit = new ChatUser("Amit", chatRoom1);
		ChatUser neha = new ChatUser("Neha", chatRoom1);

		chatRoom1.addUser(rahul);
		chatRoom1.addUser(amit);
		chatRoom1.addUser(neha);

		rahul.sendMessage("Hello Everyone");

		
		ChatMediator chatRoom2 = new ChatRoom();
		
		ChatUser manav = new ChatUser("Manav", chatRoom2);
		ChatUser shobha = new ChatUser("Shobha", chatRoom2);
		ChatUser anil = new ChatUser("Anil", chatRoom2);
		ChatUser mamata = new ChatUser("Mamata", chatRoom2);
		
		chatRoom2.addUser(manav);
		chatRoom2.addUser(shobha);
		chatRoom2.addUser(anil);
		chatRoom2.addUser(mamata);
		
		System.out.println();
		shobha.sendMessage("Welcome to the our new chat room");


	}

}
