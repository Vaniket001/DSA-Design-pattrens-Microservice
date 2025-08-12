package com.coding.test;

import java.util.HashMap;
import java.util.Hashtable;
import java.util.LinkedHashMap;
import java.util.Map;

public class Test {
	
	static boolean flag = true;

	public static void main(String[] args) {

		Map<Integer, String> map = new HashMap<>();
		
//		if(flag) {
//			map = new LinkedHashMap<>();
//		}
		
//		map.put(5, "Five");
//		map.put(3, "Three");
//		map.put(1, "One");
//		map.put(9, null);
//		map.put(2, "Two");
//		map.put(0, "Zero");
//		map.put(null, "Null");
//		map.put(17, null);
//		map.put(7, "Seven");
//		
//		System.out.println(map);
		
		
		HashMap<String, String> hm1 = new HashMap<>();
		hm1.put("Aa", "aaa");
		hm1.put("ba", "b");
		
		HashMap<String, String> hm2 = new HashMap<>();
		hm2 = (HashMap<String, String>) hm1.clone();
		
		System.out.println(hm1 == hm2);
		System.out.println("HashMap -> "  +hm1.hashCode() + " : " + hm2.hashCode());
		
		Hashtable<String, String> ht1 = new Hashtable<>();
		ht1.put("Aa", "aaa");
		ht1.put("ba", "b");

		Hashtable<String, String> ht2 = new Hashtable<>();
		ht2 = (Hashtable<String, String>) ht1.clone();
		
		System.out.println(ht1 == ht2);
		System.out.println("HashTable -> "  +ht1.hashCode() + " : " + ht2.hashCode());
	}

}
