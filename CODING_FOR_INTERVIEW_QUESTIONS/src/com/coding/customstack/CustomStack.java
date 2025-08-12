package com.coding.customstack;

/*
push()
pop()
peek()
isEmpty()
isFull()
getSize()
*/
public class CustomStack {

	private int size;
	private int arr[];
	private int top;
	
	public CustomStack(int size) {
		this.size = size;
		this.arr = new int[size];
		this.top = -1;
	}
	
	public void push(int element) {
		if(!isFull()) {
			arr[++top] = element;
		}else {
			System.out.println("Stack is full, No more element can be added");
		}
	}
	
	public int pop() {
		
		if(!isEmpty()) {
			return arr[top--];
		}
		
		return -1;
	}
	
	public int peek() {
		if(!isEmpty()) {
			return arr[top];
		}
		return -1;
	}
	
	public boolean isEmpty() {
		return (top==-1);
	}
	
	public boolean isFull() {
		return (size-1 == top);
	}
	
	 public int getSize() {
	        return top + 1;
	    }
}
