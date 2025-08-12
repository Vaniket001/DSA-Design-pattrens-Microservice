package com.project.linkedlist;

public class ReverseNodesInKGroup {

	public static void main(String[] args) {
		Node n1 = new Node(10);
		Node n2 = new Node(20);
		Node n3 = new Node(30);
		Node n4 = new Node(40);
		Node n5 = new Node(50);
		Node n6 = new Node(60);
		Node n7 = new Node(70);
		Node n8 = new Node(80);
		Node n9 = new Node(90);

		n1.next = n2;
		n2.next = n3;
		n3.next = n4;
		n4.next = n5;
		n5.next = n6;
		n6.next = n7;
		n7.next = n8;
		n8.next = n9;

		Node head = n1;
		print(head);
		
		Node reverseNodeHead = reverseKGroupNode(head, 1);
		print(reverseNodeHead);

	}

	public static Node reverseKGroupNode(Node head, int k) {

		if (head == null || k == 1) {
			return head;
		}
		
		Node curr = head;
		Node prev = null;
		
		Node countTemp = head;
		int size =0;
		while(countTemp != null) {
			countTemp = countTemp.next;
			size++;
		}
		int totalMove = size/k;
		int count=0;
		
		while(count < totalMove) {
			Node last = prev;
			Node newEnd = curr;
			
			Node temp = null;
			for(int i =0;i<k;i++) {
				temp = curr.next;
				curr.next = prev;
				prev = curr;
				curr = temp;
			}
			if(last != null) {
				last.next = prev;
			}else {
				head = prev;
			}
			newEnd.next = curr;
			prev = newEnd;
			count++;
		}

		
		return head;
	}

	public static void print(Node head) {

		while (head != null) {
			System.out.print(head.val + " -> ");
			head = head.next;
		}
		System.out.println("null");
	}

	private static class Node {
		int val;
		Node next;

		public Node() {
		}

		public Node(int val) {
			this.val = val;
		}
	}

}
