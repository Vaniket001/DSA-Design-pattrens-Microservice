package com.coding.hashmap;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class HashMapSync {

	/*
	 * 1. Fail-Fast Iterators Definition: Fail-fast iterators immediately throw a
	 * ConcurrentModificationException if the collection is modified (structurally)
	 * while being iterated, except through the iterator's own remove() method.
	 * 
	 * Behavior: They work on a "best-effort" basis to detect concurrent
	 * modifications and fail quickly to prevent undefined behavior.
	 */
	
	/*
	 * 2. Fail-Safe Iterators Definition: Fail-safe iterators do not throw
	 * ConcurrentModificationException if the collection is modified during
	 * iteration. Instead, they work on a snapshot of the collection or use a
	 * mechanism to avoid concurrent modification issues.
	 * 
	 * Behavior: They are designed for use in concurrent environments and are
	 * typically used with concurrent collections.
	 */
	public static void main(String[] args) {

		/*
		 * HashMap is Fail-Fast (Not thread-safe). If modified during iteration using an iterator, it
		 * throws ConcurrentModificationException.
		 */
		Map<String, String> map = new HashMap<>();
		
		map.put("1", "One");
		map.put("2", "Two");
		map.put("3", "Three");
		System.out.println(map);
		
		
		/*
		 * synchronizedMap (Fail-Fast) Thread-safe wrapper over HashMap. Uses
		 * Collections.synchronizedMap() to synchronize access. Iteration is still
		 * fail-fast unless explicitly synchronized externally.
		 * 
		 * If modified during iteration using an iterator, it also
		 * throws ConcurrentModificationException
		 */
		//synchronizedMap
		Map<String, String> syncMap = Collections.synchronizedMap(map);
		System.out.println(syncMap);
		
		/*
		 * ConcurrentHashMap (Fail-Safe) Thread-safe and fail-safe. Uses segment-level
		 * locking (bucket-level synchronization). Allows modification while iterating
		 * without ConcurrentModificationException.
		 */
		//ConcurrentHashMap
		ConcurrentHashMap<String, String> concurrentHm = new ConcurrentHashMap<>();
		concurrentHm.put("A", "Java");
		concurrentHm.put("C", "Python");
		concurrentHm.put("B", "Java Script");
		
		System.out.println(concurrentHm.get("C"));
		
	}

}
