package coding.dsa.stackqueue.questions;

import java.util.Stack;

public class QueueUsingStacksRemoveEfficient {

	public static void main(String[] args) {
		
		QueueUsingStacksRemoveEfficient queue = new QueueUsingStacksRemoveEfficient();
		queue.add(15);
		queue.add(110);
		queue.add(115);
		queue.add(120);
		
		System.out.println("PeekElement :: " + queue.peek());
		System.out.println("isEmpty :: "+ queue.isEmpty());
		System.out.println(queue.remove());
		System.out.println(queue.remove());
		System.out.println(queue.remove());
		System.out.println(queue.remove());
		System.out.println("isEmpty :: "+ queue.isEmpty());

	}
	private Stack<Integer> mainStack;
	private Stack<Integer> second;
	
	QueueUsingStacksRemoveEfficient(){
		this.mainStack = new Stack<>();
		this.second = new Stack<>();
	}
	
	public void add(int item) {
		
		while(!mainStack.isEmpty()) {
			second.push(mainStack.pop());
		}
		
		mainStack.push(item);
		
		while(!second.isEmpty()) {
			mainStack.push(second.pop());
		}
	}
	
	public int remove() {
		return mainStack.pop();
	}
	
	public int peek() {
		return mainStack.peek();
	}
	
	public boolean isEmpty() {
		return mainStack.isEmpty();
	}

}
