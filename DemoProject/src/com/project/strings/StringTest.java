package com.project.strings;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class StringTest {

	public static void main(String[] args) {

//		int num = 'z' - '0';
//		System.out.println(num);
//
//		String[] words = { "abcdefghijkba" };
//		String pattern = "qwertyuiopwqa";
//		System.out.println("findAndReplacePattern :: " + findAndReplacePattern(words, pattern));
		String str = "Aabb";
		System.out.println("frequencySort :: " + frequencySort(str));
		
		String s = "codeleet"; 
		int[] indices = {4,5,6,7,0,2,1,3};
		System.out.println("restoreString :: " + restoreString(s, indices));

	}
	  public static String restoreString(String s, int[] indices) {
	        Character[] arr = new Character[indices.length];
	        for(int i = 0; i < indices.length; i++){
	            char ch = s.charAt(i);
	            arr[indices[i]] = ch;
	        }
	        return String.valueOf(arr);
	    }

	public static List<String> findAndReplacePattern(String[] words, String pattern) {
		pattern = patternMap(pattern);
		System.out.println("pattern :: " + pattern);
		List<String> list = new ArrayList<>();
		for (String word : words) {
			System.out.println("patternMap(word) :: " + patternMap(word));
			if (pattern.equals(patternMap(word))) {
				list.add(word);
			}
		}
		return list;
	}

	private static String patternMap(String str) {
		Map<Character, Integer> hm = new HashMap<>();
		StringBuilder sb = new StringBuilder();
		for (int i = 0; i < str.length(); i++) {
			char ch = str.charAt(i);
			if (!hm.containsKey(ch)) {
				hm.put(ch, hm.size());
			}
			sb.append("#").append(hm.get(ch));
		}
		return sb.toString();
	}

	public static String frequencySort(String s) {
		int[] arr = new int['z' - '0' + 1];
		for (int i = 0; i < s.length(); i++) {
			arr[s.charAt(i) - '0']++;
		}
		StringBuilder sb = new StringBuilder();
		int max = -1;
		while (max != 0) {
			max = 0;
			int index = 0;
			for (int i = 0; i < arr.length; i++) {
				if (arr[i] > max) {
					max = arr[i];
					index = i;
				}
			}
			char ch = (char) (index + '0');
			for (int j = 0; j < max; j++) {
				sb.append(ch);
			}
			arr[index] = -1;
		}
		return sb.toString();
	}

}
