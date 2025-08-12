package coding.dsa.linkedlist;

public class CircularLinkedListMain {

	public static void main(String... args) {
		
		CircularLinkedList<String> list = new CircularLinkedList<>();
		
		list.add("B");
		list.add("Hello");
		list.add("A");
		list.add("World");
		list.add("M");
		list.add("Welcome");
		
		System.out.println("Size -> " + list.size());
		
		list.print();
		list.delete(5);
		System.out.println("Size -> " + list.size());
		list.print();
	}
}
