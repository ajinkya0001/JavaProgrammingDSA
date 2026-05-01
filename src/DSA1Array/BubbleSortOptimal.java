package DSA1Array;

public class BubbleSortOptimal {
	
	
	public static void bubbleSort(int arr[], int n) {
	
		for(int i = 0; i<=n-1 ; i++) {
			boolean didSwap = false;
			for(int j = 0; j<=n-2; j++) {
				if(arr[j] > arr[j+1]) {
					int temp = arr[j];
					arr[j] = arr[j+1];
					arr[j+1] = temp;                          // TC BEST : O(N) SC : O(1)
					didSwap = true;
				}
			}
			if(!didSwap){
				break;
			}
		}
		System.out.print("After Sorting : ");
		for(int i =0; i<=n-1; i++) {
			System.out.print(arr[i] + " ");
		}
	}
	
	public static void main(String[] args) {
		int arr[] ={12, 5, 23, 6, 89, 81};
		
		int n = arr.length;
		System.out.print("Before Sorting : ");
		for(int i =0; i<=n-1; i++) {
			System.out.print(arr[i] + " ");
		}
		
		System.out.println();
		
		bubbleSort(arr, n);
	}

}
