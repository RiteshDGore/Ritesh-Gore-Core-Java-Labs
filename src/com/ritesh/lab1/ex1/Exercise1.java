package com.ritesh.lab1.ex1;

import java.util.Scanner;

public class Exercise1 {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the number: ");
		int num = sc.nextInt();
		int digit;
		int someOfCube = 0;

		while(num>0) {
			digit = num % 10;
			num = num/10;
			someOfCube += digit * digit * digit;
		}
		System.out.println("Some of cube of digits of number is " + someOfCube);
	}
}
