package com.ritesh.lab1.ex2;

import java.util.Scanner;

public class Exercise2 {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter you choice(red,yellow,green)...");
		String choice = sc.next();
		switch (choice.toLowerCase()) {
		case "green": {
			System.out.println("Go");
			break;
		}
		case "yellow": {
			System.out.println("ready");
			break;
		}
		case "red": {
			System.out.println("stop X");
			break;
		}
		default:
			System.out.println("Unexpected value: " + choice);
		}
	}
}
