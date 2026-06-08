package com.cg.eis.service;

import com.cg.eis.bean.Employee;

import java.util.HashMap;
import java.util.Map;

//lab4
//public class EmployeeServiceImpl implements EmployeeService {
//
//    @Override
//    public String findInsuranceScheme(Employee emp) {
//
//        double salary = emp.getSalary();
//        String designation = emp.getDesignation();
//
//        if (salary > 50000 &&
//                designation.equalsIgnoreCase("Manager")) {
//
//            return "Scheme A";
//
//        } else if (salary > 20000 &&
//                salary < 50000 &&
//                designation.equalsIgnoreCase("Programmer")) {
//
//            return "Scheme B";
//
//        } else if (salary > 5000 &&
//                salary < 20000 &&
//                designation.equalsIgnoreCase("System Associate")) {
//
//            return "Scheme C";
//
//        } else {
//
//            return "No Scheme";
//        }
//    }
//
//    @Override
//    public void displayEmployee(Employee emp) {
//
//        System.out.println("\nEmployee Details");
//        System.out.println("----------------------");
//        System.out.println("ID : " + emp.getId());
//        System.out.println("Name : " + emp.getName());
//        System.out.println("Salary : " + emp.getSalary());
//        System.out.println("Designation : " + emp.getDesignation());
//        System.out.println("Insurance Scheme : "
//                + emp.getInsuranceScheme());
//    }
//}

//lab7
public class EmployeeServiceImpl implements EmployeeService {

    private HashMap<Integer, Employee> employeeMap =
            new HashMap<>();

    @Override
    public void addEmployee(Employee employee) {

        employeeMap.put(employee.getId(), employee);
    }

    @Override
    public String findInsuranceScheme(double salary,
                                      String designation) {

        if (salary > 5000 &&
            salary < 20000 &&
            designation.equalsIgnoreCase("System Associate")) {

            return "Scheme C";
        }

        else if (salary >= 20000 &&
                 salary < 40000 &&
                 designation.equalsIgnoreCase("Programmer")) {

            return "Scheme B";
        }

        else if (salary >= 40000 &&
                 designation.equalsIgnoreCase("Manager")) {

            return "Scheme A";
        }

        else if (salary < 5000 &&
                 designation.equalsIgnoreCase("Clerk")) {

            return "No Scheme";
        }

        return "No Scheme";
    }

    @Override
    public void displayEmployeesByScheme(String scheme) {

        boolean found = false;

        for (Employee emp : employeeMap.values()) {

            if (emp.getInsuranceScheme()
                    .equalsIgnoreCase(scheme)) {

                System.out.println(emp);
                found = true;
            }
        }

        if (!found) {
            System.out.println(
                    "No employee found for " + scheme);
        }
    }

    @Override
    public void deleteEmployee(int id) {

        Employee removed =
                employeeMap.remove(id);

        if (removed != null)
            System.out.println("Employee Deleted");
        else
            System.out.println("Employee Not Found");
    }

    @Override
    public void displayAllEmployees() {

        for (Map.Entry<Integer, Employee> entry
                : employeeMap.entrySet()) {

            System.out.println(entry.getValue());
        }
    }
}