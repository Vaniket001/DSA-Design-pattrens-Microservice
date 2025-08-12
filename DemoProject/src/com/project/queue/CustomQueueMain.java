package com.project.queue;

public class CustomQueueMain {

	public static void main(String[] args) throws Exception {
		
		CustomQueue queue1 = new CustomQueue();
//		CustomQueue queue = new CustomQueue(4);
		CustomQueue queue = new DynamicQueue(3);
		
		System.out.println("Size :: " + queue.size());
//		System.out.println("Front :: " + queue.front());
//		System.out.println("Removed :: " + queue.remove());
		
		queue.insert(10);
		queue.insert(20);
		queue.insert(30);
		queue.insert(40);
		queue.insert(50);
		
		System.out.println("Size :: " + queue.size());
		
		System.out.println("Front :: " + queue.front());
		System.out.println("Removed :: " + queue.remove());
		System.out.println("Front :: " + queue.front());
		
		System.out.println("Size :: " + queue.size());
		
	}

}
