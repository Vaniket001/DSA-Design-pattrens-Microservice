package coding.dsa.heaps;

import java.util.ArrayList;

public class Heap<T extends Comparable<T>> {
	
	private ArrayList<T> list;
	
	public Heap() {
		this.list = new ArrayList<>();
	}
	
	private void swap(int indexFirst, int indexSecond) {
		T temp = list.get(indexFirst);
		list.set(indexFirst, list.get(indexSecond));
		list.set(indexSecond, temp);
	}
	
	private int parentIndex(int index) {
		return (index - 1) / 2;
	}
	
	private int leftIndex(int index) {
		return index * 2 + 1;
	}
	
	private int rightIndex(int index) {
		return index * 2 + 2;
	}
	
	public void insert(T value) {
		list.add(value);
		upheap(list.size() - 1);
	}

	private void upheap(int index) {
		if(index == 0) {
			return;
		}
		int p = parentIndex(index);
		if(list.get(index).compareTo(list.get(p)) < 0) {
			swap(index, p);
			upheap(p);
		}
	}
	
	public T remove() throws Exception{
		if(list.isEmpty()) {
			throw new Exception("Removing from an empty heap !");
		}
		
		T temp = list.get(0);
		
		T last = list.remove(list.size() -1);
		if(!list.isEmpty()) {
			list.set(0, last);
			downheap(0);
		}
		return temp;
	}
	
	private void downheap(int index) {
		int min = index;
		int left = leftIndex(index);
		int right = rightIndex(index);
		
		if(left < list.size() && list.get(min).compareTo(list.get(left)) > 0) {
			min = left;
		}
		
		if(right < list.size() && list.get(min).compareTo(list.get(right)) > 0) {
			min = right;
		}
		
		if(min != index) {
			swap(min, index);
			downheap(min);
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





