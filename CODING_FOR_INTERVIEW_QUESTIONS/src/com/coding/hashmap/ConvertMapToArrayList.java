package com.coding.hashmap;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class ConvertMapToArrayList {

	public static void main(String[] args) {
		
		Map<String, Integer> map = new HashMap<>();
		map.put("One", 101);
		map.put("Two", 102);
		map.put("Three", 103);
		map.put("Four", 104);
		map.put("Five", 105);
		
		System.out.println("Size of map :: " + map.size());
		
		List<String> keyList = new ArrayList<>(map.keySet());
		System.out.println("Size of keyList :: " + keyList.size() + " -> " +keyList);
		
		// Java 8
		List<String> keyList2 = map.keySet().stream().collect(Collectors.toList());
		System.out.println("Size of keyList2 :: " + keyList2.size() + " -> " +keyList2);
		
		List<Integer> keyValue = new ArrayList<>(map.values());
		System.out.println("Size of keyValue :: " + keyValue.size() + " -> " +keyValue);

	}

}
