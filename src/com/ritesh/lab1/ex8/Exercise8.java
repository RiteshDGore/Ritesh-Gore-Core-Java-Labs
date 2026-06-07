package com.ritesh.lab1.ex8;

public class Exercise8 {
	public static boolean isPowerOf2(int num) {
		if(num % 2 != 0) return false;
		
		while(num>1) {
			num = num/2;
			if(num == 2) return true;
			if(num % 2 != 0) return false;
		}
		
		return true;
	}
	public static void main(String[] args) {
		System.out.println(isPowerOf2(100));
	}
}
