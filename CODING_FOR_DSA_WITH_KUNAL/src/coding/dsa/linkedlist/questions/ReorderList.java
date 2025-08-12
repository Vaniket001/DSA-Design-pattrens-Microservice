package coding.dsa.linkedlist.questions;

public class ReorderList {

	public static void main(String[] args) {
		
		Node n1 = new Node(1);
		Node n2 = new Node(2);
		Node n3 = new Node(3);
		Node n4 = new Node(4);
		Node n5 = new Node(5);
		
		n1.next = n2;
		n2.next = n3;
		n3.next = n4;
		n4.next = n5;
		
		Node l1 = new Node(1);
		Node l2 = new Node(2);
		Node l3 = new Node(3);
		Node l4 = new Node(4);
		Node l5 = new Node(5);
		Node l6 = new Node(6);
		
		l1.next = l2;
		l2.next = l3;
		l3.next = l4;
		l4.next = l5;
		l5.next = l6;
		
		Node head = n1;
		
		print(head);
		reorderList(head);
		print(head);
		

	}
	
	public static void reorderList(Node head) {
		
		if(head == null || head.next == null) {
			return;
		}
		
		Node mid = midNode(head);
		Node firstHead = head;
		Node secondHead = reverse(mid);
		
		Node temp = null;
		while(firstHead != null && secondHead != null) {
			temp = firstHead.next;
			firstHead.next = secondHead;
			firstHead = temp;
			
			temp = secondHead.next;
			secondHead.next = firstHead;
			secondHead = temp;
		}
		
		if(firstHead != null) {
			firstHead.next = null;
		}
	}
	
	public static void print(Node head) {
		while(head != null) {
			System.out.print(head.value + " -> ");
			head = head.next;
		}
		System.out.println("null");
	}
	
	private static Node midNode(Node head) {
		Node slow = head;
		Node fast = head;
		while(fast != null && fast.next != null) {
			slow = slow.next;
			fast = fast.next.next;
		}
		return slow;		
	}
	
	private static Node reverse(Node head) {
		Node prev = null;
		Node curr = head;
		Node temp = null;
		while(curr != null) {
			temp = curr.next;
			curr.next = prev;
			prev = curr;
			curr = temp;
		}
		return prev;
	}
	
	private static class Node{	
		int value;
		Node next;
		
		public Node() {}
		public Node(int value) {
			this.value = value;
		}
	}

}
