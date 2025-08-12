package com.coding.customstack;

public class GenericStackTest {

	public static void main(String[] args) {

		GenericStack<String> stack = new GenericStack<>(4);
		
		stack.push("Hello");
		stack.push("World");
		stack.push("One");
		stack.push("Two");
		System.out.println("isFull :: " + stack.isFull());
		System.out.println("Peek Element :: " +stack.peek());
		System.out.println("Popped Element :: " + stack.pop());
		System.out.println("Peek Element :: " +stack.peek());
		
		System.out.println("isEmpty :: " + stack.isEmpty());
		System.out.println("isFull :: " + stack.isFull());
		
		stack.push("Three");
		System.out.println("getSize :: " + stack.getSize());
		System.out.println("isFull :: " + stack.isFull());
	}

}
