package DSA1Array;

import java.util.*;

public class SortMerge {

	public static void merge(int[] arr, int start, int mid, int end) {
		
		// Empty Data Structure
		
		List<Integer> temp = new ArrayList<>();
		int left = start;
		int right = mid+1;
		
		while(left<=mid && right<=end) {
			if(arr[left] <= arr[right]) {
				temp.add(arr[left]);
				left++;
			}else {
				temp.add(arr[right]);
				right++;
			}
		}
		
		// remaining left 
		while(left<=mid) {
			temp.add(arr[left]);
			left++;
		}
		
		while(right<=end) {
			temp.add(arr[right]);
			right++;
		}
//		
//		int index = 0;
//		for(int n : temp) {
//			arr[index++] = n;
//		}
		
		for(int i= start; i<=end; i++) {
			arr[i] = temp.get(i - start);
		}
		
		
	}
	
	public static void mergeSort(int arr[], int start, int end) {
		if(start>= end) {
			return;
		}
		
		int mid  = (start + end) / 2;
		
		mergeSort(arr, start, mid);
		
		mergeSort(arr, mid+1, end);
		
		merge(arr, start, mid, end);
	}
	
	public static void main(String[] args) {
		int arr[] = {3,1,2,4,3,6,2,1};
		
		mergeSort(arr, 0, arr.length-1);
		
		
		System.out.println("After Sorting : ");
		for(int i : arr) {
			System.out.print(i + " ");
		}
		
	}
	
}
