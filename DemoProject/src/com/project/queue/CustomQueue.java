package com.project.queue;

public class CustomQueue {

	protected int []data;
	private static final int DEFAULT_CAPACITY = 10;
	private int top = 0;
	
	public CustomQueue() {
		this(DEFAULT_CAPACITY);
	}
	public CustomQueue(int capacity) {
		this.data = new int[capacity];
	}
	
	public int size() {
		return top;
	}
	
	public boolean insert(int item) {
		if(isFull()) {
			System.out.println("Queue is already full, can't be inserted further");
			return false;
		}
		this.data[top++] = item;
		return true;
	}
	
	public int remove() throws Exception {
		if(isEmpty()) {
			throw new Exception("Queue is empty, Can't be removed");
		}
		int removedItem = this.data[0];
		for(int i = 0; i< top-1; i++) {
			this.data[i] = this.data[i+1];
		}
		top--;
		return removedItem;
	}
	
	public int front() throws Exception {
		if(isEmpty()) {
			throw new Exception("Queue is empty, No item present");
		}
		return this.data[0];
	}
	
	protected boolean isEmpty() {
		return this.top == 0;
	}
	
	protected boolean isFull() {
		return this.top == this.data.length;
	}
}
