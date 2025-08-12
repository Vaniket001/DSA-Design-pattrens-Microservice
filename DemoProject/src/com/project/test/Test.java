package com.project.test;

import java.util.Arrays;
import java.util.Comparator;

public class Test {

	public static void main(String[] args) {
		
		int[][] pairs = {{4,7}, {5,6}, {12,8}, {15,19}, {16,5}, {8,9}, {7,3}};
		Arrays.sort(pairs, Comparator.comparingInt(a -> a[0]));
//		for(int[] arr : pairs) {
//			System.out.println(Arrays.toString(arr));
//		}
		
		System.out.println("isPredecessor :: " + isPredecessor("abc", "adcb"));
		
	}
	
	private static boolean isPredecessor(String prevWord, String word){
        if(word.length() - prevWord.length() != 1) return false;
        int i = 0;
        int j = 0;
        while(i < prevWord.length() && j < word.length()){
            if(prevWord.charAt(i) == word.charAt(j)){
                i++;
            }
            j++;
        }
        if(i == prevWord.length()) return true;

        return false;
    }

}
