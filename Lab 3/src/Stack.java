public class Stack {
    private Double[] values;
    private int top;

    public Stack(int size) {
        values = new Double[size];
        top = -1;// distinguish empty and 0
    }

    public boolean isEmpty(){
        return top == -1;// check empty
    }

    public boolean isFull(){
        return top == values.length - 1;//return length - 1
    }

    public Double top(){
        if(isEmpty()){//if stack is empty
            return null;
        }
        return values[top];// return top
    }

    public Double push(double x){
        if(isFull()){
            return null;
        }
        values[++top] =Double.valueOf(x);//push the new number into stack
        return top();// return the new number
    }

    public Double pop(){
        if (isEmpty()){
            return null;// failed to operate
        }
        return values[top--];//return the poped number
        // top-1
        // values[] - 1
    }

    public void displayStack() {
        System.out.print("top -->");// top
        for(int i =top; i >= 0; i --)// print all number in stack
            System.out.println("\t|\t " +
                    String.format("%, .4f",values[i].doubleValue()) +
                    "\t|");
        System.out.println("\t+-----------------------+");
    }


    public static void main(String[] args) {
        Stack myStack = new Stack(4);// creat the stack
        System.out.println(myStack.isEmpty());// check
        myStack.push(-3);// push -3
        myStack.push(5);// push 5 -> -3,5
        System.out.println("The stack has 2 items:");
        myStack.displayStack();// show
        myStack.push(1);// push 1 -> -3,5,1
        myStack.push(2);// push 2 -> -3,5,1,2
        myStack.push(-1);// push -1 -> -3,5,1,2 is full!!
        System.out.println("The stack has 4 items:");
        myStack.displayStack();
        System.out.println("The top is: " + myStack.top());
        System.out.println(myStack.isFull());
        myStack.pop();// pop 2 -> -3,5,1
        myStack.pop();// pop 1 -> -3,5
        myStack.pop();// pop 5 -> -3
        myStack.pop();// pop -3 ->
        System.out.println("The stack is empty:");
        myStack.displayStack();
    }
}
