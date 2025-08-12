package coding.dsa.tree;

public class AVLTree {
	
	public static void main(String[] args) {
		int[] arr = {7,1,9,44,36,31,55,10,5,18};
		int[] sortedArr = {5,10, 15,20, 25, 30, 35, 40, 45, 51};
		
		AVLTree avl = new AVLTree();
		avl.populate(sortedArr);
//		avl.populatedSorted(sortedArr);
		avl.display();
		
	}
	
	private Node root;
	public AVLTree() {}
	
	public void insert(int val) {
		root = insert(root, val);
	}
	
	private Node insert(Node node, int val) {
		if(node == null) {
			node = new Node(val);
			return node;
		}
		
		if(val < node.getValue()) {
			node.left = insert(node.left, val);
		}
		
		if(val > node.getValue()) {
			node.right = insert(node.right, val);
		}
		
		node.height = Math.max(height(node.left), height(node.right)) + 1;
		return rotate(node);
	}
	
	private Node rotate(Node node) {
		if (height(node.left) - height(node.right) > 1) {
			if(height(node.left.left) > height(node.left.right)) {
				return rotateRight(node);
			}
			
			if(height(node.left.left) < height(node.left.right)) {
				node.left = rotateLeft(node.left);
				return rotateRight(node);
			}

		}
		if (height(node.right) - height(node.left) > 1) {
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

	public void populate(int[] nums) {
		for(int i = 0; i < nums.length; i++) {
			this.insert(nums[i]);
		}
		
	}
	
	public void populatedSorted(int[] nums) {
		populatedSorted(nums, 0, nums.length);
	}
	
	private void populatedSorted(int[] nums, int start, int end) {
		if(start >= end) {
			return;
		}
		int mid = start + (end - start)/2;
		this.insert(nums[mid]);
		populatedSorted(nums, start, mid);
		populatedSorted(nums, mid + 1, end);
	}
	
	public void display() {
		display(this.root, "Root node is : ");
	}
	
	private void display(Node node, String msg) {
		if(node == null) {
			return;
		}
		System.out.println(msg + node.getValue());
		display(node.left, "Left node of " + node.getValue() + " is : ");
		display(node.right, "Right node of " + node.getValue() + " is : ");
	}

	public boolean isEmpty() {
		return root == null;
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

	private class Node{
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
