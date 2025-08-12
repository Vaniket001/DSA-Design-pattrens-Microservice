package coding.dsa.linkedlist;

public class CircularLinkedList<T> {
	
	private Node head;
	private Node tail;
	private int size;
	
	public CircularLinkedList() {
		this.size = 0;
	}
	
	public int size() {
		return this.size;
	}
	
	public void add(T value) {
		
		Node node = new Node(value);
		if(head == null) {
			head = node;
			tail = head;
			size++;
			return;
		}
		
		tail.next = node;
		node.next = head;
		tail = node;
		size++;
	}
	
	public void print() {
		
		Node temp = head;
		while(temp != tail) {
			System.out.print(temp.value + " -> ");
			temp = temp.next;
		}
		System.out.println(temp.value);
	}
	
	public void delete(int index) {
		
		Node node = head;
		if(node == null) {
			return;
		}
		
		if(index == 0) {
			head = head.next;
			tail.next = head;
			size--;
			return;
		}
		
		for(int i =0; i< index-1; i++) {
			node = node.next;
		}
		if(node.next == tail) {
			tail = node;
			node.next = head;
			size--;
			return;
		}
		node.next = node.next.next;
		size--;
	}
	

	private class Node{
		private Node next;
		private T value;
		
		public Node(T value) {
			this.value = value;
		}
		
	}
}
