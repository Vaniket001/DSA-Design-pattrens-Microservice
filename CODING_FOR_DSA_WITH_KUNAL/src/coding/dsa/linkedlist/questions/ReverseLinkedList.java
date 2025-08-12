package coding.dsa.linkedlist.questions;

public class ReverseLinkedList {

	public static void main(String[] args) {

		Node n1 = new Node(5);
		Node n2 = new Node(25);
		Node n3 = new Node(10);
		Node n4 = new Node(30);
		Node n5 = new Node(20);
		Node n6 = new Node(15);

		n1.next = n2;
		n2.next = n3;
		n3.next = n4;
		n4.next = n5;
		n5.next = n6;

		print(n1);
//		Node newHead = reverse1(n1);
//		print(newHead);
		
		reverseBetween(n1,1,5);
	}

	public static Node reverse(Node head) {

		Node previous = null;
		Node current = head;
		while (current != null) {
			Node temp = current.next;
			current.next = previous;
			previous = current;
			current = temp;
		}
		return previous;
	}

	public static Node reverse1(Node head) {

		Node previous = null;
		Node current = head;
		Node temp = current.next;
		while (current != null) {
			current.next = previous;
			previous = current;
			current = temp;
			if (temp != null)
				temp = temp.next;
		}
		return previous;
	}

	public static Node reverseBetween(Node head, int left, int right) {// 2 5 7 9 3 8		
		if(left == right) {
			return head;
		}
		if(head == null) {
			return head;
		}		
		Node prev= null;
		Node curr = head;
		for(int i=1; i<left; i++) {
			prev = curr;
			curr = curr.next;
		}
		Node prevLeftNode = prev;
		Node startNode = curr;
		
		Node temp = null;
		for(int i=0; i<right-left+1; i++) {
			temp = curr.next;
			curr.next = prev;
			prev = curr;
			curr = temp;
		}
		if(prevLeftNode != null) {
			prevLeftNode.next = prev;
		}else {
			head = prev;
		}
		startNode.next = curr;
		print(head);
		return head;
	}

	public static void print(Node head) {
		Node temp = head;
		while (temp != null) {
			System.out.print(temp.value + " -> ");
			temp = temp.next;
		}
		System.out.println("null");
	}

	static class Node {
		Node next;
		int value;

		public Node() {
		}

		public Node(int value) {
			this.value = value;
		}
	}

}
