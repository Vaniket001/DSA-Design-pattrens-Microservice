package com.project.stack;

public class CustomStack {
	private static final int DEFAULT_SIZE = 10;
	protected int[] data;
	private int top = -1;

	public CustomStack() {
		this(DEFAULT_SIZE);
	}

	public CustomStack(int size) {
		this.data = new int[size];
	}

	public boolean push(int item) {
		if (isFull()) {
			System.out.println("Stack is already full");
			return false;
		}
		this.data[++top] = item;
		return true;
	}
	
	public int pop() {
		if(isEmpty()) {
			System.out.println("Stack is already empty");
			return -1;
		}
		return this.data[top--];
	}
	
	public int peak() {
		if(isEmpty()) {
			System.out.println("Stack is already empty");
			return -1;
		}
		return this.data[top];
	}

	public boolean isEmpty() {
		return this.top == -1;
	}

	public boolean isFull() {
		return this.top == data.length - 1;
	}
}
