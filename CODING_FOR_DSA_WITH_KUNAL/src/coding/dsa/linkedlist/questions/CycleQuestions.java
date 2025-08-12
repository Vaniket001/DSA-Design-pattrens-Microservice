package coding.dsa.linkedlist.questions;

import java.util.HashSet;
import java.util.Set;

public class CycleQuestions {
	
	public static void main(String[] args) {
		ListNode n1 = new ListNode(1);
		ListNode n2 = new ListNode(2);
		ListNode n3 = new ListNode(3);
		ListNode n4 = new ListNode(4);
		ListNode n5 = new ListNode(5);
		n1.next = n2;
		n2.next = n3;
		n3.next = n4;
		n4.next = n5;
		n5.next = n2; 

		printListWithLoopDetection(n1);
		System.out.println("hasCycle :: " + hasCycle(n1)); 
	}
	
	public static boolean hasCycle(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;
        while(fast != null && fast.next != null){
            fast = fast.next.next;
            slow = slow.next;
            if(fast == slow){
            	 int count = 1;
                 ListNode temp = slow;
                 while(temp.next != slow){
                     temp = temp.next;
                     count++;
                 }
            	System.out.println("Size of the cycle : " + count);
                return true;
            }
        }
        
        return false;
    }
	
	public static void printListWithLoopDetection(ListNode head) {
		Set<ListNode> visited = new HashSet<>();
		ListNode current = head;
		 System.out.print("List: ");
		while(current != null) {
			if(visited.contains(current)) {
				System.out.print("(loop back to " + current.val + ")");
				break;
			}
			visited.add(current);
			System.out.print(current.val + " -> ");
			current = current.next;
		}
		System.out.println();
	}
	
	

	static class ListNode {
		int val;
		ListNode next;

		ListNode(int x) {
			val = x;
			next = null;
		}			
	}

}
