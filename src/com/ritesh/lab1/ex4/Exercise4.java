package com.ritesh.lab1.ex4;

import java.util.Scanner;

public class Exercise4 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number: ");
		int n = sc.nextInt();
		
		
		for(int i=2;i<=n;i++) {
			boolean flag = true;
			for(int j=2;j*j<=i;j++) {
				if(i%j ==0) {
					flag = false;
					break;
				}
			}
			if(flag) System.out.println(i);
		}
		sc.close();
		
	}
}
