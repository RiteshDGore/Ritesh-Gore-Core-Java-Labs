package com.ritesh.lab1.ex3;

public class Exercise3 {
	
//iterative approach
//	public static void main(String args[]) {
//		int n = 5;
//		int last = 1;
//		int secondLast = 1;
//		int fibonacci = 0;
//		
//		
//		for(int i = 3;i<=n;i++) {
//			fibonacci = last + secondLast;
//			secondLast = last;
//			last = fibonacci;
//		}
//		
//		System.out.println(n + "th " + "finbonacci sequence is "+ fibonacci);
//		
//	}
	
//	recursive approach
	public static int fibonacci(int n) {
	    if (n == 1 || n == 2) {
	        return 1;  
	    }
	    return fibonacci(n - 1) + fibonacci(n - 2);  
	}
	public static void main(String args[]) {
	    int n = 5;
	    int result = fibonacci(n);
	    System.out.println(n  + "th fibonacci number is " + result);
	}
}
