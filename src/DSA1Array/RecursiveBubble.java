package DSA1Array;

public class RecursiveBubble {
	
	
	public static void  bubbleSort(int[] arr, int n) {
		if(n==1) {
			return;
		}
		
		boolean didSwap = false;
		
		for(int i =0; i<=n-2; i++) {
			if(arr[i]>arr[i+1]) {
				int temp = arr[i];
				arr[i] = arr[i+1];
				arr[i+1] = temp;
				didSwap = true;
			}
		}
		
		if(didSwap != true) {
			return;
		}
		
		bubbleSort(arr, n-1);
	}
	
	
	public static void main(String[] args) {
		int arr[] = {13, 46, 20,24,52,9};
		int n = arr.length;
		System.out.print("Before Sort : ");
		for(int i : arr) {
			System.out.print(i + " ");
		}
		
		System.out.println();
		
		bubbleSort(arr, n);

		System.out.print("After Sort : ");
		for(int i : arr) {
			System.out.print(i + " ");
		}
		
	}

}
