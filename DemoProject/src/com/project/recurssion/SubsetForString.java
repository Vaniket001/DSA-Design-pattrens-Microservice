package com.project.recurssion;

import java.util.ArrayList;
import java.util.List;

// Take it OR not take it
public class SubsetForString {

	public static void main(String[] args) {
//		stringSubset("", "abc");
		
		System.out.println("stringSubset :: " + stringSubset("", "abc", new ArrayList<>()));
		System.out.println("stringSubsetList :: " + stringSubsetList("", "abc"));
		System.out.println("stringSubsetListAscii :: " + stringSubsetListAscii("", "abc"));
	}
	
	public static void stringSubset(String ans, String up) {
		if(up.isEmpty()) {
			System.out.println(ans);
			return;
		}
		char ch  = up.charAt(0);
		stringSubset(ans + ch , up.substring(1));
		stringSubset(ans, up.substring(1));
	}
	
	public static List<String> stringSubset(String ans, String up, List<String> list) {
		if(up.isEmpty()) {
			list.add(ans);
			return list;
		}
		char ch  = up.charAt(0);
		stringSubset(ans + ch , up.substring(1), list);
		stringSubset(ans, up.substring(1), list);
		return list;
	}
	
	public static List<String> stringSubsetList(String ans, String up) {
		List<String> list = new ArrayList<>();
		if(up.isEmpty()) {
			list.add(ans);
			return list;
		}
		char ch = up.charAt(0);
//		List<String> left  = stringSubsetList(ans + ch, up.substring(1));
//		List<String> right  = stringSubsetList(ans, up.substring(1));
//		left.addAll(right);
		
		list.addAll(stringSubsetList(ans + ch, up.substring(1)));
		list.addAll(stringSubsetList(ans , up.substring(1)));
		return list;
		
	}
	
	public static List<String> stringSubsetListAscii(String ans, String up) {
		List<String> list = new ArrayList<>();
		if(up.isEmpty()) {
			list.add(ans);
			return list;
		}
		char ch = up.charAt(0);
		
		list.addAll(stringSubsetListAscii(ans + ch, up.substring(1)));
		list.addAll(stringSubsetListAscii(ans + (ch + 0), up.substring(1)));
		list.addAll(stringSubsetListAscii(ans , up.substring(1)));
		return list;
		
	}

}
