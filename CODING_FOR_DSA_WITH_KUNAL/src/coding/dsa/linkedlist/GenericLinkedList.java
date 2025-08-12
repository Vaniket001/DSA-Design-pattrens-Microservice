package coding.dsa.linkedlist;

public class GenericLinkedList<T> {
	
	private class Node<T>{
		private T value;
		private Node<T> next;
		
		public Node(T value) {
			this.value = value;
		}
	}
	
	private Node<T> head;
	private Node<T> tail;
	private int size;
	
	public GenericLinkedList(){
		this.size = 0;
	}
	
	public int size() {
		return this.size;
	}
	
	public void addFirst(T value) {
		Node<T> node = new Node<>(value);
		node.next = head;
		head = node;
		
		if(tail == null) {
			tail = head;
		}
		size++;
	}
	
	public void addLast(T value) {
		if(tail == null) {
			addFirst(value);
			return;
		}
		Node<T> node = new Node<>(value);
		tail.next = node;
		tail = node;
		size++;
	}
	
	public void add(T value, int index) {
		
		Node<T> prevNode = get(index-1);
		Node<T> node  = new Node<>(value);
		node.next = prevNode.next;
		prevNode.next = node;
		size++;	
	}
	
	public T deleteFirst() {
		T value = head.value;
		head = head.next;
		if(head == null) {
			tail = head;
		}
		size--;
		return value;
	}
	
	public T deleteLast() {
		if(size <=1) {
			deleteFirst();
		}
		T value = tail.value;
		Node<T> node = get(size-2);
		tail = node;
		tail.next = null;
		size--;
		return value;
	}
	
	public T delete(int index) {
		if(index == 0) {
			deleteFirst();
		}
		if(index == size-1) {
			deleteLast();
		}
		Node<T> preNode = get(index-1);
		T value = preNode.next.value;
		preNode.next = preNode.next.next;
		size--;
		return value;
	}
	
	public Node<T> get(int index) {
		if(index == 0) {
			return head;
		}
		if(index == size -1) {
			return tail;
		}
		Node<T> node = head;
		for(int i=0; i<index; i++) {
			node = node.next;
		}
		return node;
	}
	
	public void reverse() {
		Node<T> prevNode = null;
		Node<T> currentNode = head;
		Node<T> nextNode = null;
		
		while(currentNode != null){
			nextNode = currentNode.next;
			currentNode.next = prevNode;
			prevNode = currentNode;
			currentNode = nextNode;
		}
		tail = head;
		head = prevNode;
	}
	
	public void display() {
		Node<T> temp = head;
		while(temp != null) {
			System.out.print(temp.value + " -> ");
			temp = temp.next;
		}
		System.out.println(temp);
	}

}
