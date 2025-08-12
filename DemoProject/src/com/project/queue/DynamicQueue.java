package com.project.queue;

public class DynamicQueue extends CustomQueue {
	
	public DynamicQueue() {
		super();
	}

	public DynamicQueue(int capacity) {
		super(capacity);
	}
	
	public boolean insert(int itemp) {
		if(isFull()) {
			int[] temp = new int[super.data.length*2];
			for(int i =0;i<data.length;i++) {
				temp[i] = super.data[i];
			}
			super.data = temp;
		}
		return super.insert(itemp);
	}
}
