package com.project.queue;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class QueueReverse {

	public static void main(String[] args) {
		
		Queue<Integer> q = new LinkedList<>();
		
		q.add(1);
		q.add(2);
		q.add(3);
		q.add(4);
		q.add(5);
		System.out.println(q);
		
//		reverseQueue(q);
		reverseFirstKElements(q,3);
		
		System.out.println(q);
	}
	
	public static void reverseQueue(Queue<Integer> q) {
		Stack<Integer> stack = new Stack<>();
		while(!q.isEmpty()) {
			stack.push(q.remove());
		}
		while(!stack.isEmpty()) {
			q.add(stack.pop());
		}
	}
	
	public static void reverseFirstKElements(Queue<Integer> q, int k) {
		Stack<Integer> stack = new Stack<>();
		int i = 0;
		while(i < k) {
			stack.add(q.remove());
			i++;
		}
		while(!stack.isEmpty()) {
			q.add(stack.pop());
		}
		i = 0;
		while(i < q.size() - k) {
			q.add(q.remove());
			i++;
		}
	}
}
