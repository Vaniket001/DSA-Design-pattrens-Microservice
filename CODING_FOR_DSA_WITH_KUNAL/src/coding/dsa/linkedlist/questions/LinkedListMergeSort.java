package coding.dsa.linkedlist.questions;

public class LinkedListMergeSort {
	
	private Node head;
	private int size;
	
	public LinkedListMergeSort() {
		this.size = 0;
	}
	
	public static void main(String ...args) {
		
		LinkedListMergeSort list = new LinkedListMergeSort();
		list.add(8);
		list.add(5);
		list.add(13);
		list.add(25);
		list.add(12);
		list.add(15);
		list.add(7);
		
		list.print();
		
		 list.head = list.mergeSort(list.head);
		 list.print();
		
		
	}
	
	public Node mergeSort(Node head) {
		
		if(head == null || head.next == null) {
			return head;
		}
		Node middleNode = middle(head);
		Node secondHalf = middleNode.next;
		middleNode.next = null;
		Node left = mergeSort(head);
		Node right = mergeSort(secondHalf);
	
		return 	merge(left, right);
	}
	
	public Node middle(Node head) {
		Node slow = head;
		Node fast = head;
		while(fast.next != null && fast.next.next != null) {
			slow = slow.next;
			fast = fast.next.next;
		}
		return slow;
	}
	
	public Node merge(Node head1, Node head2) {
		Node temp = new Node();
		Node tail = temp;
		
		while(head1 != null && head2 != null) {
			if(head1.value <= head2.value) {
				tail.next = head1;
				tail = tail.next;
				head1 = head1.next;
			}else {
				tail.next = head2;
				tail = tail.next;
				head2 = head2.next;
			}
		}
		tail.next = head1 != null ? head1 : head2; 
		return temp.next;
	}
	
	
	
	public int size() {
		return this.size;
	}
	
	public void add(int data) {
		Node node = new Node(data);
		if(head == null) {
			head= node;
			size++;
			return;
		}
		Node temp = head;
		while(temp.next != null) {
			temp = temp.next;
		}
		temp.next = node;
		size++;
	}
	
	public void print() {
		Node temp = head;
		while(temp != null) {
			System.out.print(temp.value + " -> ");
			temp = temp.next;
		}
		System.out.println("null");
	}
	

	private class Node{
		private Node next;
		private int value;
		
		public Node() {}
		public Node(int value) {
			this.value = value;
		}
	}
}
