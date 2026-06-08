package com.ritesh.lab5.ex2;

public class EmployeeValidator {

	public static void validateName(String firstName,String lastName) throws NameException {

		if (firstName.trim().isEmpty()
				|| lastName.trim().isEmpty()) {

			throw new NameException(
					"First Name and Last Name cannot be blank");
		}
	}
}