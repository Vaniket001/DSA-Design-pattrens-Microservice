package com.project.tree;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class BreathFirstSearch {

	public static void main(String[] args) {

		int[] arr = { 1, 2, 2, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4 };
		Node root = buildTree(arr);

		levelTraversal(root);
		
		System.out.println("levelTraversalList :: " + levelTraversalList(root));

	}

	private static Node buildTree(int[] arr) {

		if (arr.length == 0)
			return null;

		Node root = new Node(arr[0]);
		Queue<Node> q = new LinkedList<>();
		q.add(root);

		int i = 1;
		while (i < arr.length) {
			Node node = q.remove();

			if (i < arr.length) {
				node.left = new Node(arr[i++]);
				q.add(node.left);
			}

			if (i < arr.length) {
				node.right = new Node(arr[i++]);
				q.add(node.right);
			}
		}

		return root;
	}

	private static void levelTraversal(Node root) {

		if (root == null)
			return;

		Queue<Node> q = new LinkedList<>();
		q.add(root);

		while (!q.isEmpty()) {
			int levelSize = q.size();
			for (int i = 0; i < levelSize; i++) {
				Node removed = q.remove();
				System.out.print(removed.data + " ");

				if (removed.left != null) {
					q.add(removed.left);
				}

				if (removed.right != null) {
					q.add(removed.right);
				}
			}
			System.out.println();

		}
	}
	
	private static List<List<Integer>> levelTraversalList(Node root){
		
		List<List<Integer>> ans = new ArrayList<>();
		Queue<Node> q = new LinkedList<>();
		q.add(root);
		
		while(!q.isEmpty()) {
			int levelSize = q.size();
			List<Integer> list = new ArrayList<>();
			for(int i = 0; i < levelSize; i++) {
				Node removed = q.remove();
				list.add(removed.data);
				
				if(removed.left != null) {
					q.add(removed.left);
				}
				
				if(removed.right != null) {
					q.add(removed.right);
				}
			}
			ans.add(list);
			
		}
		
		return ans;
	}

	private static class Node {

		private Node left;
		private Node right;
		private int data;

		public Node(int data) {
			this.data = data;
		}
	}

}
