package com.project.linkedlist;

public class CustomLinkedList<T> {

	private Node head;
	private Node tail;
	private int size;

	public CustomLinkedList() {
		this.size = 0;
	}

	public int size() {
		return this.size;
	}

	public void addFirst(T data) {

		Node node = new Node(data);
		node.next = head;
		head = node;

		if (tail == null) {
			tail = head;
		}
		size++;
	}

	public void addLast(T data) {
		Node node = new Node(data);

		if (head == null) {
			addFirst(data);
			return;
		}

		tail.next = node;
		tail = node;
		size++;
	}

	public void add(T data, int index) {

		Node node = new Node(data);
		if (index == 0) {
			addFirst(data);
			return;
		}
		if (index == size - 1) {
			addLast(data);
			return;
		}

		Node preNode = getNode(index - 1);
		node.next = preNode.next;
		preNode.next = node;

		size++;
	}

	public T deleteFirst() {
		Node node = head;
		head = head.next;
		size--;
		return node.value;
	}

	public T deleteLast() {
		Node node  = getNode(size-2);
		T deleteValue = node.value;
		tail = node;
		node.next = null;
		size--;	
		return deleteValue;
	}
	
	public T delete(int index) {
		Node node = getNode(index-1);
		T deleteValue = node.next.value;
		node.next = node.next.next;
		size--;
		return deleteValue;
	}

	private Node getNode(int index) {

		Node node = head;
		if (index == 0) {
			return head;
		}
		if (index == size - 1) {
			return tail;
		}

		for (int i = 0; i < index; i++) {
			node = node.next;
		}
		return node;
	}

	public void print() {
		Node temp = head;

		while (temp != null) {
			System.out.print(temp.value + " -> ");
			temp = temp.next;
		}
		System.out.println("null");
	}

	private class Node {

		private T value;
		private Node next;

		public Node(T value) {
			this.value = value;
		}
	}

}
