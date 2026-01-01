
public class QuickSelection{


	public int findKthLargest(int[] nums, int k){
		int n = nums.length; // length of the array

		int targetIndex = n - k; // index of the kth largest element

		return quickSelect(nums, 0, n - 1, targetIndex); // call quickSelect
	}

	private int quickSelect(int[] nums, int left, int right, int targetIndex){

		if (right -left < 3) { // use insertion sort for small subarrays
			manualSort(nums, left, right);
			return nums[targetIndex]; // return the target element
		}

		int pivot = median3(nums, left, right); // get pivot using median-of-three

		int i = left; // initialize pointers
		int j = right - 1; // initialize pointers

		while(true){ // partitioning loop

			while(nums[++i] < pivot); // move i right while element < pivot
			while(nums[--j] > pivot); // move j left while element > pivot

			if(i < j){ // if pointers haven't crossed
				swap(nums, i, j);
			} else {
				break; // pointers crossed, exit loop
			}
		}

		swap(nums, i, right - 1); // place pivot in its correct position

		if(i < targetIndex){ // decide which side to recurse on
			return quickSelect(nums, i + 1, right, targetIndex);
		}
		else if(i > targetIndex){ // decide which side to recurse on
			return quickSelect(nums, left, i - 1, targetIndex);
		}
		else { // found the target element
			return nums[i];
		}
	}

	private int median3(int[] nums, int left, int right){
		int center = (left + right) / 2;

		if(nums[left] > nums[center]){ // order left and center
			swap(nums, left, center);
		}

		if (nums[left] > nums[right]){ // order left and right
			swap(nums, left, right);
		}

		if(nums[center] > nums[right]){ // order center and right
			swap(nums, center, right);
		}

		swap(nums, center, right - 1); // place median at right - 1

		return nums[right - 1]; // return pivot
	}

	private void swap(int[] nums, int i, int j){ // swap helper method
		int temp = nums[i];
		nums[i] = nums[j];
		nums[j] = temp;
	}

	private void manualSort(int[] nums ,int left, int right){
		if(left >= right){
			return; // single element or invalid range
		}
		if(nums[left] > nums[right]){
			swap(nums, left, right); // swap if out of order
		}
	}

//	private void insertionSort(int[] nums, int left, int right){
//		// insertion sort for small subarrays
//		for(int p = left + 1; p <= right; p++){
//			int temp = nums[p]; // store current element
//			int j = p - 1;// initialize j
//			while(j >= 0 && nums[j] > temp){ // shift elements to the right
//				nums[j + 1] = nums[j]; // shift element
//				j--; // decrement j
//			}
//			nums[j + 1] = temp; // place temp in its correct position
//		}
//	}

	public static void main(String[] args){
		QuickSelection qs = new QuickSelection();

		// Case 1: standard case
		int[] arr1 = {12, 5, 18, 2, 9, 10, 3, 15, 20, 1, 7, 6, 11};
		int k1 = 5;
		System.out.println("Test 1: " + qs.findKthLargest(arr1, k1)); // 11

		// Case 2: contains duplicates
		int[] arr2 = {3, 2, 3, 1, 2, 4, 5, 5, 6};
		int k2 = 4;
		System.out.println("Test 2: " + qs.findKthLargest(arr2, k2)); // 4

		// Case 3: elements < 10, test insertion sort
		int[] arr3 = {2, 1};
		int k3 = 1;
		System.out.println("Test 3: " + qs.findKthLargest(arr3, k3)); // 2

		// Case 4: single element
		int[] arr4 = {1};
		int k4 = 1;
		System.out.println("Test 4: " + qs.findKthLargest(arr4, k4)); // 1
	}
}
