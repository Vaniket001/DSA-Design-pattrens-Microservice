package com.project.tree2;

import java.util.Scanner;

public class BinaryTree {
	
	private Node root;

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		BinaryTree bt = new BinaryTree();
		bt.populate(sc);
		System.out.println("<<<<<<<<<<<<<<<<>>>>>>>>>>>>>>>>>>");
		bt.display();

	}
	
	public void populate(Scanner scanner) {
		System.out.println("Enter the root Node : ");
		int val = scanner.nextInt();
		root = new Node(val);
		populate(scanner, root);
	}
	
	private void populate(Scanner scanner, Node node) {
		System.out.println("Do you want to enter left of " + node.value);
		boolean left = scanner.nextBoolean();
		if(left) {
			System.out.println("Enter the value of the left of " + node.value);
			int val = scanner.nextInt();
			node.left = new Node(val);
			populate(scanner, node.left);
		}
		System.out.println("Do you want to enter right of " + node.value);
		boolean right = scanner.nextBoolean();
		if(right) {
			System.out.println("Enter the value of the right of " + node.value);
			int val = scanner.nextInt();
			node.right = new Node(val);
			populate(scanner, node.right);
		}
	}
	
	public void display() {
		display(root, "");
	}
	
	private void display(Node node, String indent) {
		if(node == null) {
			return;
		}
		System.out.println(indent + node.value);
		display(node.left, indent + "\t");
		display(node.right, indent + "\t");
	}
	
	
	private static class Node{
		
		private int value;
		private Node left;
		private Node right;
		
		public Node(int value) {
			this.value = value;
		}
	}

}
