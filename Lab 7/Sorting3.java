package Lab_7;

import java.util.*;

public class Sorting3 { //class Sorting3 contains three sorting methods: insertionSort, mergeSort, and quickSort
	public static void insertionSort(int[] A) {
		insertionSort(A, 0, A.length - 1);
	}
	
	private static void insertionSort(int[] A, int left, int right) {
		for(int p=left + 1; p<=right; p++) {// pick the element from left+1 to right
			int key = A[p];
			int i = p-1;
			while(i>=left && A[i]>key) {// compare the key with the elements before it
				A[i+1] = A[i];// shift the element to the right
				i--;// move to the next element
			}
			A[i+1] = key;// insert the key to the correct position
		}
	}
	
	public static void mergeSort(int[] A) {// merge sort method
		mergeSort(A, 0, A.length-1);
	}
	
	private static void mergeSort(int[] A, int left, int right) {
		if(left >= right)
			return;
		int center = (left + right) / 2;
		mergeSort(A, left, center);
		mergeSort(A, center + 1, right);// recursive merge sort
		merge(A, left, center, right);// merge the two sorted arrays
	}
	
	private static void merge(int[] A, int left, int center, int right) {
		int i1 = left, i2 = center + 1, i = 0;// pointers for the two arrays and the merged array
		int B[] = new int[right - left + 1];
		while(i1<=center && i2 <= right)
			if(A[i1] < A[i2])// compare the elements from the two arrays
				B[i++] = A[i1++];
			else// if the element in the second array is smaller
				B[i++] = A[i2++];
		while(i1<=center)
			B[i++] = A[i1++];// copy the remaining elements from the first array
		while(i2<=right)
			B[i++] = A[i2++];
		for(i=0; i<B.length; i++)// copy the merged array back to the original array
			A[left + i] = B[i];
	}	
	
	public static void quickSort(int[] A) {
		quickSort(A, 0, A.length-1);// call the quickSort method with the full array
	}	

	private static void quickSort(int[] A, int left, int right) {
		if(left>=right-10) {
			insertionSort(A,left,right);
			return;
		}// use insertion sort for small subarrays
		int q=partition(A,left,right);
		quickSort(A,left,q-1);// recursively sort the left subarray
		quickSort(A,q+1,right);
	}
	
	private static int partition(int[] A, int left, int right) {
		/*YOUR CODE HERE*/
		median3(A,left,right);//median3 repositions the left,center
		
		int i=left+1;
		int j=right-2;
		int pivot=A[right-1];//get the pivot
		
		while(true) {
			while(A[i]<pivot) {
				i++;
			}//if the element is smaller than pivot, do not change
			while(A[j]>pivot) {
				j--;
			}
			
			if(i<j) {
				int temp=A[i];
				A[i]=A[j];// swap A[i] and A[j]
				A[j]=temp;// increment i and decrement j
				i++;
				j--;
			}else {
				break;//if i bigger than or equal to j, jump out of the loop
			}
		}
		int temp=A[i];
		A[i]=A[right-1];
		A[right-1]=temp;
		
		return i;
	}
	
	private static void median3(int[] A, int left, int right) {
		/*YOUR CODE HERE*/
		int center=(left+right)/2;
		if (A[left] > A[center]) {
            int temp=A[center];// swap A[left] and A[center]
            A[center]=A[left];// swap A[left] and A[center]
            A[left]=temp;
        }//compare left element and center element
        if (A[left] > A[right]) {
        	int temp=A[right];
            A[right]=A[left];
            A[left]=temp;
        }
        if (A[center] > A[right]) {
        	int temp=A[center];
            A[center]=A[right];
            A[right]=temp;
        }//compare the left, center, right element,and order them increasingly
        
        int temp=A[center];
        A[center]=A[right-1];
        A[right-1]=temp;//put the median in the right-1 index
	}
	public static void main(String[] args) {
		/*YOUR CODE HERE, to test the time efficiency of the three sorting methods.	*/
		Random random=new Random();
		int[] A1=random.ints(100000,0,1000).toArray();//Generate an array A1 consisting of 105 random integers which are in range [0, 999]
		
		int[] A2=A1;//Generate another array A2 which is identical to A1
		int[] A3=A1;//Generate another array A3 which is identical to A1
		
		//Sort A1 using insertionSort and A2 using mergeSort
		long startTime1=System.currentTimeMillis();
		insertionSort(A1);
		long endTime1=System.currentTimeMillis();
		long insertionSortTime=endTime1-startTime1;
		
		long startTime2=System.currentTimeMillis();
		mergeSort(A2);
		long endTime2=System.currentTimeMillis();
		long mergeSortTime=endTime2-startTime2;
		
		//Sort A3 using quickSort
		long startTime3=System.currentTimeMillis();
		quickSort(A3);
		long endTime3=System.currentTimeMillis();
		long quickSortTime=endTime3-startTime3;
		
		
		System.out.println("Insertion sort cost "+insertionSortTime+" milliseconds");
		System.out.println("Merge sort cost "+mergeSortTime+" milliseconds");
		System.out.println("Merge sort cost "+quickSortTime+" milliseconds");
	      
	}

}