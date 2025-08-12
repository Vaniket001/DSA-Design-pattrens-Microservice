package coding.dsa.stackqueue.questions;

import java.util.Stack;

public class QueueUsingStacks {
	
	public static void main(String ...args) {
		
		QueueUsingStacks queue = new QueueUsingStacks();
		queue.add(5);
		queue.add(10);
		queue.add(15);
		queue.add(20);
		
		System.out.println("PeekElement :: " + queue.peek());
		System.out.println("isEmpty :: "+ queue.isEmpty());
		System.out.println(queue.remove());
		System.out.println(queue.remove());
		System.out.println(queue.remove());
		System.out.println(queue.remove());
		System.out.println("isEmpty :: "+ queue.isEmpty());
	}
	
	
	private Stack<Integer> first;
	private Stack<Integer> second;
	
	public QueueUsingStacks() {
		this.first = new Stack<>();
		this.second = new Stack<>();
	}
	
	public void add(int item) {
		first.push(item);
	}
	
	public int remove() {
		while(!first.isEmpty()) {
			second.push(first.pop());
		}
		int removedItemp = second.pop();
		while(!second.isEmpty()) {
			first.push(second.pop());
		}
		return removedItemp;
	}
	
	public int peek() {
		while(!first.isEmpty()) {
			second.push(first.pop());
		}
		int peekElement = second.peek();
		while(!second.isEmpty()) {
			first.push(second.pop());
		}
		return peekElement;
	}
	
	public boolean isEmpty() {
		return first.isEmpty();
	}

}
