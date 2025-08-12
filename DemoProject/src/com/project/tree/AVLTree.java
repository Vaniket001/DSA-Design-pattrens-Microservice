package com.project.tree;

public class AVLTree {
	
	private Node root;
	public AVLTree() {}
	
	public static void main(String[] args) {
		int[] arr = {7,1,9,44,36,31,55,10,5,18};
		int[] sortedArr = {5,10, 15,20, 25, 30, 35, 40, 45, 51};
		
		AVLTree avl = new AVLTree();
//		avl.populate(arr);
		avl.populate(sortedArr);
//		avl.populatedSorted(sortedArr);
		System.out.println("balanced :: " + avl.balanced());
		avl.display();
		
	}
	
	
	public void insert(int value) {
		root = insert(root, value);
	}

	private Node insert(Node node, int value) {
		if(node == null) {
			node = new Node(value);
			return node;
		}
		if(value < node.value) {
			node.left = insert(node.left, value);
		}
		if(value >= node.value){
			node.right = insert(node.right, value);
		}
		
		node.height = Math.max(height(node.left), height(node.right)) + 1;
		
		return rotate(node);
	}
	
	private Node rotate(Node node) {
		
		if(height(node.left) - height(node.right) > 1) {
			if(height(node.left.left) > height(node.left.right)) {
				return rotateRight(node);
			}
			if(height(node.left.left) < height(node.left.right)){
				node.left =  rotateLeft(node.left);
				return rotateRight(node);
			}
		} 
		if(height(node.right) - height(node.left) > 1){
			if(height(node.right.right) > height(node.right.left)) {
				return rotateLeft(node);
			}
			
			if(height(node.right.right) < height(node.right.left)) {
				node.right = rotateRight(node.right);
				return rotateLeft(node);
			}
		}
		return node;
	}

	private Node rotateRight(Node p) {
		Node c = p.left;
		Node t = c.right;
		c.right = p;
		p.left = t;
		
		p.height = Math.max(height(p.left), height(p.right)) + 1;
		c.height = Math.max(height(c.left), height(c.right)) + 1;
		return c;
	}
	
	private Node rotateLeft(Node p) {
		Node c = p.right;
		Node t = c.left;
		c.left = p;
		p.right = t;
		
		p.height = Math.max(height(p.left), height(p.right)) + 1;
		c.height = Math.max(height(c.left), height(c.right)) + 1;
		return c;
	}


	public void populate(int[] arr) {
		for(int i = 0; i < arr.length; i++) {
			this.insert(arr[i]);
		}
	}
	
	public void populatedSorted(int[] arr) {
		populatedSorted(arr, 0, arr.length);
	}
	
	private void populatedSorted(int[] arr, int start, int end) {
		if(start >= end) {
			return;
		}
		int mid = start + (end - start)/2;
		this.insert(arr[mid]);
		populatedSorted(arr, start, mid);
		populatedSorted(arr, mid + 1, end);
	}
	
	public void display() {
		display(root, "Root node value is : ");
	}

	private void display(Node node, String msg) {
		if(node == null) {
			return;
		}
		System.out.println(msg + node.value);
		display(node.left, "Left node value of " + node.value + " is : ");
		display(node.right, "Right node value of " + node.value + " is : ");
	}

	public int height(Node node) {
		if(node == null) {
			return -1;
		}
		return node.height;
	}
	
	public boolean balanced() {
		return balanced(root);
	}

	private boolean balanced(Node node) {
		if(node == null) {
			return true;
		}
		return Math.abs(height(node.left) - height(node.right)) <= 1 && balanced(node.left) && balanced(node.right);
	}

	private static class Node{
		
		private Node left;
		private Node right;
		private int value;
		private int height;
		
		public Node(int value) {
			this.value = value;
		}
		
	}
}
