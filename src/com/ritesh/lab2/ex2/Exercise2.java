package com.ritesh.lab2.ex2;

import java.util.Arrays;

public class Exercise2 {
	public static String[] sortStrings(String []arr) {
		Arrays.sort(arr);
		int mid = (arr.length + 1)/2;
		for(int i=0;i<arr.length;i++) {
			if(i<mid) {
				arr[i] = arr[i].toUpperCase();
			}
			else {
				arr[i] = arr[i].toLowerCase();
			}
		}
		return arr;
	}
	public static void main(String[] args) {
		String[] arr = {"Banana", "Apple", "Mango", "Orange", "Grapes"};
		String[] result = sortStrings(arr);

        System.out.println(Arrays.toString(result));
	}
}
