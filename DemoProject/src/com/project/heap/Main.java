package com.project.heap;

public class Main {

	public static void main(String[] args) throws Exception {

//		MinHeap<Integer> heap = new MinHeap<>(); 
//		
//		heap.insert(34);
//		heap.insert(20);
//		heap.insert(37);
//		heap.insert(17);
//		heap.insert(22);
//		heap.insert(29);
//		
//		System.out.println(heap.remove());
//		System.out.println(heap.remove());
//		
//		System.out.println(heap.heapSort());
		
		MaxHeap maxh = new MaxHeap();
		
		
		maxh.insert(17);
		maxh.insert(31);
		maxh.insert(13);
		maxh.insert(15);
		maxh.insert(55);
		maxh.insert(20);
		
		System.out.println("max : " +maxh.getMax());
		System.out.println("remove : " +maxh.remove());
		System.out.println("max : " +maxh.getMax());
	}

}
