package com.ritesh.lab3.ex6;

public class Exercise6 {
	public static void main(String[] args) {
		String str = "ANt";
		String lowerCasedStr = str.toLowerCase();
		for(int i =1;i<lowerCasedStr.length();i++) {
			if(lowerCasedStr.charAt(i)<lowerCasedStr.charAt(i-1)) {
				System.out.println("String is not positive!");
				return;
			}
		}
		System.out.println("String is positive.");
	}
}
