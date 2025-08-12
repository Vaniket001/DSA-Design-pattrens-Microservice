package coding.dsa.queue;

import java.util.LinkedList;
import java.util.Queue;

public class JavaQueue {

	public static void main(String[] args) {

		Queue<Integer> queue =  new LinkedList<>();
		queue.add(5);
		queue.add(19);
		queue.add(8);
		queue.add(16);
		queue.add(7);
		
		System.out.println(queue.remove());
		System.out.println(queue.remove());
		System.out.println(queue.remove());
		System.out.println(queue.remove());
		System.out.println(queue.remove());
		
	}

}
