package coding.dsa.queue;

public class CustomQueue {
	
	protected int[] data;
	private static final int DEFAULT_SIZE = 10;
	
	int end =0;
	
	public CustomQueue() {
		this(DEFAULT_SIZE);
	}
	
	public CustomQueue(int size) {
		this.data = new int[size];
	}
	
	public boolean insert(int item) {
		
		if(!isFull()) {
			data[end++] = item;
			return true;
		}
		System.out.println("Queue is already full");
		return false;
	}
	
	public int remove() throws Exception {
		
		if(isEmplty()) {
			throw new Exception("Queue is empty, can't removed");
		}
		int removedItem = data[0];
		for(int i = 1; i< end;i++) {
			data[i-1] = data[i];
		}
		end--;
		return removedItem;
	}
	
	public int front() throws Exception {
		if(isEmplty()) {
			throw new Exception("Queue is empty, can't displayed");
		}
		return data[0];
	}
	
	public void display() {
		for(int i=0;i<end;i++) {
			System.out.print(data[i] + " <- ");
		}
		System.out.println("End");
	}
	
	protected boolean isEmplty() {
		return end == 0;
	}
	
	protected boolean isFull() {
		return end == data.length;
	}

}
