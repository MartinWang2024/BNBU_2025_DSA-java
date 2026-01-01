public class Stack {
	private Integer[] values;
	private int top;
	public Stack(int size) {
		this.values = new Integer[size];
		top = -1;
	}
	public boolean isEmpty() {
		return this.top < 0;
	}
	public boolean isFull() {
		return this.top == this.values.length - 1;
	}
	public Integer top() {
		if(top < 0)
			return null;
		return this.values[top];
	}
	public Integer push(String x) {
		if(isFull())
			return null;
		this.values[++top] = Integer.valueOf(x);
		return top();
	}
	public Integer push(Integer x) {
		if(isFull())
			return null;
		this.values[++top] = x;
		return top();
	}
	public Integer pop() {
		if(top < 0)
			return null;
		return this.values[top --];
	}
	public void displayStack() {
		System.out.print("top -->");
		for(int i = this.top; i >= 0; i --)
			System.out.println("\t|\t " + this.values[i].intValue() + "\t|");
		System.out.println("\t+---------------+");
	}
	public static int computePostfix(String postfix) {
		Stack stack =new Stack(50);// create stack
		String[] tokens = postfix.split(",");// delete ,
		for(String token : tokens) {
			if(token.equals("+")) {// check +
				int b = stack.pop();// pop b
				int a = stack.pop();// pop a
				stack.push(a + b);// push a+b
			} else if(token.equals("-")) {// check -
				int b = stack.pop();// pop b
				int a = stack.pop();// pop a
				stack.push(a - b);// push a-b
			} else if(token.equals("*")) {// check *
				int b = stack.pop();// pop b
				int a = stack.pop();// pop a
				stack.push(a * b);// push a*b
			} else if(token.equals("/")) {// check /
				int b = stack.pop();// pop b
				int a = stack.pop();// pop a
				stack.push(a / b);// push a/b
			} else {
				stack.push(token);// nothing, push number
			}
		}
		return stack.pop();// return the result
	}
	public static void main(String[] args) {
		int result = Stack.computePostfix("2,10,+,9,6,-,/");
		System.out.println("Result = " + result);
	}

}
