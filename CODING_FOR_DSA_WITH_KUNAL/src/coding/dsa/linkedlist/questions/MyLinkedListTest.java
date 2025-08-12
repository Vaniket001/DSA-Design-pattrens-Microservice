package coding.dsa.linkedlist.questions;

public class MyLinkedListTest {

	public static void main(String[] args) {

//		MyLinkedList list = new MyLinkedList();
//		
//		list.add(1);
//		list.add(1);
//		list.add(1);
//		list.add(3);
//		list.add(3);
//
//		list.print();
//		
//		list.removeDuplicatesFromSortedList();
//		list.print();
//		System.out.println("Size -> " + list.size());
		
		MyLinkedList list1 = new MyLinkedList();
		list1.add(5);
		list1.add(8);
		list1.add(9);
		list1.add(12);
		list1.add(15);
		list1.print();
		MyLinkedList list2 = new MyLinkedList();
		list2.add(6);
		list2.add(7);
		list2.add(14);
		list2.add(20);
		list2.print();
		MyLinkedList list = new MyLinkedList();
		MyLinkedList ans = list.mergeTwoLists(list1, list2);
		ans.print();
		
		ans.reverse();
		ans.print();
		ans.middleNode(ans);
	}

}
