package com.ritesh.lab5.ex1;

import java.util.Scanner;

public class Exercise1 {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.print("Enter Age: ");
		int age = sc.nextInt();

		try {

			AgeValidator.validateAge(age);

			System.out.println("Age is Valid");

		} catch (InvalidAgeException e) {

			System.out.println(e);

		}

		sc.close();
	}
}
