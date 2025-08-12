package com.project.tree2;

import java.util.LinkedList;
import java.util.Queue;

public class BinaryTreeBasics {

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
        
        System.out.println("Size :: " + size(root));
        System.out.println("Sum :: " + sum(root));
        System.out.println("Multiply :: " + multiply(root));
        System.out.println("Max :: " + max(root));
        System.out.println("Min :: " + min(root));
        System.out.println("height :: " + height(root)); 
        nthLevel(root, 3);
        System.out.println();
        bfs(root);

	}
	
	public static int height(Node root) {
		if(root == null) return -1;
		
		return 1 + Math.max(height(root.left), height(root.right));
	}
	
	public static int size(Node root) {
		if(root == null) return 0;		
		
		return size(root.left) + size(root.right) + 1;
	}
	
	public static int sum(Node root) {
		if(root == null) return 0;
		
		return root.data + sum(root.left) + sum(root.right);
	}
	
	public static int multiply(Node root) {
		if(root == null) return 1;
		
		return root.data * multiply(root.left) * multiply(root.right);
	}
	
	public static int max(Node root) {
		if(root == null) return Integer.MIN_VALUE;
		
		return Math.max(root.data, Math.max(max(root.left), max(root.right)));
	}
	
	public static int min(Node root) {
		if(root == null) return Integer.MAX_VALUE;
		
		return Math.min(root.data, Math.min(min(root.left), min(root.right)));
	}
	
	public static void display(Node root) {
		
		if(root == null) {
			return;
		}
		
		System.out.print(root.data + " - > ");
		System.out.print(root.left == null ? "null " : root.left.data + " ");
		System.out.println(root.right == null ? "null" : root.right.data);
		
		display(root.left);
		display(root.right);
	}
	
	public static void preOrder(Node root) {
		if(root == null) {
			return;
		}
		System.out.println(root.data);
		preOrder(root.left);
		preOrder(root.right);
	}
	
	public static void inOrder(Node root) {
		if(root == null) {
			return;
		}
		inOrder(root.left);
		System.out.println(root.data);
		inOrder(root.right);
	}
	
	public static void postOrder(Node root) {
		if(root == null) {
			return;
		}
		postOrder(root.left);
		postOrder(root.right);
		System.out.println(root.data);
	}
	
	public static void nthLevel(Node root, int nth) {
		if(root == null) return;
		if(nth == 0) {
			System.out.print(root.data + " ");
		}
		nthLevel(root.left, nth - 1);
		nthLevel(root.right, nth - 1);
	}
	
	public static void bfs(Node root) {
		if(root == null) return;
		
		Queue<Node> q = new LinkedList<>();
		q.offer(root);
		while(!q.isEmpty()) {
			int levelSize = q.size();
			for(int i = 0; i < levelSize; i++) {
				Node node = q.poll();
				System.out.print(node.data + " ");
				if(node.left != null) q.offer(node.left);
				if(node.right != null) q.offer(node.right);				
			}
			System.out.println();
			
		}
	}
	
	private static class Node{
		private int data;
		private Node left;
		private Node right;
		
		public Node(int data) {
			this.data = data;
		}
	}

}
