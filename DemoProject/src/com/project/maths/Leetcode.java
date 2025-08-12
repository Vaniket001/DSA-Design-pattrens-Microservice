package com.project.maths;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Leetcode {

	// 877. Stone Game - Magic Solution

	public static void main(String[] args) {

		int[] arr = { 1, 1, 2, 2, 2, 2 };
//		System.out.println("hasGroupsSizeX :: " + hasGroupsSizeX(arr));
//		System.out.println("gcd :: " + gcd(6,9));

//		System.out.println("simplifiedFractions :: " + simplifiedFractions(2));

//		System.out.println("canWinNim :: " + canWinNim(3));

		int[] arr1 = { 9, 8, 7, 6, 5, 1, 2, 3, 4 };
//		System.out.println("maxCoins :: " + maxCoins(arr1));

//		int[][] arr2 = { { 2 } };
//		System.out.println("projectionArea :: " + projectionArea(arr2));
		
		int[] arr3 = {5,4,2,1,-1,-2};
		System.out.println("search :: " + search(arr3));
	}

	private static int gcd(int a, int b) {
		return a > 0 ? gcd(b % a, a) : b;
	}

	public static boolean hasGroupsSizeX(int[] deck) {
		Map<Integer, Integer> hm = new HashMap<>();
		for (int i = 0; i < deck.length; i++) {
			hm.put(deck[i], hm.getOrDefault(deck[i], 0) + 1);
		}
		System.out.println(hm);
		int minCount = Integer.MAX_VALUE;
		for (int count : hm.values()) {
			if (count < minCount) {
				minCount = count;
			}
		}
		if (minCount < 2) {
			return false;
		}
		for (int count : hm.values()) {
			if (count % minCount != 0) {
				return false;
			}
		}
		return true;
	}

	public static List<String> simplifiedFractions(int n) {
		List<String> list = new ArrayList<>();
		for (int i = 2; i <= n; i++) {
			list.add(1 + "/" + i);
		}
		for (int i = 2; i < n; i++) {
			for (int j = 2; j <= n; j++) {
				if (i / j < 1) {
					list.add(i + "/" + j);
				}
			}
		}
		return list;
	}

	public static boolean canWinNim(int n) {
		int count = n / 3.0 > n / 3 ? (n / 3 + 1) : n / 3;
		System.out.println("Count :: " + count);
		return count % 2 != 0;
	}

	public static int maxCoins(int[] piles) {
		Arrays.sort(piles);
		System.out.println(Arrays.toString(piles));
		int ans = 0;
		int i = piles.length - 2;
		int count = 0;
		while (count < piles.length / 3) {
			ans += piles[i];
			System.out.println(ans);
			i -= 2;
			count++;
		}
		return ans;
	}

	public static int projectionArea(int[][] grid) {
		int ans = 0;
		int xmax = Integer.MIN_VALUE;
		int ymax = Integer.MIN_VALUE;
		int count = 0;
		for (int i = 0; i < grid.length; i++) {
			int rmax = Integer.MIN_VALUE;
			for (int j = 0; j < grid[i].length; j++) {
				if (grid[i][j] > rmax) {
					rmax = grid[i][j];
				}
				if (grid[i][0] > xmax) {
					xmax = grid[i][0];
				}
				if (grid[i].length > 1 && grid[i][1] > ymax) {
					ymax = grid[i][1];
				}
				if (grid[i][j] != 0) {
					count++;
				}
			}
			ans += rmax;
		}
		ans += xmax + count;
		if (ymax != Integer.MIN_VALUE) {
			ans += ymax;
		}
		return ans;
	}

	// {5,4,2,1};
	private static int search(int[] arr) {
		int low = 0;
		int high = arr.length - 1;
		int mid;
		while (low < high) {
			mid = low + (high - low) / 2;
			if (arr[mid] > 0) {
				low = mid + 1;
			} else if (arr[mid] < 0) {
				high = mid;
			} else {
				return mid + 1;
			}
		}
		return low;
	}

}
