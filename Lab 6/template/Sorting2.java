import java.util.*;

public class Sorting2 { /*Comparison of 2 sorting algorithms*/
	public static void insertionSort(int[] A) {
		for(int p = 1; p < A.length; p++){
			int key = A[p];// store the current value to be compared
			int i = p - 1;// init the index of the previous element
			while(i >= 0 && A[i] > key){
				A[i + 1] = A[i];// shift element to the right
				i--;// move to the previous index
			}
			A[i + 1] = key;// insert the current value at the correct position
		}
	}

	//first
	public static void mergeSort(int[] A) {
		mergeSort(A, 0, A.length-1);
	}
	
	private static void mergeSort(int[] A, int left, int right) {
		if(left >= right){// base case
			return;
		}
		int center = (left + right) / 2;
		mergeSort(A, left, center);// sort left half
		mergeSort(A, center + 1, right);// sort right half
		merge(A, left, center, right);// merge two halves
	}
	
	private static void merge(int[] A, int left, int center, int right) {
		int[] B = new int[right - left + 1];// temporary array
		int i1 = left; // init left subarray index
		int i2 = center + 1; // init right subarray index
		int i = 0; // init temp for next index
		while(i1 <= center && i2 <= right){
			if(A[i1] <= A[i2]){
				B[i++] = A[i1++];
			} else {
				B[i++] = A[i2++];
			}// 1.B[i] = A[i1] or A[i2]; 2.B[] i++; 3.A[] i1++ or i2++
		}
		while(i1 <= center){
			B[i++] = A[i1++];
		}// copy remaining elements of left subarray
		while(i2 <= right){
			B[i++] = A[i2++];
		}// copy remaining elements of right subarray
		for(int j = 0; j < B.length; j++){ // copy back to A
			A[left + j] = B[j];
		}
	}
	
	public static void main(String[] args) {
		int[] A1 = new int[100000];
		Random random = new Random();
		for(int i = 0; i < A1.length; i++) {
			A1[i] = random.nextInt(1000);
		}
		int[] A2 = A1.clone();
		long a11 = System.currentTimeMillis();
		insertionSort(A1);
		long a12 = System.currentTimeMillis();
		long a21 = System.currentTimeMillis();
		mergeSort(A2);
		long a22 = System.currentTimeMillis();
		System.out.println(a12-a11);
		System.out.println(a22-a21);

	}

}