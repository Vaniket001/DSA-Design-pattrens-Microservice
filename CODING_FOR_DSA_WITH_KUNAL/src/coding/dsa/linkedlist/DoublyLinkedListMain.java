package coding.dsa.linkedlist;

public class DoublyLinkedListMain {

	public static void main(String[] args) {
		
		DoublyLinkedList list = new DoublyLinkedList();
		
		list.addFirst(30);
		list.addFirst(40);
		list.addFirst(50);
		list.addFirst(60);
		list.addFirst(70);
		
		list.display();
		list.displayRev();
		System.out.println("Size ::" + list.size());
	}

}
