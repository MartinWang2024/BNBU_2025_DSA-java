public class List {

    private Node head;

    public List() {
        this.head = null;
    }

    public boolean isEmpty() {
        return this.head == null;
    }

    public Node insertNode(int index, double x) {
        if (index < 0)
            return null;
        int currIndex = 1;
        Node currNode = this.head;
        while (currNode != null && index > currIndex) {
            currNode = currNode.getNext();
            currIndex++;
        }
        if (index > 0 && currNode == null)
            return null;

        Node newNode = new Node(x);
        if (index == 0) {
            newNode.setNext(this.head);
            this.head = newNode;
        } else {
            newNode.setNext(currNode.getNext());
            currNode.setNext(newNode);
        }
        return newNode;
    }

    public Node findNode(double x) {
        for (Node currNode = head; currNode != null; currNode = currNode.getNext())
            if (currNode.getData() == x)
                return currNode;
        return null;
    }

    public Node removeNode(double x) {
        if (head == null)
            return null;
        Node currNode = head;
        if (head.getData() == x) {
            this.head = head.getNext();
            return currNode;
        }
        for (; currNode.getNext() != null; currNode = currNode.getNext())
            if (currNode.getNext().getData() == x) {
                Node matchNode = currNode.getNext();
                currNode.setNext(matchNode.getNext());
                return matchNode;
            }
        return null;
    }

    public void displayList() {
        Node currNode = head;
        if (currNode != null) {
            System.out.print(currNode.getData());
            for (currNode = currNode.getNext(); currNode != null; currNode = currNode.getNext()) {
                System.out.print(" -> " + currNode.getData());
            }
        }
        System.out.println();
    }


//    public void removeDuplicates() {
//        Node fake = new Node(0); // fake head node
//        fake.setNext(head);// link fake to the real head
//        Node preNode = fake;
//        Node currNode = head;
//        while (currNode != null) {// for each node
//            Node runnerPreNode = currNode;
//            Node nextNode = currNode.getNext();// runner node
//            boolean hasDuplicate = false;
//            while (nextNode != null) {
//                if (nextNode.getData() == currNode.getData()) {// found duplicate
//                    runnerPreNode.setNext(nextNode.getNext());// remove duplicate
//                    nextNode = runnerPreNode.getNext();// move to next node
//                    hasDuplicate = true;
//                } else {
//                    runnerPreNode = nextNode;// move runnerPreNode forward
//                    nextNode = nextNode.getNext();// move to next node
//                }
//            }
//            if (hasDuplicate) {
//                preNode.setNext(currNode.getNext());// remove currNode
//                currNode = preNode.getNext();// move currNode forward
//            } else {
//                preNode = currNode;// move preNode forward
//                currNode = currNode.getNext();// move currNode forward
//            }
//        }
//        head = fake.getNext();// update head
//    }

    public void reverseList() {
        Node preNode = null;
        Node currNode = this.head;
        Node nextNode = null;

        while (currNode != null){
            nextNode = currNode.getNext();// save next node
            currNode.setNext(preNode); // reverse the link
            preNode = currNode; // move preNode forward
            currNode = nextNode; // move currNode forward
        }
        this.head = preNode; // update head to the new first node
    }


//    public int removeNodes(double x) {
//        int occurrences = 0;
//        Node current = head;
//        Node previous = null;
//        boolean foundDuplicate = false;
//
//        while (current != null) {
//            // If the current node's value is equal to x
//            if (current.getData() == x) {
//                occurrences++;
//                if (previous == null) {
//                    head = current.getNext();  // If it's the first node, update head
//                } else {
//                    previous.setNext(current.getNext());  // Skip the current node
//                }
//                current = current.getNext();  // Move to the next node
//                foundDuplicate = true;
//            } else {
//                previous = current;
//                current = current.getNext();  // Move to the next node
//            }
//        }
//
//        // If any node was removed and the list is empty, return null
//        if (foundDuplicate && head == null) {
//            return -1;  // Indicates the list is empty after removal
//        }
//
//        return occurrences;  // Return the number of removed occurrences
//    }

    public int removenodes(double x){

        int occurences = 0;

        while(head != null && head.getData() == x){// for head
            occurences++;
            head = head.getNext();
        }
        if(isEmpty()){
            return 0;
        }
        Node currNode = head;
        for(; currNode.getNext() != null; ){
            if(currNode.getNext().getData() == x){
                occurences++;
                currNode.setNext(currNode.getNext().getNext());
            }
            else{
                currNode = currNode.getNext();
            }
        }
        return occurences;
    }

    public void removeDuplicates(){
        if(head == null || head.getNext() == null){
            return;
        }
        Node preNode = head;
        Node currNode = preNode.getNext();
        while(currNode != null){
            Node runNode = currNode;
            boolean isDuplicate = false;
            while(runNode.getNext() != null){
                if (currNode.getData() == runNode.getNext().getData()){
                    runNode.setNext(runNode.getNext().getNext());
                    isDuplicate = true;
                }
                else{
                    runNode = runNode.getNext();
                }
            }
            if(isDuplicate){
                currNode =
            }
            currNode = currNode.getNext();
        }
    }


    public static void main(String[] args) {
        List myList  = new List();
        myList.insertNode(0, 1);
        myList.insertNode(1, 1);
        myList.insertNode(2, 2);
        myList.insertNode(3, 3);
        myList.insertNode(4, 3);

        myList.displayList();
        myList.removeDuplicates();
        myList.displayList();
    }
}
