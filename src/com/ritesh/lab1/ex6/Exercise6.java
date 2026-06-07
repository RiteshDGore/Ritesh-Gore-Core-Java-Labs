package com.ritesh.lab1.ex6;

public class Exercise6 {
	public static int calculateDiff (int n) {
		int sumOfSquares = 0;
		int sumSquare = 0;
		for(int i=1;i<=n;i++) {
			sumOfSquares += i*i;
			sumSquare += i;
		}
		
		return sumOfSquares - sumSquare*sumSquare;
	}
	public static void main(String[] args) {
		System.out.println(calculateDiff(3));
	}
}