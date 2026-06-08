package com.cg.eis.service;

import com.cg.eis.bean.Employee;

public interface EmployeeService {

//	Lab4
//    String findInsuranceScheme(Employee emp);
//    void displayEmployee(Employee emp);
	
	
//  lab7	
	void addEmployee(Employee employee);

    String findInsuranceScheme(double salary,
                               String designation);

    void displayEmployeesByScheme(String scheme);

    void deleteEmployee(int id);

    void displayAllEmployees();
}