package com.project.stack;

public class LinkedListStack {
	
	private static Node head;
	private int size = 0;
	
	public static void main(String[] args) {
		
		LinkedListStack stack = new LinkedListStack();
		
		stack.display();
		stack.push(5);
		stack.push(15);
		stack.push(25);
		stack.push(35);
		stack.push(45);
		stack.push(55);
		
		System.out.println(stack.size());
		stack.display();
		
		System.out.println(stack.pop());
		System.out.println(stack.pop());
		System.out.println(stack.size());
		stack.display();
		stack.displayRecursive(head);
		stack.displayReverse(head);
		System.out.println(stack.pop());
		stack.displayRecursive(head);
		stack.displayReverse(head);
	}
	
	
	
	public int size() {
		return this.size;
	}
	
	public void push(int value) {
		Node node = new Node(value);
		node.next = head;
		head = node;
		this.size++;
	}
	
	public int pop() {
		if(head == null) {
			System.out.println("Stack is empty");
			return -1;
		}
		int removed = head.data;
		head = head.next;
		this.size--;
		return removed;
	}
	
	public int peek() {
		if(head == null) {
			System.out.println("Stack is empty");
			return -1;
		}
		return head.data;
	}
	
	public void display() {
		Node temp = head;
		while(temp != null) {
			System.out.print(temp.data + " -> ");
			temp = temp.next;
		}
		System.out.println("null");
	}
	
	public void displayRecursive(Node node) {
		if(node == null) {
			System.out.println("null");
			return;
		}
		System.out.print(node.data + " -> ");
		displayRecursive(node.next);
	}
	
	public void displayReverse(Node node) {
		if(node == null) {
			return;
		}
		displayReverse(node.next);
		System.out.print(node.data + " -> ");
		if(node == head) {
			System.out.println("null");
		}
	}
	
	private static class Node{
		private Node next;
		private int data;
		
		public Node(int data) {
			this.data = data;
		}
	}

}
