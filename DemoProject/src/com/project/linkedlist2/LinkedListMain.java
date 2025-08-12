package com.project.linkedlist2;

public class LinkedListMain {

	public static void main(String[] args) {
		
		CustomLinkedList cl = new CustomLinkedList();
		cl.insertFirst(10);
		cl.insertFirst(15);
		cl.insertFirst(20);
		
		cl.insertLast(51);
		cl.insertLast(61);
		cl.insertLast(71);
		
		cl.insertFirst(25);
		cl.insertFirst(30);
		cl.insertFirst(35);
		
		System.out.println("size :: " + cl.size());
		cl.display();
		
		cl.insert(100, 2);
		System.out.println("size :: " + cl.size());
		cl.display();
		
		cl.deleteLast();
		System.out.println("size :: " + cl.size());
		cl.display();
		
		cl.delete(2);
		System.out.println("size :: " + cl.size());
		cl.display();
		
//		cl.reverse1();
		cl.reverseRecu(cl.head);
		System.out.println("size :: " + cl.size());
		cl.display();
		
	}

}
