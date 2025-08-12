package com.project.linkedlist;

public class DoublyLinkedListMain {

	public static void main(String ...args) {
		
		DoublyLinkedList<Integer> list = new DoublyLinkedList<>();
		
		list.addFirst(5);
		list.addFirst(12);
		list.addLast(100);
		list.addFirst(201);
		list.addLast(11);
		
		list.add(4, 444);
		list.add(2, 2222);
		
		
		list.print();
		list.printRev();
	}
}
