package coding.dsa.tree;

public class BinarySearchTree {

	public static void main(String[] args) {
//		int[] arr = { 5, 3, 8, 1, 13, 17, 9, 4, 15, 7, 14, 12 };
//		BinarySearchTree bst = new BinarySearchTree();
//		bst.populate(arr);
//		bst.display();
//		System.out.println("balanced :: " + bst.balanced());
		
		int[] arrSorted = { 1,2,3,4,5,6,7,8,9};
		BinarySearchTree bstSorted = new BinarySearchTree();
		bstSorted.populateSorted(arrSorted);
		bstSorted.display();
		System.out.println("isbstSorted balanced :: " + bstSorted.balanced());
		
		bstSorted.preOrderTraversal();
		System.out.println();
		bstSorted.inOrderTraversal();
		System.out.println();
		bstSorted.postOrderTraversal();
	}

	private Node root;

	public BinarySearchTree() {
	}

	public int height(Node node) {
		if (node == null) {
			return -1;
		}
		return node.height;
	}

	public boolean isEmpty() {
		return this.root == null;
	}

	public void display() {
		display(root, "Root Node :");
	}

	private void display(Node node, String details) {
		if (node == null) {
			return;
		}
		System.out.println(details + node.getValue());
		display(node.left, "left child of " + node.getValue() + " : ");
		display(node.right, "right child of " + node.getValue() + " : ");
	}

	public void insert(int value) {
		root = insert(root, value);
	}

	private Node insert(Node node, int value) {
		if (node == null) {
			node = new Node(value);
			return node;
		}
		if (value < node.getValue()) {
			node.left = insert(node.left, value);
		}
		if (value > node.getValue()) {
			node.right = insert(node.right, value);
		}

		node.height = (Math.max(height(node.left), height(node.right)) + 1);
		return node;
	}

	public void populate(int[] arr) {
		for (int i = 0; i < arr.length; i++) {
			this.insert(arr[i]);
		}
	}
	
	public void populateSorted(int[] arr) {
		populateSorted(arr, 0, arr.length);
	}
	private void populateSorted(int[] arr, int start, int end) {
		if(start >= end) {
			return;
		}
		int mid = start + (end - start)/2;
		insert(arr[mid]);
		populateSorted(arr,start, mid);
		populateSorted(arr, mid+1, end);
	}

	public boolean balanced() {
		return balanced(root);
	}

	private boolean balanced(Node node) {
		if (node == null) {
			return true;
		}
		return Math.abs(height(node.left) - height(node.right)) <= 1 && balanced(node.left) && balanced(node.right);
	}
	
	public void preOrderTraversal() {
		preOrderTraversal(root);
	}
	private void preOrderTraversal(Node node) {
		if(node == null) {
			return;
		}
		System.out.print(node.value + " -> ");
		preOrderTraversal(node.left);
		preOrderTraversal(node.right);
	}
	
	public void inOrderTraversal() {
		inOrderTraversal(root);
	}
	private void inOrderTraversal(Node node) {
		if(node == null) {
			return;
		}
		inOrderTraversal(node.left);
		System.out.print(node.value + " -> ");
		inOrderTraversal(node.right);
	}
	
	public void postOrderTraversal() {
		postOrderTraversal(root);
	}
	private void postOrderTraversal(Node node) {
		if(node == null) {
			return;
		}
		postOrderTraversal(node.left);
		postOrderTraversal(node.right);
		System.out.print(node.value + " -> ");
	}

	private static class Node {
		private Node left;
		private Node right;
		private int value;
		private int height;

		public Node(int value) {
			this.value = value;
		}

		public int getValue() {
			return this.value;
		}
	}
}
