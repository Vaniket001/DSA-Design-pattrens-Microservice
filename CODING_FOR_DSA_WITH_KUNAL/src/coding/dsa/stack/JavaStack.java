package coding.dsa.stack;

import java.util.Stack;

public class JavaStack {

	public static void main(String[] args) {
		
		Stack<Integer> stack = new Stack<>();
		
		stack.push(15);
		stack.push(17);
		stack.push(7);
		stack.push(10);
		stack.push(16);
		
		System.out.println(stack.pop());
		System.out.println(stack.pop());
		System.out.println(stack.pop());
		System.out.println(stack.pop());
		System.out.println(stack.pop());
		
	}
	

}
