package com.coding.customstack;

//push()
//pop()
//peek()
//isEmpty()
//isFull()
//getSize()       
public class GenericStack<T> {

	private int size;
	private T arr[];
	private int top;
	
	public GenericStack(int size) {
		this.size = size;
		this.arr = (T[]) new Object[size];
		this.top = -1;
	}
	
	public void push(T element) {
		if(!isFull()) {
			arr[++top] = element;			
		}else {
			System.out.println("Stack is full, Further more element can not be added");
		}
	}
	
	public T pop() {
		if(!isEmpty()) {
			return arr[top--];
		}
		return null;
	}
	
	public T peek() {
		if(!isEmpty()) {
			return arr[top];
		}
		
		return null;
	}
	
	public boolean isEmpty() {
		return this.top == -1;	
	}
	public boolean isFull() {
		return this.top == this.size-1;	
	}
	
	public int getSize() {
		return top+1;
	}
}
