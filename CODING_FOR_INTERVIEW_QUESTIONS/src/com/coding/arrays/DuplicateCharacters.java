package com.coding.arrays;

import java.util.HashMap;
import java.util.Map;

public class DuplicateCharacters {

	public static void main(String... args) {
		
		String str = "javadevelopers";
		printDuplicateCharCounts(str);
	}
	
	public static void printDuplicateCharCounts(String str) {
		if(str == null) {
			System.out.println("NULL String...");
			return;
		}
		
		if(str.isEmpty()) {
			System.out.println("Empty String...");
			return;
		}
		
		if(str.length() == 1) {
			System.out.println("Single Characters...");
		}
		
		Map<Character, Integer> hm= new HashMap<>();
		
		for(int i=0; i<str.length(); i++) {
			char ch = str.charAt(i);
//			if(!hm.containsKey(ch)) {
//				hm.put(ch, 1);
//			}else {
//				hm.put(ch, hm.get(ch)+1);
//			}
			hm.put(ch, hm.getOrDefault(ch, 0)+1);
		}
		
		for(Map.Entry<Character, Integer> entry : hm.entrySet()) {
			if(entry.getValue() > 1) {
				System.out.println(entry.getKey() + " : " + entry.getValue());
			}
		}
	}
}
