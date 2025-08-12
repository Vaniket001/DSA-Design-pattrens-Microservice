package com.project.bitwize;

import java.util.Arrays;

public class BitWise {

	public static void main(String[] args) {

//		System.out.println(minFlips(2, 6, 5));
//		System.out.println("countBitsOne :: " + countBitsOne(7));
		
		int[] arr = {2,2};
		System.out.println("findErrorNums :: " + Arrays.toString(findErrorNums(arr)));
	}

	public static int minFlips(int a, int b, int c) {// 0 1 1 0 - 0 1 0 1
		int ans = 0;
		System.out.println("a ->  " + Integer.toBinaryString(a));
		System.out.println("b -> " + Integer.toBinaryString(b));
		System.out.println("a or b -> " + Integer.toBinaryString(a | b));
		System.out.println("c -> " + Integer.toBinaryString(c));
		int x = (a | b) ^ c;
		System.out.println(Integer.toBinaryString(x));
		while (x > 0) {
			if ((x & 1) == 1) {
				ans++;
			}
			x >>= 1;
		}
		return ans;
	}

	public static int countBitsOne(int num) {
		int count = 0;
		while (num != 0) {
			num = num & (num - 1);
			count++;
		}
		return count;
	}

	public static int[] findErrorNums(int[] nums) {
		int dup = -1;
		int missing = -1;
		for (int i = 0; i < nums.length; i++) {
			if (nums[Math.abs(nums[i]) - 1] < 0) {
				dup = nums[i] < 0 ? -1 * nums[i] : nums[i];
			} else {
				nums[Math.abs(nums[i]) - 1] = -1 * nums[Math.abs(nums[i]) - 1];
			}
		}
		for (int i = 0; i < nums.length; i++) {
			if (nums[i] > 0) {
				missing = i + 1;
				break;
			}
		}
		return new int[] { dup, missing };
	}

}
