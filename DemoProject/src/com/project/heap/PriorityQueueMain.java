package com.project.heap;

import java.util.AbstractMap.SimpleEntry;
import java.util.Collections;
import java.util.Comparator;
import java.util.PriorityQueue;

public class PriorityQueueMain {

	public static void main(String[] args) {
		
		   PriorityQueue<SimpleEntry<Integer, String>> pq = new PriorityQueue<>(
		            Comparator.comparingInt(SimpleEntry::getKey)
		        );
		
		PriorityQueue<Integer> maxq = new PriorityQueue<>(Collections.reverseOrder());
		PriorityQueue<Integer> minq = new PriorityQueue<>();
		maxq.offer(79);
		maxq.offer(53);
		maxq.offer(51);
		maxq.offer(555);
		maxq.offer(152);
		
		minq.offer(45);
		minq.offer(37);
		minq.offer(98);
		minq.offer(101);
		minq.offer(5);
		minq.offer(4);
		minq.offer(451);
		
		System.out.println(maxq.poll());
		System.out.println(maxq.peek());
		
		System.out.println();
		
		System.out.println(minq.poll());
		System.out.println(minq.peek());
		
	}

}
