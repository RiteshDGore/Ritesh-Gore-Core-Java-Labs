package com.ritesh.lab5.ex2;

import java.util.Scanner;

public class Exercise2 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.print("Enter First Name: ");
		String firstName = sc.nextLine();

		System.out.print("Enter Last Name: ");
		String lastName = sc.nextLine();

		try {
			EmployeeValidator.validateName(firstName,lastName);
			System.out.println("Employee Name is Valid");
		} catch (NameException e) {
			System.out.println(e);
		}

		sc.close();
	}
}
