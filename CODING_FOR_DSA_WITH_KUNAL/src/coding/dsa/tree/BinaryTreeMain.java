package coding.dsa.tree;

import coding.dsa.tree.BinaryTree.Node;

public class BinaryTreeMain {

	public static void main(String[] args) {// 1 2 40 50 60 4
		
		BinaryTree bt = new BinaryTree();
//		Scanner sc = new Scanner(System.in);
//		bt.populate(sc);
//		
//		bt.display();
//		System.out.println();
//		bt.prettyDisplay();
		
		Node root = new Node(15);
		Node l1 = new Node(6);
		Node l2 = new Node(8);
		
		Node r1 = new Node(9);
		Node r2 = new Node(14);
		Node r3 = new Node(10);
		
		bt.root = root;
		bt.root.left = l1;
		bt.root.right = r1;
		
		l1.left = l2;
		l1.right = r2;
		
		l2.right = r3;
		
		bt.prettyDisplay();
	}

}
