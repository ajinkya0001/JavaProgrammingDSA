package DSA1Array;

public class Bubble {
	
	public static void bubbelSort(int arr[], int n) {
		
		for(int i = 0; i<=n-1; i++) {
			boolean didSwap = false;
			for(int j=0; j<=n-2; j++) {
				if(arr[j]>arr[j+1]) {
					int temp = arr[j];
					arr[j] = arr[j+1];
					arr[j+1] = temp;
					didSwap = true;
				}
			}
			if(didSwap==false) {
				break;
			}
		}
		
		
		for(int i = 0; i<=n-1; i++) {
			System.out.print(arr[i] + " ");
		}
		
	}
	
	public static void main(String[] args) {
		int arr[] = {23, 21, 12, 2, 89, 98};
		int n = arr.length;
		
		System.out.println("Before Sorting : ");
		for(int i = 0; i<=n-1; i++) {
			System.out.print(arr[i] + " ");
		}
		
		System.out.println();
		
		System.out.println("After Sorting : ");
		
		bubbelSort(arr, n);
		
		
		
	}

}
