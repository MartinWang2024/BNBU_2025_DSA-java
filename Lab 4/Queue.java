
public class Queue {
	private Double[] values;
	private int front;
	private int rear;
	private int counter;

	public Queue(int size) {
		values = new Double[size];
		front = 0;// init front position
		rear = -1;// init rear position
		counter = 0;// init counter == 0
	}

	public boolean isEmpty(){
		return counter == 0;// if empty return ture
	}

	public boolean isFull(){
		return counter == values.length;
	}// if full return ture

	public Double enqueue(double x){
		if(isFull()){
			return null;// check full
		}
		rear = (rear + 1) % values.length;// consider circle
		values[rear] = Double.valueOf(x);// change rear
		counter++;// counter+1
		return values[rear];// return the new
	}

	public Double dequeue(){
		if(isEmpty()){
			return null;// check empty
		}
		Double removeValue = values[front];// store the old
		front = (front + 1) % values.length;// change front
		counter--;// counter-1
		return removeValue;// return old
	}

	public void displayQueue() {
		if (isEmpty()) {
			System.out.println("front --> |   (empty)   | <-- rear");// if empty
			return;
		}

		for (int i = 0; i < counter; i++) {
			int index = (front + i) % values.length;// store length

			if (i == 0)
				System.out.printf("front --> |   %.4f   |%n", values[index]);// print front
			else if (i == counter - 1)
				System.out.printf("           |   %.4f   | <-- rear%n", values[index]);// print rear
			else
				System.out.printf("           |   %.4f   |%n", values[index]);// print middle
		}
	}
	
	public static void main(String[] args) {
		Queue myQueue = new Queue(4);
		System.out.println(myQueue.isEmpty());
		myQueue.enqueue(-2);
		myQueue.enqueue(3);
		myQueue.enqueue(1);
		System.out.println("The queue has 3 items: -2, 3, 1");
		myQueue.displayQueue();
		myQueue.enqueue(8);
		myQueue.enqueue(6);
		System.out.println("The queue has 4 items: -2, 3, 1, 8");
		System.out.println(myQueue.isFull());
		myQueue.displayQueue();		
		myQueue.dequeue();
		myQueue.dequeue();
		System.out.println("The queue has 2 items: 1, 8");
		myQueue.displayQueue();
		myQueue.dequeue();
		myQueue.dequeue();
		myQueue.dequeue();
		System.out.println("The queue is empty:");
		myQueue.displayQueue();

	}
}
