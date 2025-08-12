package com.project.recurssion;

import java.util.ArrayList;
import java.util.List;

public class Permutations {

	public static void main(String[] args) {
		
		

		findAllPermutations("", "abc");
		
		System.out.println("findAllPermutationsList :: " + findAllPermutationsList("","abcd"));
		System.out.println("findAllPermutationsCount :: " + findAllPermutationsCount("", "abca"));
		System.out.println("countAllPermutations :: " + countAllPermutations("abcd"));
	}
	
	public static void findAllPermutations(String ans, String up) {
		if(up.isEmpty()) {
			System.out.println(ans);
			return;
		}
		char ch = up.charAt(0);
		for(int i = 0; i <= ans.length(); i++) {
			String f = ans.substring(0, i);
			String l = ans.substring(i, ans.length());
			findAllPermutations(f + ch + l, up.substring(1));
		}
	}
	
	public static List<String> findAllPermutationsList(String ans, String up) {
		List<String> list = new ArrayList<>();
		if(up.isEmpty()) {
			list.add(ans);
			return list;
		}
		char ch = up.charAt(0);
		for(int i = 0; i <= ans.length(); i++) {
			String f = ans.substring(0, i);
			String l = ans.substring(i, ans.length());
			list.addAll(findAllPermutationsList(f + ch + l, up.substring(1)));
		}
		return list;
	}
	
	public static int findAllPermutationsCount(String ans, String up) {
		if(up.isEmpty()) {
			return 1;
		}
		int count = 0;
		char ch = up.charAt(0);
		for(int i = 0; i <= ans.length(); i++) {
			String f = ans.substring(0, i);
			String l = ans.substring(i, ans.length());
			count += findAllPermutationsCount(f + ch + l, up.substring(1));
		}
		return count;
	}
	
	public static int countAllPermutations(String str) {
		return factorial(str.length());	
	}
	private static int factorial(int n) {
		if(n == 0 || n == 1) {
			return 1;
		}
		return n * factorial(n-1);
	}

}
