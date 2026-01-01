
import java.util.*;

public class MaxHeap {
	int A[];
	int size;
	
	public MaxHeap(int A[]) {
		/*YOUR CODE HERE*/
		this.A = A;
		this.size = A.length;
	}
	
	public boolean insert(int x) {
		/*YOUR CODE HERE*/
		if(size >= A.length){ // check if heap is full
			return false;
		}
		int hole = size++; // increment size after assigning
		while(hole > 0 && x > A[(hole - 1) / 2]){ // parent index is (hole - 1) / 2
			A[hole] = A[(hole - 1) / 2]; //	let parent down
			hole = (hole - 1) / 2; // move hole up to parent's index
		}
		A[hole] = x; // place x in the correct position
		return true;
	}
	
	public int deleteMax() {
		/*YOUR CODE HERE*/
		if(size == 0){ // check if heap is empty
			return -1;
		}
		int max = A[0]; // max element at root
		int x = A[--size]; // get last element and decrease size
		int hole = 0;
		while((2 * hole + 1) < size){ // while hole has at least one child
			int largerChild = 2 * hole + 1; // default: left child index
			int rightChild = 2 * hole + 2;// right child index
			// check if right child exists and is larger than left child
			if(rightChild < size && A[rightChild] > A[largerChild]){
				largerChild = rightChild;
			}
			// if x is larger than or equal to the larger child, we're done
			if(x >= A[largerChild]){
				break;
			}
			// let the larger child up
			A[hole] = A[largerChild]; // move larger child up to hole
			hole = largerChild; // move hole down to larger child's index
		}
		A[hole] = x; // place x in the correct position
		return max;
	}
	
	public static void heapSort(int A[]) {
		/*YOUR CODE HERE*/
		MaxHeap heap = new MaxHeap(A);
		int originalLength = heap.size; // store original length
		heap.size = 0; // reset size to 0 for insertion
		for(int x : A){
			heap.insert(x); // insert all elements into the heap
		}
		for(int i = originalLength - 1; i >= 0; i--){
			A[i] = heap.deleteMax(); //	new extract max and place it in sorted position
		}
	}
	
	public static void main(String[] args) {
		
		/*YOUR CODE HERE, to test the time efficiency of heapSort method.*/
		int arraySize = 100000;
		int maxVal = 999;

		// randomly generate an array of integers
		int[] A = new int[arraySize];
		Random rand = new Random();
		for (int i = 0; i < arraySize; i++) {
			A[i] = rand.nextInt(maxVal + 1);
		}

		// test heapSort
		long startTime = System.currentTimeMillis();
		heapSort(A);
		long endTime = System.currentTimeMillis();

		// output the time taken
		long elapsedTime = endTime - startTime;
		System.out.println(arraySize);
		System.out.println(elapsedTime);

		// verify the array is sorted
		boolean isSorted = true;
		for (int i = 0; i < A.length - 1; i++) {
			if (A[i] > A[i+1]) {
				isSorted = false;
				break;
			}
		}
		System.out.println(isSorted);
	}

}