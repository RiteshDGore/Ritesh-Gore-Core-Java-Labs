package com.ritesh.lab1.ex7;

public class Exercise7 {
	public static boolean isIncreasing(int num) {
		int digit = num % 10;
		num = num/10;
		
		while(num > 0) {
			int currDigit = num % 10;
			if(currDigit > digit) return false;
			digit = currDigit;
			num = num/10;
		}
		
		return true;
	}
	public static void main(String[] args) {
		System.out.println(isIncreasing(12645));
	}
}
