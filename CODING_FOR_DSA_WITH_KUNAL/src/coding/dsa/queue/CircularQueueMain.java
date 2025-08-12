package coding.dsa.queue;

public class CircularQueueMain {

	public static void main(String[] args) throws Exception {

//		CircularQueue circularQueue = new CircularQueue(3);
		
		CircularQueue circularQueue = new DynamicQueue(3);

		circularQueue.insert(17);
		circularQueue.insert(21);
		circularQueue.insert(15);
		circularQueue.insert(27);

		
		circularQueue.display();

		System.out.println(circularQueue.front());

		System.out.println(circularQueue.remove());
		System.out.println(circularQueue.front());
		
		circularQueue.display();
		
		circularQueue.insert(31);
		System.out.println(circularQueue.front());

		circularQueue.display();

	}

}
