package coding.dsa.linkedlist.questions;

public class PalindromLinkedList {

	public static void main(String[] args) {

		Node n1 = new Node(5);
		Node n2 = new Node(10);
		Node n3 = new Node(15);
		Node n4 = new Node(15);
		Node n5 = new Node(10);
		Node n6 = new Node(5);
		
		n1.next = n2;
		n2.next = n3;
		n3.next = n4;
		n4.next = n5;
		n5.next = n6;
		
		Node l1 = new Node(5);
		Node l2 = new Node(10);
		Node l3 = new Node(15);
		Node l4 = new Node(10);
		Node l5 = new Node(5);
		
		l1.next = l2;
		l2.next = l3;
		l3.next = l4;
		l4.next = l5;
		
		Node input = n1;
		
		print(input);
		
//		Node midNode = getMidNode(input);
//		System.out.println("MidNode :: " + midNode.value);
//		
//		Node reverseNode = reverse(input);
//		print(reverseNode);
		
		System.out.println("isPalindrome :: " + isPalindrome(input));
		
	}
	
	public static void print(Node head) {
		Node temp = head;
		while(temp != null) {
			System.out.print(temp.value + " -> ");
			temp = temp.next;
		}
		System.out.println("null");
	}
	
	public static Node getMidNode(Node head) {
		
		if(head == null || head.next == null) {
			return head;
		}
		Node slow = head;
		Node fast = head;
		
		while(fast.next != null && fast.next.next != null) {
			slow = slow.next;
			fast = fast.next.next;
		}
		return slow;
	}
	
	public static Node reverse(Node head) {
		
		if(head == null || head.next == null) {
			return head;
		}
		
		Node prev = null;
		Node curr = head;
		Node temp = null;
		
		while(curr != null) {
			temp = curr.next;
			curr.next = prev;
			prev = curr;
			curr = temp;
		}
		head = prev;
		return head;
	}
	
    public static boolean isPalindrome(Node head) {
    	
        if (head == null || head.next == null) {
            return true; // Empty or single-node list is palindrome
        }
    	
    	Node midNode = getMidNode(head);
    	Node reverseHead = reverse(midNode.next);
    	Node reverseHeadTemp = reverseHead;
    	
    	boolean flag = true;
    	Node firstHead = head;
    	while(reverseHead != null) {   		
    		if(firstHead.value != reverseHead.value) {
    			flag = false;
    			break;
    		}
    		firstHead = firstHead.next;
    		reverseHead = reverseHead.next;
    	}
    	midNode.next = reverse(reverseHeadTemp);
        return flag;
    }
    
    static class Node{
    	Node next;
    	int value;
    	
    	public Node() {}
    	
    	public Node(int value) {
    		this.value = value;
    	}
    }

}
