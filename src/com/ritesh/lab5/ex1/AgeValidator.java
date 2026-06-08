package com.ritesh.lab5.ex1;

public class AgeValidator {

	public static void validateAge(int age)
			throws InvalidAgeException {

		if (age <= 15) {
			throw new InvalidAgeException(
					"Age should be above 15");
		}
	}
}