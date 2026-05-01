package DSA1Array;

public class Insertion {

	public static int[] insertionSort(int arr[]) {
		int n = arr.length;
		
		for(int i = 1; i<=n-1; i++) {
			int key = arr[i];
			int j = i-1;
			while(j>=0 && arr[j]>key) {
				arr[j+1] = arr[j];
				j--;
			}
			
			arr[j+1] = key;
		}
		
		return arr;
	}
	
	public static void main(String[] args) {
		int arr[] = {12, 4, 11, 9, 2, 14};
		
		arr = insertionSort(arr);
		
		System.out.println("After Sorting  : ");
		for(int i : arr) {
			System.out.print(i + " ");
		}
	}
	
}


//  TC  : worst and avg = O(N^2) TC BEST : O(N)


