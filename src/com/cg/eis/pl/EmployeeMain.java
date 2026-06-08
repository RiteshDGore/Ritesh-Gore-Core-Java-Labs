package com.cg.eis.pl;

import java.util.Scanner;

import com.cg.eis.bean.Employee;
import com.cg.eis.service.EmployeeService;
import com.cg.eis.service.EmployeeServiceImpl;

//lab4
//public class EmployeeMain {
//
//    public static void main(String[] args) {
//
//        Scanner sc = new Scanner(System.in);
//
//        Employee emp = new Employee();
//
//        System.out.print("Enter Employee ID : ");
//        emp.setId(sc.nextInt());
//        sc.nextLine();
//
//        System.out.print("Enter Employee Name : ");
//        emp.setName(sc.nextLine());
//
//        System.out.print("Enter Salary : ");
//        emp.setSalary(sc.nextDouble());
//        sc.nextLine();
//
//        System.out.print("Enter Designation : ");
//        emp.setDesignation(sc.nextLine());
//
//        EmployeeService service = new EmployeeServiceImpl();
//
//        String scheme =
//                service.findInsuranceScheme(emp);
//
//        emp.setInsuranceScheme(scheme);
//
//        service.displayEmployee(emp);
//
//        sc.close();
//    }
//}



//lab7

import java.util.Scanner;

import com.cg.eis.bean.Employee;
import com.cg.eis.service.EmployeeService;
import com.cg.eis.service.EmployeeServiceImpl;

public class EmployeeMain {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        EmployeeService service =
                new EmployeeServiceImpl();

        while (true) {

            System.out.println("\n1.Add Employee");
            System.out.println("2.Display By Scheme");
            System.out.println("3.Delete Employee");
            System.out.println("4.Display All");
            System.out.println("5.Exit");

            System.out.print("Enter Choice: ");
            int choice = sc.nextInt();

            switch (choice) {

            case 1:

                System.out.print("Enter ID: ");
                int id = sc.nextInt();
                sc.nextLine();

                System.out.print("Enter Name: ");
                String name = sc.nextLine();

                System.out.print("Enter Salary: ");
                double salary = sc.nextDouble();
                sc.nextLine();

                System.out.print("Enter Designation: ");
                String designation = sc.nextLine();

                String scheme =
                        service.findInsuranceScheme(
                                salary,
                                designation);

                Employee emp =
                        new Employee(id,
                                     name,
                                     salary,
                                     designation,
                                     scheme);

                service.addEmployee(emp);

                System.out.println(
                        "Employee Added Successfully");
                break;

            case 2:

                sc.nextLine();

                System.out.print(
                        "Enter Insurance Scheme: ");

                String insurance =
                        sc.nextLine();

                service.displayEmployeesByScheme(
                        insurance);
                break;

            case 3:

                System.out.print(
                        "Enter Employee ID: ");

                int deleteId =
                        sc.nextInt();

                service.deleteEmployee(deleteId);
                break;

            case 4:

                service.displayAllEmployees();
                break;

            case 5:

                System.out.println("Exiting...");
                sc.close();
                System.exit(0);

            default:

                System.out.println(
                        "Invalid Choice");
            }
        }
    }
}