package com.project.recurssion;

public class Dice {

	public static void main(String[] args) {
		diceSum("", 4);
	}
	
	public static void diceSum(String ans, int target) {
		if(target == 0) {
			System.out.println(ans);
			return;
		}
		for(int i = 1; i <= 6 && i <= target; i++) {
			diceSum(ans + i, target -i);
		}
	}

}
