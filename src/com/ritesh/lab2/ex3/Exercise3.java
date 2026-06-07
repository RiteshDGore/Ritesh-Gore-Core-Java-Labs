package com.ritesh.lab2.ex3;

import java.util.Arrays;

public class Exercise3 {
	public static int[] reverseAndSort(int arr[]) {
		for(int i=0;i<arr.length;i++) {
			int num = arr[i];
			arr[i] = 0;
			while(num>0) {
				int digit = num%10;
				arr[i] = arr[i] * 10 + digit;
				num = num/10;
			}
		}
		Arrays.sort(arr);
		return arr;
	}
	public static void main(String[] args) {
		int []arr = {123,439,458};
		int []result = reverseAndSort(arr);
		System.out.println(Arrays.toString(result));
	}
}
