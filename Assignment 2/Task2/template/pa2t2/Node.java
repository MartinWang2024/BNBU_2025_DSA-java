public class Node{
	private int key;
	private Student student;
	private int height;
	private Node left, right;


	public Node(Student student) { // new constructor to create a node with a Student object
		this.key = student.getId(); // set key as student ID
		this.student = student;
		this.height = 0; // height initialized to 0
		this.left = null;
		this.right = null;
	}


	public Node(int key) { //When you change the code, remember to keep the string of the method name "public Node("
		this.key = key;
		this.left = null;
		this.right = null;
	}
	

	public int getKey() {return key;}

	public Student getStudent(){return student;} // new method to get the Student object
	public int getHeight() {return height;}

	public static int getHeight(Node node) { // static method to get height of a node
		return node == null ? -1 : node.height;
	}

	public Node getLeft() {return left;}
	public Node getRight() {return right;}

	public void setkey(int key) {this.key= key;}
	public void setLeft(Node node) {left = node;}
	public void setRight(Node node) {right= node;}

	public void setStudent(Student student) { this.student = student; } // new method to set the Student object

	public void updateHeight() { // update height of the node
		int lheight = left == null ? -1 : left.height;
		int rheight = right == null ? -1 : right.height;
		height = (lheight > rheight ? lheight : rheight) + 1;
	}

    /** Get text to be printed */
	public String getText() {return String.valueOf(key);}
}