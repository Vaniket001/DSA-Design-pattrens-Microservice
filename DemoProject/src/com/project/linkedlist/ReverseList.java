package com.project.linkedlist;

public class ReverseList {

	public static void main(String[] args) {

		Node n1=new Node(10);
		Node n2=new Node(20);
		Node n3=new Node(30);
		Node n4=new Node(40);
		Node n5=new Node(50);
		Node n6=new Node(60);
		Node n7=new Node(70);
		
		n1.next = n2;
		n2.next = n3;
		n3.next = n4;
		n4.next = n5;
		n5.next = n6;
		n6.next = n7;
		
		Node head = n1;
		print(head);
		
//		Node newHead = reverseInBetween(head, 1,7);
		Node reverseKHead = reverseKElement(head, 2);
		print(reverseKHead);
		
	}
	
	public static Node reverseKElement(Node head, int k) {
		
		if(head == null || head.next == null) {
			return head;
		}
		
		int p1 = 1;
		int p2 =k;
		int size = 0;
		Node temp = head;
		while(temp != null) {
			temp = temp.next;
			size++;
		}
		Node newHead = head;
		while(p2 <= size) {
			newHead = reverseInBetween(newHead,p1,p2);
			p1= p1+k;
			p2= p2+k;
		}
		
		return newHead;
	}
	
	public static void print(Node head) {
		
		while(head != null) {
			System.out.print(head.val + " -> ");
			head = head.next;
		}
		System.out.println("null");
	}
	
	public static Node reverseInBetween(Node head, int first, int last) {
		
		if(head == null || head.next == null || first == last) {
			return head;
		}
		
		Node slow = head;
		Node fast = head;
		for(int i =1; i<first; i++) {
			slow = fast;
			fast = fast.next;
		}
		Node newEnd = fast;
		
		Node prev = null;
		Node curr = fast;
		Node temp = null;
		for(int j = first; j <= last; j++) {
			temp = curr.next;
			curr.next = prev;
			prev = curr;
			curr = temp;
			
		}
		
		if(first <=1) {
			head = prev;
		}else {
			slow.next = prev;			
		}
		newEnd.next = curr;
		
		return head;
	}

	private static class Node{
		int val;
		Node next;
		
		public Node() {}
		public Node(int val) {
			this.val = val;
		}
	}
}
