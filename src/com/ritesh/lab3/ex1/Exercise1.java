package com.ritesh.lab3.ex1;

import java.util.Scanner;
import java.util.StringTokenizer;

public class Exercise1 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter integers separted by space - ");
		String inputStr = sc.nextLine();
		
		StringTokenizer st = new StringTokenizer(inputStr);
		int sum = 0;
		
		System.out.println("Integers are: ");
		while(st.hasMoreTokens()) {
			String token = st.nextToken();
			System.out.println(Integer.parseInt(token));
			sum += Integer.parseInt(token);
		}
		
		System.out.println("sum "+sum);
	}
}
