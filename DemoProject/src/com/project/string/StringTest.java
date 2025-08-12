package com.project.string;

import java.util.ArrayList;
import java.util.List;

public class StringTest {

	public static void main(String[] args) {
		// 14. Longest Common Prefix
		// 424. Longest Repeating Character Replacement
		// 3. Longest Substring Without Repeating Characters
		// 76. Minimum Window Substring - Not solved *******
		// 5. Longest Palindromic Substring
		// 647. Palindromic Substrings
		// 49. Group Anagrams

		String s = "ABAB";
		int k = 2;

		String str = "aaaaaa";
		String ele = "aa";

//		System.out.println("findPatternIndices :: " + findPatternIndices(str, ele));
		
		System.out.println("countAnagrams :: " + countAnagrams("aabaabaa","aaba"));

	}

	public static int characterReplacement(String s, int k) {
		int[] arr = new int[26];
		for (int i = 0; i < arr.length; i++) {
			char ch = s.charAt(i);
			arr[ch - 'A']++;
		}
		int i = 1;
		int j = 0;
		int ans = 0;
		while (i < s.length()) {
			if (i - j + 1 >= k) {
			}
		}
		return 0;
	}

	// aaaaaa aa
	public static List<Integer> findPatternIndices(String text, String pattern) {
		List<Integer> list = new ArrayList<>();
		int rigth = pattern.length();
		for (int i = 0; i < text.length(); i++) {
			if (rigth <= text.length() && text.substring(i, rigth).equals(pattern)) {
				list.add(i);
			}
			rigth++;
		}
		return list;
	}

	// "aabaabaa","aaba"
	public static int countAnagrams(String s, String c) {
		int[] keyArr = new int[26];
		StringBuilder sb = new StringBuilder();
		for (int i = 0; i < c.length(); i++) {
			keyArr[c.charAt(i) - 'a']++;
		}
		for (int i = 0; i < keyArr.length; i++) {
			sb.append(keyArr[i]).append("#");
		}
		String cKey = sb.toString();

		int[] arr = new int[26];
		int left = 0;
		int ans = 0;
		for (int i = 0; i < s.length(); i++) {
			arr[s.charAt(i) - 'a']++;
			StringBuilder sb2 = new StringBuilder();
			for (int j = 0; j < arr.length; j++) {
				sb2.append(arr[j]).append("#");
			}
			String str = sb2.toString();
			if (str.equals(cKey)) {
				ans++;
				arr[s.charAt(left) - 'a']--;
				left++;
			}
		}
		return ans;
	}

}
