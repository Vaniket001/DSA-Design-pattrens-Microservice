package com.project.queue;

public class LinkedListQueue {

	private static Node head;
	private static Node tail;
	private int size;

	public static void main(String[] args) {

		LinkedListQueue queue = new LinkedListQueue();

		queue.insert(5);
		queue.insert(10);
		queue.insert(15);
		queue.insert(20);
		queue.insert(25);
		queue.insert(30);

		System.out.println("Size :: " + queue.size());
		System.out.println("Peeked Element :: " + queue.peek());
		queue.display();

		queue.remove();
		queue.remove();
		queue.remove();
		
		System.out.println("<<<<<<<<<<<>>>>>>>>>>>>>>");
		
		System.out.println("Size :: " + queue.size());
		System.out.println("Peeked Element :: " + queue.peek());
		queue.display();
	}

	public LinkedListQueue() {
		this.size = 0;
	}

	public int size() {
		return this.size;
	}

	public void insert(int vaule) {
		Node node = new Node(vaule);

		if (tail == null) {
			head = node;
			tail = node;
			this.size++;
			return;
		}
		tail.next = node;
		tail = node;
		this.size++;
	}

	public int remove() {
		if (head == null) {
			System.out.println("Queue is empty");
			return -1;
		}
		int removedValue = head.data;
		head = head.next;
		this.size--;
		return removedValue;
	}

	public int peek() {
		if (head == null) {
			System.out.println("Queue is empty");
			return -1;
		}
		return head.data;
	}

	public void display() {
		Node temp = head;
		while (temp != null) {
			System.out.print(temp.data + " -> ");
			temp = temp.next;
		}
		System.out.println("null");
	}

	private static class Node {
		private Node next;
		private int data;

		public Node(int data) {
			this.data = data;
		}
	}
}
