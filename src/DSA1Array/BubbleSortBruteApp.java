package DSA1Array;

public class BubbleSortBruteApp {
	
	public static void main(String[] args) {
		int arr[] = {12, 5, 23, 6, 89, 81};
		
		for(int i = 0; i<=arr.length-1; i++) {
			for(int j=0; j<=arr.length-2; j++) {
				if(arr[j]>arr[j+1]) {
					// swap 
					arr[j] = arr[j] + arr[j+1];
					arr[j+1] = arr[j] - arr[j+1];
					arr[j] = arr[j] - arr[j+1];
				}
			}
		}
		
		System.out.println("After Sorting : ");
		for(int i=0; i<=arr.length-1; i++) {
			System.out.print(arr[i] + " " );	
		}
	}

}
//TC  : worst and avg = O(N^2)