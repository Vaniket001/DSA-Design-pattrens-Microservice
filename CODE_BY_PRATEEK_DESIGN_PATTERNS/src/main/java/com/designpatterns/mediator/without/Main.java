package com.designpatterns.mediator.without;

public class Main {

	public static void main(String[] args) {
		
		// Creating User objects directly
		User rahul = new User("Rahul");
		User amit = new User("Amit");
		User neha = new User("Neha");
		
		// Rahul sends a message directly to Amit
		rahul.sendMessage("Hello", amit);
		// Rahul sends a message directly to Neha
		rahul.sendMessage("Hello", neha);

		// **VIOLATION OF MEDIATOR PATTERN**:
		// 1. Direct communication between User objects (Rahul, Amit, Neha) is happening.
		// 2. There is no central mediator to manage the communication between users.
		// 3. This creates tight coupling between User objects, making the system harder to maintain and extend.
		// 4. In the Mediator Pattern, all communication should go through a mediator, not directly between objects.
	}

}