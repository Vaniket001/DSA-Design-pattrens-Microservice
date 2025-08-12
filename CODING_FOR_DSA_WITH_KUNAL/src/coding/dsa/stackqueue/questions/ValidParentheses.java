package coding.dsa.stackqueue.questions;

import java.util.Stack;

public class ValidParentheses {

	public static void main(String[] args) {

		String s1 = "()";// true
		String s2 = "()[]{}";// true
		String s3 = "(]";//false
		String s4 = "([])";//true
		
		System.out.println("isValid :: " + isValid(s4));
	}

	public static boolean isValid(String s) {
		
		Stack<Character> stack = new Stack<>();
		
		for(char ch : s.toCharArray()) {
			
			if(ch == '(' || ch == '{' || ch == '[') {
				stack.push(ch);
			}else {
				if(ch == ')') {
					if(stack.isEmpty() || stack.pop() != '(') {
						return false;
					}
				}
				if(ch == '}') {
					if(stack.isEmpty() || stack.pop() != '{') {
						return false;
					}
				}
				if(ch == ']') {
					if(stack.isEmpty() || stack.pop() != '[') {
						return false;
					}
				}
			}
		}
		
		return stack.isEmpty();
	}

}
