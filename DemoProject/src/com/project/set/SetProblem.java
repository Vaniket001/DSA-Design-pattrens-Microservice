package com.project.set;

import java.util.HashSet;
import java.util.Set;
import java.util.TreeSet;

public class SetProblem {

	// 719. Find K-th Smallest Pair Distance - Not solved
	// 220. Contains Duplicate III - Not solved

	public static void main(String... args) {

		int[] arr1 = { 1, 1, 2, 3, 5, 6, 6, 8, 10, 11 };
		int[] arr2 = { 2, 2, 2, 8, 9, 16, 18, 22, 50, 99 };

//		1 2 3 5 6 8 9 10 11 16 18 22 50 99
//		2 8

//		unionAndIntersection(arr1, arr2, arr1.length, arr2.length);
		int[] arr3 = {0,0};
		solve(arr3, 2,2);
	}

	public static void unionAndIntersection(int[] arr1, int[] arr2, int n, int m) {

		Set<Integer> union = new TreeSet<>();
		for (int num : arr1) {
			union.add(num);
		}
		for (int num : arr2) {
			union.add(num);
		}
		Set<Integer> hs1 = new HashSet<>();
		Set<Integer> isection = new TreeSet<>();
		for (int num : arr1) {
			hs1.add(num);
		}
		for (int num : arr2) {
			if (hs1.contains(num)) {
				isection.add(num);
			}
		}
		print(union);
		System.out.println();
		print(isection);
	}

	private static void print(Set<Integer> set) {
		int count = 0;
		for (int num : set) {
			System.out.print(num);
			if (++count < set.size()) {
				System.out.print(" ");
			}
		}
	}

	public static void solve(int[] a, int n, int k) {
		int globalMissing = globalMissing(a);
		int pairCount = 0;
		HashSet<Integer> hs = new HashSet<>();
		for (int i = 0; i < n; i++) {
			hs.add(a[i]);
			if (isValidPair(hs, globalMissing)) {
				pairCount++;
				hs.clear();
			}
		}
		System.out.println("pairCount :: " + pairCount);
		System.out.println(pairCount >= k ? "Attack" : "Wait");
	}

	private static boolean isValidPair(Set<Integer> set, int global) {
		int minPosivitveMissing = 1;
		while (set.contains(minPosivitveMissing)) {
			minPosivitveMissing++;
		}
		return minPosivitveMissing == global;
	}

	private static int globalMissing(int[] arr) {
		Set<Integer> hs = new HashSet<>();
		for (int i = 0; i < arr.length; i++) {
			if (arr[i] > 0) {
				hs.add(arr[i]);
			}
		}
		int minPositiveMissing = 1;
		for (int num : hs) {
			if (hs.contains(minPositiveMissing)) {
				minPositiveMissing++;
			} else {
				break;
			}
		}
		return minPositiveMissing;
	}

}
