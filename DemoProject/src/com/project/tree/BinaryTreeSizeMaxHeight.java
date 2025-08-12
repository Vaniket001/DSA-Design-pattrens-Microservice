package com.project.tree;

public class BinaryTreeSizeMaxHeight {

	public static void main(String[] args) {
		
		 // Level 1
        Node root = new Node(100);

        // Level 2
        Node node30 = new Node(30);
        Node node40 = new Node(40);
        root.left = node30;
        root.right = node40;

        // Level 3
        Node node20 = new Node(20);
        Node node25 = new Node(25);
        Node node35 = new Node(35);
        Node node45 = new Node(45);
        node30.left = node20;
        node30.right = node25;
        node40.left = node35;
        node40.right = node45;

        // Level 4
        Node node10 = new Node(10);
        Node node15 = new Node(15);
        Node node22 = new Node(22);
        Node node27 = new Node(27);
        Node node33 = new Node(33);
        Node node37 = new Node(37);
        Node node43 = new Node(43);
        Node node50 = new Node(50);
        node20.left = node10;
        node20.right = node15;
        node25.left = node22;
        node25.right = node27;
        node35.left = node33;
        node35.right = node37;
        node45.left = node43;
        node45.right = node50;
        
//        display(root);
//        display1(root);
        
        System.out.println("sum ::" + sum(root));
        System.out.println("size :: " + size(root));
        System.out.println("max :: " + max(root));
        System.out.println("min :: " + min(root));
        System.out.println("height :: " + height(root));
        System.out.println("product :: " + product(root));
        
        for(int i = 1; i <= height(root) + 1; i++) {
        	printNthLevel(root, i);
        	System.out.println();
        }
	}
	
	private static int sum(Node root) {
		if(root == null) return 0;
		return sum(root.left) + sum(root.right) + root.data;
	}
	
	private static long product(Node root) {
		if(root == null) return 1;
		return product(root.left) * product(root.right) * root.data;
	}
	
	
	private static int size(Node root) {
		if(root == null) return 0;
		return size(root.left) + size(root.right) + 1;
	}
	
	private static int max(Node root) {
		if(root == null) return Integer.MIN_VALUE;
		return Math.max(root.data, Math.max(max(root.left), max(root.right)));
	}
	
	private static int min(Node root) {
		if(root == null) return Integer.MAX_VALUE;
		return Math.min(root.data, Math.min(min(root.left), min(root.right)));
	}
	
	private static int height(Node root) {
		if(root == null) return -1;
		return Math.max(height(root.left), height(root.right)) + 1;
	}
	
	private static void printNthLevel(Node root, int nth) {
		if(root == null) return;
		if(nth ==1) {
			System.out.print(root.data + " ");
			return;
		}
		printNthLevel(root.left, nth -1);
		printNthLevel(root.right, nth - 1);
	}
	
	private static void display(Node root) {
		if(root == null) return;
		System.out.println(root.data);
		display(root.left);
		display(root.right);
	}
	
	private static void display1(Node root) {
		if(root == null) return;
		System.out.print(root.data + " - > ");
		System.out.print(root.left == null ? "null " : root.left.data + " ");
		System.out.println(root.right == null ? "null" : root.right.data);
		display1(root.left);
		display1(root.right);
	}

	private static class Node {
		private int data;
		private Node left;
		private Node right;
		
		public Node(int data) {
			this.data = data;
		}

	}
}
