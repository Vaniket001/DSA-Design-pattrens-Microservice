package coding.dsa.queue;

public class CustomQueueMain {

	public static void main(String[] args) throws Exception {

		CustomQueue queue = new CustomQueue(15);
		queue.insert(15);
		queue.insert(8);
		queue.insert(112);
		queue.insert(17);
		queue.insert(81);
		queue.insert(35);
		
		System.out.println(queue.front());
		queue.display();
		
		queue.remove();
		queue.remove();
		queue.remove();
		
		System.out.println(queue.front());
		queue.display();
		
	}

}
