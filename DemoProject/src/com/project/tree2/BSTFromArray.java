package com.project.tree2;

public class BSTFromArray {

	public static void main(String[] args) {
		Integer[] arr = { 40, 20, 60, 10, 30, 50, 70, null, null, 25 };
		TreeNode root = constructBST(arr);
		printInOrder(root); // Should print BST in sorted order
	}
	
	public static void delete(TreeNode node, int target) {
		
	}

	// Construct BST by inserting nodes in given array (ignoring nulls)
	public static TreeNode constructBST(Integer[] arr) {
		if (arr == null || arr.length == 0 || arr[0] == null) {
			return null;
		}

		TreeNode root = new TreeNode(arr[0]);
		for (int i = 1; i < arr.length; i++) {
			if (arr[i] != null) {
				insertIntoBST(root, arr[i]);
			}
		}
		return root;
	}

	// Helper method to insert a value into BST
	public static void insertIntoBST(TreeNode root, int val) {
		TreeNode current = root;
		while (true) {
			if (val < current.val) {
				if (current.left == null) {
					current.left = new TreeNode(val);
					break;
				} else {
					current = current.left;
				}
			} else {
				if (current.right == null) {
					current.right = new TreeNode(val);
					break;
				} else {
					current = current.right;
				}
			}
		}
	}

	// Helper method to print BST in-order (for verification)
	public static void printInOrder(TreeNode root) {
		if (root == null)
			return;
		printInOrder(root.left);
		System.out.print(root.val + " ");
		printInOrder(root.right);
	}

	static class TreeNode {
		int val;
		TreeNode left;
		TreeNode right;

		TreeNode() {
		}

		TreeNode(int val) {
			this.val = val;
		}

	}

}
