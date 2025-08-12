package com.project.stack;

public class CustomQueue {

	private static final int DEFAULT_SIZE = 10;
	protected int[] data;
	private int top = 0;

	public CustomQueue() {
		this(DEFAULT_SIZE);
	}

	public CustomQueue(int size) {
		this.data = new int[size];
	}
	
	public boolean insert(int item) {
		if(isFull()) {
			System.out.println("Queue is already full");
			return false;
		}
		this.data[top++] = item;
		return true;
	}
	public int remove() {
		if(isEmpty()) {
			System.out.println("Queue is already empty");
			return -1;
		}
		int removed = this.data[0];
		for(int i = 1; i < top; i++) {
			this.data[i - 1] = this.data[i];
		}
		top--;
		return removed;
	}
	
	public boolean isFull() {
		return top == data.length;
	}
	
	public boolean isEmpty() {
		return top == 0;
	}
}
