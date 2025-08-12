package com.coding.hashmap;

import java.util.Collections;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class FailFastAndFailSafe {

	public static void main(String[] args) {
		
		/*
		 * HashMap: Iterators of HashMap (e.g., from keySet(), entrySet(), or values())
		 * are fail-fast.
		 */
		Map<String, Integer> map = new HashMap<>();
		map.put("A", 1);
		map.put("B", 2);

		for (String key : map.keySet()) {
		    map.put("C", 3); // Throws ConcurrentModificationException
		}
		
		Iterator<String> iterator = map.keySet().iterator();
		while (iterator.hasNext()) {
			System.out.println(iterator.next());
			map.put("D", 5); // Structural modification during iteration
		}
		
		/* Hashtable: Iterators of Hashtable are also fail-fast. */
		Map<String, Integer> hashtable = new Hashtable<>();
		hashtable.put("A", 1);
		hashtable.put("B", 2);

		for (String key : hashtable.keySet()) {
		    hashtable.put("C", 3); // Throws ConcurrentModificationException
		}
		
		/*
		 * Collections.synchronizedMap: The iterators of a synchronized map (created
		 * using Collections.synchronizedMap) are fail-fast.
		 */
		Map<String, Integer> synchronizedMap = Collections.synchronizedMap(new HashMap<>());
		synchronizedMap.put("A", 1);
		synchronizedMap.put("B", 2);

		for (String key : synchronizedMap.keySet()) {
		    synchronizedMap.put("C", 3); // Throws ConcurrentModificationException
		}
		
		/*
		 * ConcurrentHashMap: Iterators of ConcurrentHashMap are fail-safe. They work on
		 * a snapshot of the map at the time the iterator is created, so they do not
		 * throw ConcurrentModificationException even if the map is modified during
		 * iteration.
		 */
		
		Map<String, Integer> concurrentMap = new ConcurrentHashMap<>();
		concurrentMap.put("A", 1);
		concurrentMap.put("B", 2);

		for (String key : concurrentMap.keySet()) {
			System.out.println(concurrentMap.get(key));
		    concurrentMap.put("C", 3); // No exception, but the new entry may or may not be visible during iteration
		}
	}

}
