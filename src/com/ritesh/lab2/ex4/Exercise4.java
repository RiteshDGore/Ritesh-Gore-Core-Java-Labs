package com.ritesh.lab2.ex4;

import java.util.HashSet;
import java.util.Set;
import java.util.Arrays;

public class Exercise4 {
	public static int[] modifyArray(int[] arr) {

	    Set<Integer> set = new HashSet<>();

	    for (int num : arr) {
	        set.add(num);
	    }

	    int[] result = new int[set.size()];

	    int index = 0;
	    for (int num : set) {
	        result[index++] = num;
	    }

	    Arrays.sort(result);

	    for (int i = 0; i < result.length / 2; i++) {
	        int temp = result[i];
	        result[i] = result[result.length - 1 - i];
	        result[result.length - 1 - i] = temp;
	    }

	    return result;
	}
	
	public static void main(String[] args) {
		int arr[] = {7, 3, 5, 7, 2, 3};
		int result[] = modifyArray(arr);
		System.out.println(Arrays.toString(result));
	}
}
