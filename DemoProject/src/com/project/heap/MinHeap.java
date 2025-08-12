package com.project.heap;

import java.util.ArrayList;

public class MinHeap<T extends Comparable<T>> {
	
	private ArrayList<T> list;
	
	public MinHeap() {
		list = new ArrayList<>();
	}
	
	private void swap(int idx1, int idx2) {
		T temp = list.get(idx1);
		list.set(idx1, list.get(idx2));
		list.set(idx2, temp);
	}
	
	private int parentIdx(int idx) {
		return (idx - 1) / 2;
	}
	
	private int leftIdx(int idx) {
		return 2 * idx + 1;
	}
	
	private int rightIdx(int idx) {
		return 2 * idx + 2;
	}
	
	public void insert(T value) {
		list.add(value);
		upheap(list.size() - 1);
	}
	
	private void upheap(int idx) {
		if(idx == 0) return;
		
		int pidx = parentIdx(idx);
		
		if(list.get(idx).compareTo(list.get(pidx)) < 0) {
			swap(idx, pidx);
			upheap(pidx);
		}
	}
	
	public T remove() throws Exception{
		if(list.isEmpty()) {
			throw new Exception("Removing from an empty heap !");
		}
		
		T temp = list.get(0);
		T lastElement = list.remove(list.size() - 1);
		if(!list.isEmpty()) {
			list.set(0, lastElement);
			downheap(0);
		}
		
		return temp;
	}
	
	private void downheap(int idx) {
		int minIdx = idx;
		int leftIdx = leftIdx(idx);
		int rightIdx = rightIdx(idx);
		
		if(leftIdx < list.size() && list.get(minIdx).compareTo(list.get(leftIdx)) > 0) {
			minIdx = leftIdx;
		}
		
		if(rightIdx < list.size() && list.get(minIdx).compareTo(list.get(rightIdx)) > 0) {
			minIdx = rightIdx;
		}
		
		if(minIdx != idx) {
			swap(minIdx, idx);
			downheap(minIdx);
		}
	}
	
	public ArrayList<T> heapSort() throws Exception{
		ArrayList<T> data = new ArrayList<>();
		while(!list.isEmpty()) {
			data.add(this.remove());
		}
		return data;
	}
}
