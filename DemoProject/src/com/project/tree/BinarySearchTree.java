package com.project.tree;

public class BinarySearchTree {
	private static Node root;
	
	public static void main(String[] args) {
		int[] arr = {6,3,4,9,6,1,7,15,11};
		
		BinarySearchTree bst =  new BinarySearchTree();
		bst.populate(arr);
		
		bst.display(root, "root node : ");
		
		System.out.println("balanced :: " + bst.balanced());
		System.out.println("height :: " + bst.height(root));
		System.out.println("<<<<<<<<<<<<<<<<<<<<>>>>>>>>>>>>>>>>>>>>");
		bst.preOrder();
		System.out.println();
		bst.inOrder();
		System.out.println();
		bst.postOrder();
	}
	
	
	
	public int height(Node node) {
		if(node == null) {
			return -1;
		}
		return node.height;
	}
	
	public boolean isEmpty() {
		return root == null;
	}
	
	public void display(Node node, String details) {
		if(node == null) {
			return;
		}
		System.out.println(details + node.getValue());
		display(node.left, "Left child of " + node.getValue() + " : ");
		display(node.right, "Right child of " + node.getValue() + " : ");
	}
	
	public void insert(int vaule) {
		root = insert(root, vaule);
	}
	
	private Node insert(Node node, int value) {
		if(node == null) {
			node = new Node(value);
			return node;
		}
		
		if(node.getValue() > value) {
			node.left = insert(node.left, value);
		}
		
		if(node.getValue() < value) {
			node.left = insert(node.left, value);
		}
		
		node.height = Math.max(height(node.left), height(node.right)) + 1;
		
		return node;
	}
	
	public void populate(int[] arr) {
		for(int n: arr) {
			insert(n);
		}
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
	
	public void preOrder() {
		preOrder(root);
	}

	private void preOrder(Node node) {
		if(node == null) {
			return;
		}
		System.out.print(node.getValue() + " -> ");
		preOrder(node.left);
		preOrder(node.right);
	}
	
	public void inOrder() {
		inOrder(root);
	}

	private void inOrder(Node node) {
		if(node == null) {
			return;
		}
		inOrder(node.left);
		System.out.print(node.getValue() + " -> ");
		inOrder(node.right);
	}
	
	public void postOrder() {
		postOrder(root);
	}

	private void postOrder(Node node) {
		if(node == null) {
			return;
		}
		postOrder(node.left);
		postOrder(node.right);
		System.out.print(node.getValue() + " -> ");
	}


	private static class Node{
		private Node left;
		private Node right;
		private int value;
		private int height;
		
		public Node(int value) {
			this.value = value;
		}
		
		public int getValue() {
			return value;
		}
	}
}
