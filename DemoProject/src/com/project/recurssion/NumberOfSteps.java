package com.project.recurssion;

// Leetcode 1342
public class NumberOfSteps {

	public static void main(String[] args) {

		System.out.println("numberOfSteps :: " + numberOfSteps(14));
	}

	public static int numberOfSteps(int num) {
		return numberOfSteps(num, 0);
	}

	private static int numberOfSteps(int num, int steps) {
		if (num == 0) {
			return steps;
		}
		if (num % 2 == 0) {
			return numberOfSteps(num / 2, ++steps);
		}
		return numberOfSteps(num -1, ++steps);
	}

}
