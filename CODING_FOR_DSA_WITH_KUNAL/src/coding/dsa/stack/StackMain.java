package coding.dsa.stack;

public class StackMain {

	public static void main(String[] args) throws Exception {
		
//		CustomStack stack = new CustomStack(4);
		CustomStack stack = new DynamicStack(4);
		
		stack.push(12);
		stack.push(15);
		stack.push(91);
		stack.push(10);
		stack.push(50);
		
		System.out.println(stack.peek());
		System.out.println(stack.pop());
		System.out.println(stack.pop());
		System.out.println(stack.pop());
		System.out.println(stack.pop());
		System.out.println(stack.pop());
		System.out.println(stack.pop());
	}

}
