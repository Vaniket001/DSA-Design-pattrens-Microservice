package coding.dsa.linkedlist;

public class CustomLinkedList {

	private Node head;
	private Node tail;
	private int size;

	public CustomLinkedList() {
		this.size = 0;
	}

	public int size() {
		return this.size;
	}

	public void addFirst(int value) {
		Node node = new Node(value);
		node.next = head;
		head = node;

		if (tail == null) {
			tail = head;
		}
		size++;
	}
	
	public void addLast(int value) {
		
		if(tail == null) {
			addFirst(value);
			return;
		}
		
		Node node = new Node(value);
		tail.next = node;
		tail = node;
		size++;
	}
	
	public void add(int value, int index) {
		
		if(index == 0) {
			addFirst(value);
			return;
		}
		
		if(index == size) {
			addLast(value);
			return;
		}
		
		Node temp = head;
		int count = 1;
		while(count < index) {
			temp = temp.next;
			count++;
		}
		Node node = new Node(value,temp.next);
		temp.next = node;
		size++;
		
	}
	// add element at a index via recursion...
	public void addRecur(int value , int index) {
		head = addRecur(value, index, head);
	}
	
	private Node addRecur(int value, int index, Node node) {
		
		if(index == 0) {
			Node newNode = new Node(value);
			newNode.next = node;
			size++;
			return newNode;
		}
		
		node.next = addRecur(value, index-1, node.next);
		return node;
	}
	
	public int deleteFirst() {
		int val = head.value;
		head = head.next;
		if(head == null) {
			tail = head;
		}
		size--;
		return val;
	}
	
	public int deleteLast() {
		if(size <= 1) {
			deleteFirst();
		}
		Node secondLastNode = get(size-2);
		int lastValue = tail.value;
		tail = secondLastNode;
		tail.next = null;
		size--;
		return lastValue;
	}
	
	public int delete(int index) {
		if(index == 0) {
			deleteFirst();
		}
		if(index == size-1) {
			deleteLast();
		}
		Node preNode = get(index-1);
		int value = preNode.next.value;
		preNode.next = preNode.next.next;
		size--;
		return value;
	}
	
	public Node get(int index) {
		Node node = head;
		for(int i=0; i<index; i++) {
			node= node.next;
		}
		return node;
	}
	
	public Node find(int val) {
		
		Node node = head;
		
		while(node != null) {
			if(node.value == val) {
				return node;
			}
			node = node.next;
		}
		return null;
	}

	public void display() {
		Node temp = head;
		while (temp != null) {
			System.out.print(temp.value + " -> ");
			temp = temp.next;
		}
		System.out.println(temp);
	}

	private class Node {

		private int value;
		private Node next;

		public Node(int value) {
			this.value = value;
		}

		public Node(int value, Node next) {
			this.value = value;
			this.next = next;
		}
	}

}
