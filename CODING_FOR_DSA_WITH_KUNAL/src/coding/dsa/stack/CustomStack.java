package coding.dsa.stack;

public class CustomStack {

	protected int[] data;
	private static final int DEFAULT_SIZE =10;
	
	int pointer  = -1;
	
	public CustomStack() {
		this(DEFAULT_SIZE);
	}
	
	public CustomStack(int size) {
		this.data = new int[size];
	}
	
	public boolean push(int item) {
		
		if(isFull()) {
			System.out.println("Stack is already full");
			return false;
		}
		data[++pointer] = item;
		return true;
	}	
	public int pop() throws Exception {
		if(!isEmpty()) {
			return data[pointer--];
		}
		throw new Exception("can not pop from an empty stack");
	}
	
	public int peek() throws Exception {
		if(!isEmpty()) {
			return data[pointer];			
		}
		throw new Exception("can not peek from an empty stack");
	}
	
	protected boolean isFull() {
		return pointer == data.length-1;
	}
	
	protected boolean isEmpty() {
		return pointer == -1;
	}
}
