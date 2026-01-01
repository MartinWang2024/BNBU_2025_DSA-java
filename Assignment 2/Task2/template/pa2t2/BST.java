
public class BST {
	Node root;

	public BST() {
		this.root = null;
	}

	public Node getRoot() {
		return root;
	}

	public void insertNode(Student s) {
		root = insertNode(root, s);
	}

	protected Node insertNode(Node root, Student s) {//When you change the code, remember to keep the string of the method name "protected Node insertNode("
													// change parameter from int x to Student s
		if (root == null) { 
			return new Node(s);
		}
		if (s.getId() < root.getKey())
			root.setLeft(insertNode(root.getLeft(), s));
		else if (s.getId() > root.getKey())
			root.setRight(insertNode(root.getRight(), s));
		return root;
	}


	// all do not change Student s,because method by key(int x)
	public Node findNode(int x) {
		return findNode(root, x);
	}

	protected Node findNode(Node root, int x) {

		if (root == null)
			return null;
		if (x < root.getKey())
			return findNode(root.getLeft(), x);
		if (x > root.getKey())
			return findNode(root.getRight(), x);
		return root;
	}

	public void deleteNode(int x) {
		root = deleteNode(root, x);
	}

	protected Node deleteNode(Node root, int x) {//When you change the code, remember to keep the string of the method name "protected Node deleteNode("

		if (root == null)
			return root;
		if (x < root.getKey()) 
			root.setLeft(deleteNode(root.getLeft(), x));
		else if (x > root.getKey()) 
			root.setRight(deleteNode(root.getRight(), x));
		else {

			if (root.getLeft() == null) 
				return root.getRight();
			if (root.getRight() == null) 
				return root.getLeft();
			
//			root.setkey(minKey(root.getRight()));
//
//			root.setRight(deleteNode(root.getRight(), root.getKey()));

			Node minNode = minNode(root.getRight());// get the whole node
			root.setkey(minNode.getKey()); // set the key
			root.setStudent(minNode.getStudent()); // set the student object

			root.setRight(deleteNode(root.getRight(), minNode.getKey())); // delete the minimum node in its right subtree
		}
		return root;
	}

	public int minKey(Node root) { // only returns the key
		
		while (root.getLeft() != null) {
			root = root.getLeft();
		}
		return root.getKey(); // returns the key
	}

	public Node minNode(Node root) { // returns the whole node

		while (root.getLeft() != null) {
			root = root.getLeft();
		}
		return root; // returns the whole node
	}

}
