package com.ritesh.lab5.ex3;

import java.util.Scanner;

import com.cg.eis.exception.EmployeeException;
import com.cg.eis.service.EmployeeValidator;

public class Exercise3 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.print("Enter Salary: ");
		double salary = sc.nextDouble();

		try {

			EmployeeValidator.validateSalary(salary);

			System.out.println("Salary is Valid");

		}
		catch (EmployeeException e) {

			System.out.println(e);

		}

		sc.close();
	}
}