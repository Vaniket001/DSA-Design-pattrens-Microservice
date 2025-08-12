package coding.dsa.queue;

import java.util.ArrayDeque;
import java.util.Deque;

public class JavaDeque {

	public static void main(String[] args) {

		Deque<Integer> deque = new ArrayDeque<>();
		
		deque.add(15);
		deque.addFirst(45);
		deque.add(24);
		
		System.out.println(deque.remove());
		System.out.println(deque.remove());
		System.out.println(deque.remove());
	}

}
