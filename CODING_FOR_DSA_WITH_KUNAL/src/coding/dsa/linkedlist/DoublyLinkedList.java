package coding.dsa.linkedlist;

public class DoublyLinkedList {

	private Node head;
	private Node tail;
	private int size;

	public DoublyLinkedList() {
		this.size = 0;
	}

	public int size() {
		return this.size;
	}

	public void addFirst(int value) {
		Node node = new Node(value);
		if(tail == null) {
			tail = node;
		}
//		if(head == null) {
//			head= node;
//			return;
//		}
		
		node.next = head;
		node.prev = null;
		if (head != null) {
			head.prev = node;
		}
		head = node;
		size++;
	}

	public void display() {
		Node temp = head;
		while (temp != null) {
			System.out.print(temp.value + " -> ");
			temp = temp.next;
		}
		System.out.println(temp);
	}

	public void displayRev() {
		Node temp = tail;
		while (temp != null) {
			System.out.print(temp.value + " -> ");
			temp = temp.prev;
		}
		System.out.println(temp);
	}

	private class Node {
		private int value;
		private Node next;
		private Node prev;

		public Node(int value) {
			this.value = value;
		}

		public Node(int value, Node next, Node prev) {
			this.value = value;
			this.next = next;
			this.prev = prev;
		}
	}
}
