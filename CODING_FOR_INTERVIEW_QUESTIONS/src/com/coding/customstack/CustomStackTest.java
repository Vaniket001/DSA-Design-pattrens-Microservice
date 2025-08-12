package com.coding.customstack;

public class CustomStackTest {

	public static void main(String[] args) {
		//push()
		//pop()
		//peek()
		//isEmpty()
		//isFull()
		//getSize()
		CustomStack stack = new CustomStack(3);
		
		System.out.println("isEmpty :: " + stack.isEmpty());
		System.out.println("isFull :: " + stack.isFull());
		
		System.out.println("Peek :: " + stack.peek());
		
		stack.push(11);
		stack.push(5);
		stack.push(100);
		stack.push(51);
		System.out.println("pop :: " + stack.pop());
//		stack.push(999);
		System.out.println("getSize :: " + stack.getSize());
		System.out.println("pop :: " + stack.pop());
		System.out.println("isEmpty :: " + stack.isEmpty());
		System.out.println("isFull :: " + stack.isFull());
		
		System.out.println("getSize before peek :: " + stack.getSize());
		System.out.println("Peek :: " + stack.peek());
		System.out.println("getSize after peek :: " + stack.getSize());

	}

}
