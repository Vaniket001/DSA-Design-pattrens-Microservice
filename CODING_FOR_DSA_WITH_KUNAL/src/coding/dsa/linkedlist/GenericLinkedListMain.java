package coding.dsa.linkedlist;

public class GenericLinkedListMain {

	// size()
	//addFirst(int value)
	//addLast(int value)
	//add(int value, int index)
	//deleteFirst()
	//deleteLast()
	//delete(int index)
	//get(int index)
	//display()
	public static void main(String[] args) {

		GenericLinkedList<Integer> list = new GenericLinkedList<>();
		
		list.addFirst(5);
		list.addFirst(15);
		list.addFirst(25);
		
		list.addLast(100);
		
		list.addFirst(35);
		list.addFirst(45);
		
		list.addLast(50);
		list.addLast(60);
		
		list.addFirst(55);
		list.addLast(500);
		
		list.display();
		System.out.println(list.size());
		
		list.add(555, 3);
		list.display();
		System.out.println(list.size());
		
		list.deleteFirst();
		list.display();
		System.out.println(list.size());
		
		list.deleteLast();
		list.display();
		System.out.println(list.size());
		
		list.delete(2);
		list.display();
		System.out.println(list.size());
		
		list.reverse();
		list.display();
	}

}
