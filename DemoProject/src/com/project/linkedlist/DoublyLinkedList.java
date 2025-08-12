package com.project.linkedlist;

public class DoublyLinkedList<T> {

	private Node head;
	private Node tail;
	private int size;
	
	public DoublyLinkedList(){
		this.size = 0;
	}
	
	public void addFirst(T data) {
		
		Node node = new Node(data);
		node.next = head;
		if(head !=null) {
			head.previous = node;			
		}
		head = node;
		
		if(tail == null) {
			tail = head;
		}
		size++;
	}
	
	public void addLast(T data) {
		
		Node node = new Node(data);
		if(head == null) {
			addFirst(data);
			return ;
		}
		
		tail.next = node;
		node.previous = tail;
		tail = node;
		size++;
	}
	
	public void add(int index, T data) {
		
		if(index == size-1) {
			addLast(data);
			return;
		}
		
		Node node = new Node(data);
		Node indexNode = getNode(index-1);
		
		node.next = indexNode.next;
		indexNode.next.previous = node;
		indexNode.next = node;
		node.previous = indexNode;
		size++;
	}
	
	private Node getNode(int index) {
		
		Node temp  = head;
		for(int i =0; i< index; i++) {
			temp = temp.next;
		}
		return temp;
	}
	
	public void print() {
		Node temp = head;
		
		while(temp != null) {
			System.out.print(temp.value + " -> ");
			temp = temp.next;
		}
		System.out.println("null");
	}
	
	public void printRev() {
		
		Node temp = tail;
		while(temp != null) {
			System.out.print(temp.value + " -> ");
			temp = temp.previous;
		}
		System.out.println("null");
	}
	
	
	
	
	
	private class Node{
		
		private Node next;
		private Node previous;
		private T value;
		
		public Node(T value) {
			this.value = value;
		}
	}
}
