package com.cg.eis.service;

import com.cg.eis.exception.EmployeeException;

public class EmployeeValidator {

	public static void validateSalary(double salary)
			throws EmployeeException {

		if (salary < 3000) {

			throw new EmployeeException(
					"Salary should not be less than 3000");
		}
	}
}