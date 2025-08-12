package coding.dsa.stackqueue.questions;

import java.util.Stack;

public class MinInsertionsCorrespondingTwoConsecutiveRightParenthesis {

	public static void main(String[] args) {

		String s1 = "(()))"; // 1
		String s2 = "())"; // 0
		String s3 = "))())("; //3
		
		System.out.println("minInsertions :: " + minInsertions(s3));
	}
	
    public static int minInsertions(String s) {
    	
    	Stack<Character> stack = new Stack<>();
    	int insertions = 0;
    	for(int i=0; i<s.length(); i++) {
    		char ch = s.charAt(i);
    		if(ch == '(') {
    			stack.push(ch);
    		}else {
    			if(i < s.length()-1 && s.charAt(i+1) == ')') {
    				if(!stack.isEmpty()) {
    					stack.pop();
    				}else {
    					insertions++;
    				}
    				i++;
    			}else {
    				if(!stack.isEmpty()) {
    					stack.pop();
    					insertions++;
    				}else {
    					insertions += 2;
    				}
    			}
    		}
    	}
    	insertions += stack.size() *2;
        return insertions;
    }

}
