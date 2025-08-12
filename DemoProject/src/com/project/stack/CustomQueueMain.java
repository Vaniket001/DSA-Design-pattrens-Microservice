package com.project.stack;

public class CustomQueueMain {

	public static void main(String[] args) {

		CustomQueue cq = new CustomQueue(4);
		
		System.out.println(cq.isEmpty());
		cq.insert(5);
		cq.insert(10);
		cq.insert(15);
		cq.insert(20);
		cq.insert(25);
		
		System.out.println(cq.remove());
		System.out.println(cq.remove());
		System.out.println(cq.remove());
		System.out.println(cq.remove());
		System.out.println(cq.remove());
		System.out.println(cq.remove());
		
		
	}

}
