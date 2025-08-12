package com.project.tree;

import java.util.Scanner;

public class BinaryTree {
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		BinaryTree bt = new BinaryTree();
		bt.populate(sc);
		System.out.println("<<<<<<<<<<<<<<<<>>>>>>>>>>>>>>>>>>");
		bt.display();
	}
	
	public BinaryTree() {}
	private Node root;
	
	public void populate(Scanner sc) {
		System.out.println("Enter the root node :: ");
		int value = sc.nextInt();
		root = new Node(value);
		populate(root, sc);
	}

	private void populate(Node node, Scanner sc) {
		System.out.println("Do you want to enter left of " + node.value);
		boolean left = sc.nextBoolean();
		if(left) {
			System.out.println("Enter the value of the left of the node " + node.value);
			int leftValue = sc.nextInt();
			node.left = new Node(leftValue);
			populate(node.left, sc);
		}
		System.out.println("Do you want to enter right of " + node.value);
		boolean right = sc.nextBoolean();
		if(right) {
			System.out.println("Enter the value of the right of the node " + node.value);
			int rightValue = sc.nextInt();
			node.right = new Node(rightValue);
			populate(node.right, sc);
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
		int value;
		Node left;
		Node right;
		public Node(int value) {
			this.value = value;
		}
	}
}
