package com.project.linkedlist;

public class LinkedListMain {

	public static void main(String[] args) {

		CustomLinkedList<String> list = new CustomLinkedList<>();
		list.addFirst("G");
		list.addFirst("O");
		list.addLast("A");
		list.addLast(null);
		list.addFirst("Z");
		list.addLast("M");
		list.addLast("C");
		list.addFirst("B");

		System.out.println("Size : " + list.size());
		list.print();

		list.add("AA", 3);
		list.print();
		System.out.println("Size : " + list.size());

		System.out.println("deleted Value : " + list.deleteFirst());
		list.print();
		System.out.println("Size : " + list.size());

		System.out.println("deleted Value : " + list.deleteLast());
		list.print();
		System.out.println("Size : " + list.size());
		
		System.out.println("deleted Value : " + list.delete(2));
		list.print();
		System.out.println("Size : " + list.size());
		


	}

}
