package com.ritesh.lab2.ex1;

public class Exercise1 {
	public static int getSecondLargest(int arr[]) {
		int largest = Integer.MIN_VALUE;
		int sLargest = Integer.MIN_VALUE;
		for(int i=1;i<arr.length;i++) {
			if(arr[i] > largest) {
				sLargest = largest;
				largest = arr[i];
			}
			else if(arr[i]>sLargest && arr[i] != largest) {
				sLargest = arr[i];
			}
		}
		return sLargest;
	}
	public static void main(String[] args) {
		int arr [] = {10,10,10,5,2};
		System.out.println("Second largest element is " + getSecondLargest(arr));
	}
}
