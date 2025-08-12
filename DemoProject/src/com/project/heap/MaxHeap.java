package com.project.heap;

public class MaxHeap {
	
	private int capacity;
	private int[] arr;
	private int size;
	
	public MaxHeap(){
		this.capacity = 10;
		this.arr = new int[capacity];
		this.size = 0;
	}
	
	private int parentIdx(int idx) {
		return (idx - 1) / 2;
	}
	
	private int leftChildIdx(int idx) {
		return 2 * idx + 1;
	}
	
	private int rightChildIdx(int idx) {
		return 2 * idx + 2;
	}
	
	private void swap(int idx1, int idx2) {
		int temp = arr[idx1];
		arr[idx1] = arr[idx2];
		arr[idx2] = temp;
	}
	
	public void insert(int value) {
		if(size == capacity) {
			System.out.println("Size is full");
			return;
		}
		arr[size] = value;
		int idx = size;
		size++;
		
		while(idx != 0 && arr[idx] > arr[parentIdx(idx)]) {
			swap(idx, parentIdx(idx));
			idx = parentIdx(idx);
		}
	}
	
	public int remove() {
		if(size <= 0) {
			System.out.println("Heap is empty");
			return -1;
		}
		if(size == 1) {
			size--;
			return arr[0];
		}
		
		int max = arr[0];
		arr[0] = arr[size - 1];
		size--;
		
		maxHeapify(0);
		
		return max;
	}

	private void maxHeapify(int idx) {
		int maxidx = idx;
		int lidx = leftChildIdx(maxidx);
		int ridx = rightChildIdx(maxidx);
		
		if(lidx < size && arr[lidx] > arr[maxidx]) {
			maxidx = lidx;
		}
		
		if(ridx < size && arr[ridx] > arr[maxidx]) {
			maxidx = ridx;
		}
		
		if(maxidx != idx) {
			swap(maxidx, idx);
			maxHeapify(maxidx);
		}
	}
	
	public int getMax() {
		if (size == 0) {
			System.out.println("Heap is empty");
		}
		return arr[0];
	}
}
