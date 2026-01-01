//You can modify the Answer of the AVLTree.java as the part of pa2t2 after the lab 10 AVLTree.java is due.
public class AVLTree extends BST{
	Node root;

	public AVLTree() {
		super();
	}

	public Node insertNode(Node root, Student s) { //When you change the code, remember to keep the string of the method "public Node insertNode("

		root = super.insertNode(root, s);

		if (root == null) {
			return null;
		}

		// Update height after insertion
		root.updateHeight();

		// Rebalance the tree
		root = rebalance(root);

		return root;
	}

	public Node deleteNode(Node root, int x) {//When you change the code, remember to keep the string of the method name "public Node deleteNode("

		root = super.deleteNode(root, x);

		if (root == null) {
			return null;
		}

		// Update height after deletion
		root.updateHeight();

		// Rebalance the tree
		root = rebalance(root);

		return root;
	}

	private int getBalance(Node node){
		if(node == null){ // check if the node is null
			return 0;
		}

		// return balance factor
		return Node.getHeight(node.getLeft()) - Node.getHeight(node.getRight());
	}

	private Node rebalance(Node node){
		if(node == null){
			return null;
		}

		int balance = getBalance(node);

		// Case 1 & 2 (Left Heavy)
		if(balance > 1){
			if(getBalance(node.getLeft()) >= 0){ // Case 1: LL
				return rightRotate(node);
			} else { // Case 2: LR
				node.setLeft(leftRotate(node.getLeft()));
				return rightRotate(node);
			}
		}

		// Case 3 & 4 (Right Heavy)
		if(balance < -1){
			if(getBalance(node.getRight()) <= 0){ // Case 4: RR
				return leftRotate(node);
			} else { // Case 3: RL
				node.setRight(rightRotate(node.getRight()));
				return leftRotate(node);
			}
		}

		return node;
	}



	private Node rightRotate(Node node){
		Node k1 = node.getLeft(); // store left child
		Node y = k1.getRight(); // store right child of left child

		k1.setRight(node); // perform rotation
		node.setLeft(y); // reassign left child

		node.updateHeight(); // update heights
		k1.updateHeight(); // update heights

		return k1; // return new root
	}

	private Node leftRotate(Node node){
		Node k1 = node.getRight(); // store right child
		Node y = k1.getLeft(); // store left child of right child

		k1.setLeft(node); // perform rotation
		node.setRight(y); // reassign right child

		node.updateHeight(); // update heights
		k1.updateHeight(); // update heights

		return k1; // return new root
	}

}
