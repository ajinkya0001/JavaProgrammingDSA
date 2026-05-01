package ProgADVapproach;

public class RecursiveFibonacci {
	
	public static int fibonacciSeries(int n) {
		
		if(n<=1) {
			return n;
		}
		
		int last  = fibonacciSeries(n-1);
		int slast = fibonacciSeries(n-2);
		
		return last + slast;
		
	}
	
	
	public static void main(String[] args) {
		
		int  n = 4;
		System.out.println(fibonacciSeries(n));
		
	}

}
