package coding.dsa.linkedlist.questions;

public class MyLinkedList {
	
	private Node head;
	private int size;
	
	public MyLinkedList() {
		this.size = 0;
	}
	
	public int size() {
		return this.size;
	}
	
	public void reverse() {
		Node prev= null;
		Node curr = head;
		while(curr != null) {
			Node temp = curr.next;
			curr.next = prev;
			prev= curr;
			curr = temp;
		}
		head = prev;
	}
	
	public void add(int data) {
		Node node = new Node(data);
		if(head == null) {
			head = node;
			size++;
			return;
		}
		Node temp = head;
		while(temp.next != null) {
			temp = temp.next;
		}
		size++;
		temp.next = node;
	}
	
	public void print() {
		Node temp = head;
		while(temp != null) {
			System.out.print(temp.value + " -> ");
			temp = temp.next;
		}
		System.out.println("null");
	}
	
	public int delete() {	
		Node temp = head;
		if(head == null) {
			return 0;
		}
		if(head.next == null) {
			int value = head.value;
			head = null;
			size--;
			return value;
		}
		
		while(temp.next.next != null) {
			temp = temp.next;
		}
		int value = temp.next.value;
		temp.next = null;
		size--;
		return value;
	}
	
	public Node middleNode(MyLinkedList list) {
		
		Node slow = list.head;
		Node fast = list.head;
		while(fast != null && fast.next != null) {
			slow = slow.next;
			fast = fast.next.next;
		}
		System.out.println("Slow Node Value is :: " + slow.value);
		return slow;
	}
	
	public void removeDuplicatesFromSortedList() {
		Node p1 = head;
		Node p2 = head.next;
		if(head == null || head.next == null) {
			return;
		}
		while(p2 != null) {
			if(p1.value != p2.value) {
				p1= p1.next;
				p2= p2.next;
			}else {
				p1.next = p2.next;
				p2 = p2.next;
				size--;
			}
			
		}
	}
	
	public MyLinkedList mergeTwoLists(MyLinkedList list1, MyLinkedList list2) {
		
		Node head1 = list1.head;
		Node head2 = list2.head;
		
		MyLinkedList ans = new MyLinkedList();
		while(head1 != null && head2 != null) {			
			if(head1.value > head2.value) {
				ans.add(head2.value);
				head2 = head2.next;
			}else {
				ans.add(head1.value);
				head1 = head1.next;
			}
		}
		while(head1 != null) {
			ans.add(head1.value);
			head1 = head1.next;
		}
		while(head2 != null) {
			ans.add(head2.value);
			head2 = head2.next;
		}
		
		return ans;
	}

	
	private class Node{
		
		private Node next;
		private int value;
		
		public Node(int value) {
			this.value = value;
		}
	}
}
