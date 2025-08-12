package com.project.stack;

import java.util.Arrays;
import java.util.Stack;
import java.util.Vector;

public class StackQuestions {

	public static void main(String[] args) {

		String s = "(1+(4+5+2)-3)+(6+8)";

//		System.out.println("calculate :: " + calculate(s));
//		
//		String path = "/../a//../b/./c/..//d//./";
//		
//		String[] arr = path.split("/+");
//		System.out.println(Arrays.toString(arr));
//		for(String str : arr) {
//			System.out.println(str);
//		}
//
//		Vector<Integer> in = new Vector<>(Arrays.asList(1, 2, 3, 4, 5));
//		Vector<Integer> out = new Vector<>(Arrays.asList(4, 3, 2, 1, 5));
//		System.out.println("calculateTotalTrappedWorkers :: " + calculateTotalTrappedWorkers(in, out));
		
//		int[] arr2 = {-2,2,-1,-2}; 
//		System.out.println("asteroidCollision :: " + Arrays.toString(asteroidCollision(arr2)));
		
		int[] arr3 = {6,0, 8, 2, 1, 5};
		System.out.println("maxBreadthRamp :: " + maxBreadthRamp(arr3.length, arr3));

	}

	public static int calculate(String s) {// (1+(4+5+2)-3)+(6+8)
		Stack<Integer> stack = new Stack<>();
		int result = 0;
		int num = 0;
		int sign = 1;
		for (int i = 0; i < s.length(); i++) {
			char ch = s.charAt(i);
			if (Character.isDigit(ch)) {
				num = num * 10 + (ch - '0');
			} else if (ch == '+') {
				result += (sign * num);
				num = 0;
				sign = 1;
			} else if (ch == '-') {
				result += (sign * num);
				num = 0;
				sign = -1;
			} else if (ch == '(') {
				stack.push(result);
				stack.push(sign);
				result = 0;
				num = 0;
				sign = 1;
			} else if (ch == ')') {
				result += (sign * num);
				result = (stack.pop() * result) + stack.pop();
				num = 0;
			}
		}
		result += num;
		return result;
	}

	public static boolean calculateTotalTrappedWorkers(Vector<Integer> in, Vector<Integer> out) {
		Stack<Integer> stack = new Stack<>();
		int j = 0;

		for (int i = 0; i < in.size(); i++) {
			stack.push(in.get(i));
			while (!stack.isEmpty() && stack.peek().equals(out.get(j))) {
				stack.pop();
				j++;
			}
		}
		return stack.isEmpty();
	}

	public static int[] asteroidCollision(int[] asteroids) {
		Stack<Integer> stack = new Stack<>();
		int i = asteroids.length - 1;
		while (i >= 0) {
			boolean isEqual = false;
			while (!stack.isEmpty() && stack.peek() < 0 && asteroids[i] > 0) {
				if (Math.abs(stack.peek()) < Math.abs(asteroids[i])) {
					stack.pop();
				} else if (Math.abs(stack.peek()) == Math.abs(asteroids[i])) {
					isEqual = true;
					stack.pop();
					break;
				}
			}
			if (!isEqual) {
				stack.push(asteroids[i]);
			}
			i--;
		}
		int[] ans = new int[stack.size()];
		int k = 0;
		while (!stack.isEmpty()) {
			ans[k++] = stack.pop();
		}
		return ans;
	}
	
	 public static int maxBreadthRamp(int n, int[] nums) {
	      Stack<Integer> stack = new Stack<>();
	      stack.push(0);
	      for(int i = 0; i < n; i++){
	        if(!stack.isEmpty() && nums[i] < nums[stack.peek()]){
	          stack.push(i);
	        }
	      }
	      int j = n - 1;
	      int i = n;
	      int ans = 0;
	      System.out.println(stack);
	      while(!stack.isEmpty() && j > 0){// 6,0, 8, 2, 1, 5
	        if(nums[j] < nums[stack.peek()]){
	          j--;
	        }else{
	          i = stack.pop();
	        }
	        ans = Math.max(ans, j - i);
	      }
	      return ans;
	  }
}
