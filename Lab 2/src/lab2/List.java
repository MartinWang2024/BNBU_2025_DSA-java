package lab2;

public class List {
    private Node head;

    // init: null
    public List() {
        this.head = null;
    }

    // if is empty -> true, else -> false
    public boolean isEmpty(){
        return this.head == null;
    }

    public Node insertNode(int index, double x) {
        // checke if it is valid
        if(index < 0){
            return null;
        }

        //find the current node
        int currIndex = 1;// init currIndex
        Node currNode = this.head;
        while(index > currIndex && currNode != null){ // find
            currNode = currNode.getNext();
            currIndex++;
        }

        // if it exceeds
        if(index > 0 && currNode == null){
            return null;
        }

        // creat new node
        Node newNode = new Node(x);

        // Accord the index to insert
        if(index == 0){// insert at the start
            newNode.setNext(this.head);
            this.head = newNode;
        }
        // insert in the middle or the end
        else{
            newNode.setNext(currNode.getNext());
            currNode.setNext(newNode);
        }
        return newNode;
    }

    public Node findNode(double x){
        Node currNode = this.head;

        while(currNode != null){
            if(x == currNode.getData()){
                return currNode;// find the node
            }
            currNode = currNode.getNext();
        }
        return null;// if not exist
    }

    public Node removeNode(double x){
        if(isEmpty()){
            return null;// list is empty, can't remove it
        }

        // 1. removeNode = the first node
        if(this.head.getData() == x){
            Node removeNode = this.head;
            this.head = this.head.getNext();
            return removeNode;
        }

        // 2. removeNode in the middle or the end
        Node preNode = this.head;
        Node currNode = this.head.getNext();
        while(currNode != null){
            if(x == currNode.getData()){
                // change the pointer of the nextNode
                preNode.setNext(currNode.getNext());
                return currNode;
            }
            // determine the value of nodes
            preNode = currNode;
            currNode = currNode.getNext();
        }

        return null; // This node doesn't exist in the list
    }



    public void displayList() {
        Node current = this.head;
        while(current != null){// print data
            System.out.print(current.getData());

            // print "->"
            if(current.getNext() != null){
                System.out.print(" -> ");
            }
            current = current.getNext();
        }
        System.out.println("");// /n
    }



    public static void main(String[] args) {
        List myList  = new List();
        System.out.println(myList.isEmpty());
        myList.insertNode(0, 1);
        System.out.println("Data of head: " + myList.head.getData());
        myList.displayList();
        myList.insertNode(1, 2);
        myList.displayList();
        myList.insertNode(0, 3);
        myList.displayList();
        myList.insertNode(4, 4);// -> null
        myList.displayList();
        myList.insertNode(-4, 5);// -> null
        myList.displayList();
        System.out.println(myList.findNode(2).getData());
        myList.removeNode(1);
        myList.displayList();
        myList.removeNode(4); // no change
        myList.displayList();
    }

}