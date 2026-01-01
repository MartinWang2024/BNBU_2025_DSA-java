
public class CircularDeque {
	private Integer[] values;
	private int front, rear, counter;
	
	public CircularDeque(int size) {
		values = new Integer[size];
		front = 0;// init front position
		rear = -1;// init rear position
		counter = 0;// init counter == 0
	}

	public boolean isEmpty() {
		return counter == 0;// if empty return ture
	}

	public boolean isFull() {
		return counter == values.length;
	}

	public Integer insertFront(int x) {
		if(isFull()){
			return null;// check full
		}
		front = (front - 1 + values.length) % values.length;// consider circle
		values[front] = Integer.valueOf(x);// change front
		counter++;// counter+1
		return values[front];// return the new
	}

	public Integer deleteFront() {
		if(isEmpty()){
			return null;// check empty
		}
		Integer removeValue = values[front];// store the old
		front = (front + 1) % values.length;// change front
		counter--;// counter-1
		return removeValue;// return old
	}


	public Integer insertLast(int x) {
		if(isFull()){
			return null;// check full
		}
		rear = (rear + 1) % values.length;// consider circle
		values[rear] = Integer.valueOf(x);// change rear
		counter++;// counter+1
		return values[rear];// return the new
	}

	public Integer deleteLast() {
		if(isEmpty()){
			return null;// check empty
		}
		Integer removeValue = values[rear];// store the old
		rear = (rear - 1 + values.length) % values.length;// change rear
		counter--;// counter-1
		return removeValue;// return old

	}

	public void displayCircularDeque() {
		if(isEmpty()){
			System.out.println("front --> |   (empty)   | <-- rear");
		}
		for(int i = 0; i < counter; i++) {
			int index = (front + i) % values.length;// store length

			if(i == 0)
				System.out.printf("front --> |   %d   |%n", values[index]);// print front
			else if(i == counter - 1)
				System.out.printf("           |   %d   | <-- rear%n", values[index]);// print rear
			else
				System.out.printf("           |   %d   |%n", values[index]);// print middle
		}

	}
	
	public static void main(String[] args) {
		CircularDeque cq = new CircularDeque(5);
		cq.insertFront(1);
		cq.insertFront(2);
		cq.insertFront(3);
		cq.insertFront(4);
		cq.insertFront(5);
		cq.displayCircularDeque();

		cq.deleteFront();
		cq.displayCircularDeque();

	}

}
