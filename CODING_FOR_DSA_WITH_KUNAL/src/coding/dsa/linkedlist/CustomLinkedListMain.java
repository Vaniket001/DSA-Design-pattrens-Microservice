package coding.dsa.linkedlist;

public class CustomLinkedListMain {

	public static void main(String[] args) {

		CustomLinkedList list = new CustomLinkedList();
		
		list.addFirst(12);
		list.addFirst(57);
		list.addFirst(2);
		
		list.addLast(97);
		list.addLast(45);
		
		
		list.addFirst(100);
		
		list.addLast(111);
		System.out.println("Size :: " + list.size());
		list.display();
		
		list.add(151, 5);
		System.out.println("deleteFirst : " + list.deleteFirst());
		System.out.println("Size :: " + list.size());
		list.display();	
		
		System.out.println("deleteLast : " + list.deleteLast());
		list.display();
		
		System.out.println(list.delete(3));
		list.display();
		
		list.addRecur(400, 4);
		list.display();
	}

}
