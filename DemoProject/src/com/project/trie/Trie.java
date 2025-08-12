package com.project.trie;

public class Trie {
	
	static Node root = new Node();

	public static void main(String[] args) {
		String words[] = {"the", "a", "there", "their", "any"};
		
		for(int i = 0; i < words.length; i++) {
			insert(words[i]);
		}
		
		System.out.println("search :: " + search("an"));

	}
	
	public static boolean search(String key) {
		
		Node current = root;
		
		for(int i = 0; i < key.length(); i++) {
			int idx = key.charAt(i) - 'a';
			if(current.children[idx] == null) {
				return false;
			}
			if(i == key.length() - 1 && current.children[idx].eow == false) {
				return false;
			}
			
			current = current.children[idx];
		}
		return true;
	}
	
	public static void insert(String word) {
		
		Node current = root;
		
		for(int i = 0; i < word.length(); i++) {
			int index = word.charAt(i) - 'a';
			if(current.children[index] == null) {
				current.children[index] = new Node();
			}
			if(i == word.length() - 1) {
				current.children[index].eow =  true;
			}
			current =  current.children[index];
		}
	}
	
	private static class Node{
		Node[] children;
		boolean eow;
		
		public Node() {
			children = new Node[26];
			for(int i = 0; i < 26; i++) {
				children[i] = null;
			}
			eow = false;
		}
		
	}

}
