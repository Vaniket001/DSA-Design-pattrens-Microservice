package com.project.stack;

public class StackMain {

	public static void main(String[] args) {
		
//		CustomStack stack1 = new CustomStack(4);
		DynamicStack stack = new DynamicStack(4);
		
		stack.push(5);
		stack.push(13);
		stack.push(17);
		stack.push(20);
		stack.push(25);
		stack.push(30);
		
		System.out.println(stack.peak());
		System.out.println(stack.pop());
		System.out.println(stack.pop());
		System.out.println(stack.pop());
		System.out.println(stack.pop());
		System.out.println(stack.pop());
		System.out.println(stack.pop());
		System.out.println(stack.pop());
		
	}

}
