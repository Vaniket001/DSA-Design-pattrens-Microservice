package com.project.linkedlist2;

public class CustomLinkedList {
	
	public Node head;
	private Node tail;
	
	private int size;
	
	public CustomLinkedList() {
		this.size = 0;
	}
	
	public int size() {
		return this.size;
	}
	
	public void reverse() {// 35 -> 30 -> 25 -> 20 -> 15 -> 10 -> 51 -> 61 -> null
		Node prev = null;
		while(head != null) {
			Node temp = head;
			head = head.next;
			temp.next = prev;
			prev = temp;	
		}
		head = prev;
	}
	
	public void reverse1() {// 1 -> 2-> 3- > 4
		Node prev = null;
		Node current = head;
		while(current != null) {
			Node nextNode = current.next;
			current.next = prev;
			prev = current;
			current = nextNode;
		}
		head = prev;
	}
	
	public void reverseRecu(Node node) {// 35 -> 30 -> 25 -> 20 -> 15 -> 10 -> 51 -> 61 -> null
		if(node == tail) {
			head =  tail;
			return;
		}
		reverseRecu(node.next);
		tail.next = node;
		tail = node;
		tail.next = null;
	}
	
	public void insertFirst(int val) {
		Node node = new Node(val);
		node.next = head;
		head = node;
		if(tail == null) {
			tail = head;
		}
		size++;
	}
	
	public void insertLast(int val) {
		if(head == null) {
			insertFirst(val);
			return;
		}
		Node node = new Node(val);
		tail.next = node;
		tail = node;
		size++;
	}
	
	public void insert(int val, int index) {// 0 1 2 3
		if(index == 0) {
			insertFirst(val);
			return;
		}
		if(index == size) {
			insertLast(val);
			return;
		}
		Node temp = head;
		for(int i = 0; i < index - 1; i++) {
			temp = temp.next;
		}
		Node node = new Node(val);
		node.next = temp.next;
		temp.next = node;
		size++;
	}
	
	public int deleteFirst() {
		int deletedValue = head.value;
		head = head.next;
		if(head == null) {
			tail = null;
		}
		size--;
		return deletedValue;
	}
	
	public int deleteLast(){
		if(head == tail) {
			int val = head.value;
			head = null;
			tail = null;
			size--;
			return val;
		}
		Node temp = head;
		while(temp.next.next != null) {
			temp = temp.next;
		}
		int val = tail.value;
		temp.next = null;
		tail = temp;
		size--;
		return val;
	}
	
	public int delete(int index) {
		if(index == 0) {
			return deleteFirst();
		}
		if(index == size - 1) {
			return deleteLast();
		}
		Node temp = head;
		for(int i = 1; i < index; i++) {
			temp = temp.next;
		}
		int val = temp.next.value;
		temp.next = temp.next.next;
		size--;
		return val;
	}
	
	public void display() {
		Node temp = head;
		while(temp != null) {
			System.out.print(temp.value + " -> ");
			temp = temp.next;
		}
		System.out.println("null");
	}
	
	

	private static class Node{
		
		private int value;
		private Node next;
		
		public Node(int value) {
			this.value = value;
		}
		
		public Node(Node next, int value) {
			this.next = next;
			this.value = value;
		}
	}
}
