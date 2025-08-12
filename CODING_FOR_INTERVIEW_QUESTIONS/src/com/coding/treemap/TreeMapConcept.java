package com.coding.treemap;

import java.util.Comparator;
import java.util.HashSet;
import java.util.Set;
import java.util.TreeMap;

public class TreeMapConcept {

	public static void main(String[] args) {

		TreeMap<Integer, String> tm = new TreeMap<>();

		tm.put(107, "Seven");
		tm.put(101, "One");
		tm.put(105, "Five Again");
		tm.put(103, "Three");
		tm.put(108, "Eight");
		tm.put(105, "Five");
		tm.put(104, "Four");

		System.out.println(tm);

		System.out.println(tm.lastKey());
		System.out.println(tm.firstKey());

		System.out.println(tm.lastEntry());

		Set<Integer> keysLessThan107 = tm.headMap(107).keySet();
		System.out.println("keysLessThan107 :: " + keysLessThan107);

		Set<Integer> keysGretaerThan107 = tm.tailMap(107).keySet();
		System.out.println("keysGretaerThan107 :: " + keysGretaerThan107);

		TreeMap<Integer, String> reverseTm = new TreeMap<>(Comparator.reverseOrder());

		reverseTm.put(107, "Seven");
		reverseTm.put(101, "One");
		reverseTm.put(105, "Five Again");
		reverseTm.put(103, "Three");
		reverseTm.put(108, "Eight");
		reverseTm.put(105, "Five");
		reverseTm.put(104, "Four");
		
		System.out.println("reverseTm :: " + reverseTm);

	}

}
