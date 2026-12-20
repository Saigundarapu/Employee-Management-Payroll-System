
package com.corejava.employeepayroll.main;

import com.corejava.employeepayroll.manager.EmployeeManager;
import com.corejava.employeepayroll.manager.DepartmentManager;
import com.corejava.employeepayroll.manager.PayrollManager;

import com.corejava.employeepayroll.model.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class EmployeeManagementApplication {

    private static final Scanner scanner = new Scanner(System.in);

    private static final EmployeeManager employeeManager =
            new EmployeeManager();

    private static final DepartmentManager departmentManager =
            new DepartmentManager();

    private static final PayrollManager payrollManager =
            new PayrollManager();

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n===== EMPLOYEE MANAGEMENT & PAYROLL SYSTEM =====");
            System.out.println("1. Add Employee");
            System.out.println("2. View All Employees");
            System.out.println("3. Search Employee");
            System.out.println("4. Remove Employee");
            System.out.println("5. Add Department");
            System.out.println("6. View Departments");
            System.out.println("7. Generate Payroll");
            System.out.println("8. View Payroll History");
            System.out.println("9. Add Employee to Payroll Queue");
            System.out.println("10. Process Next Payroll");
            System.out.println("11. Process Payroll Using Multithreading");
            System.out.println("12. View Payroll Results");
            System.out.println("0. Exit");

            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();

            switch (choice) {

                case 1:
                    addEmployee();
                    break;

                case 2:
                    employeeManager.viewAllEmployees();
                    break;

                case 3:
                    searchEmployee();
                    break;

                case 4:
                    removeEmployee();
                    break;

                case 5:
                    addDepartment();
                    break;

                case 6:
                    departmentManager.viewAllDepartments();
                    break;

                case 7:
                    generatePayroll();
                    break;

                case 8:
                    payrollManager.viewPayrollHistory();
                    break;

                case 9:
                    addEmployeeToQueue();
                    break;

                case 10:
                    payrollManager.processNextEmployee();
                    break;

                case 11:
                    payrollManager.processPayrollInParallel(
                            employeeManager.getAllEmployees());
                    break;

                case 12:
                    payrollManager.viewPayrollResults();
                    break;

                case 0:
                    payrollManager.shutdown();
                    System.out.println("Application closed!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 0);

        scanner.close();
    }

    private static void addEmployee() {

        System.out.print("Enter Employee ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Enter Employee Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter Age: ");
        int age = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Enter Email: ");
        String email = scanner.nextLine();

        System.out.print("Enter Contact Number: ");
        String contact = scanner.nextLine();

        System.out.print("Enter Department: ");
        String department = scanner.nextLine();

        System.out.print("Enter Designation: ");
        String designation = scanner.nextLine();

        System.out.print("Choose Employee Type (1.Permanent 2.Contract 3.Intern): ");
        int type = scanner.nextInt();

        Employee employee;

        if (type == 1) {

            System.out.print("Enter Basic Salary: ");
            double basic = scanner.nextDouble();

            System.out.print("Enter HRA: ");
            double hra = scanner.nextDouble();

            System.out.print("Enter DA: ");
            double da = scanner.nextDouble();

            System.out.print("Enter Allowances: ");
            double allowance = scanner.nextDouble();

            System.out.print("Enter Deductions: ");
            double deduction = scanner.nextDouble();

            employee = new PermanentEmployee(
                    id, name, age, email, contact,
                    department, designation, LocalDate.now(),
                    basic, hra, da, allowance, deduction
            );

        } else if (type == 2) {

            System.out.print("Enter Hourly Rate: ");
            double rate = scanner.nextDouble();

            System.out.print("Enter Hours Worked: ");
            int hours = scanner.nextInt();

            employee = new ContractEmployee(
                    id, name, age, email, contact,
                    department, designation, LocalDate.now(),
                    rate, hours
            );

        } else if (type == 3) {

            System.out.print("Enter Stipend: ");
            double stipend = scanner.nextDouble();

            System.out.print("Enter Allowance: ");
            double allowance = scanner.nextDouble();

            employee = new Intern(
                    id, name, age, email, contact,
                    department, designation, LocalDate.now(),
                    stipend, allowance
            );

        } else {
            System.out.println("Invalid employee type!");
            return;
        }

        employeeManager.addEmployee(employee);
    }

    private static void searchEmployee() {

        System.out.print("Enter Employee ID: ");
        int id = scanner.nextInt();

        Employee employee = employeeManager.searchEmployeeById(id);

        if (employee != null) {
            System.out.println(employee);
        } else {
            System.out.println("Employee not found!");
        }
    }

    private static void removeEmployee() {

        System.out.print("Enter Employee ID: ");
        int id = scanner.nextInt();

        if (employeeManager.removeEmployee(id)) {
            System.out.println("Employee removed successfully!");
        } else {
            System.out.println("Employee not found!");
        }
    }

    private static void addDepartment() {

        System.out.print("Enter Department ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Enter Department Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter Department Head: ");
        String head = scanner.nextLine();

        System.out.print("Enter Department Location: ");
        String location = scanner.nextLine();

        departmentManager.addDepartment(
                new Department(id, name, head, location)
        );
    }

    private static void generatePayroll() {

        System.out.print("Enter Employee ID: ");
        int id = scanner.nextInt();

        Employee employee = employeeManager.getEmployeeById(id);

        if (employee == null) {
            System.out.println("Employee not found!");
            return;
        }

        System.out.print("Enter Additional Allowances: ");
        double allowances = scanner.nextDouble();

        System.out.print("Enter Deductions: ");
        double deductions = scanner.nextDouble();

        System.out.println(
                payrollManager.generatePayroll(
                        employee, allowances, deductions)
        );
    }

    private static void addEmployeeToQueue() {

        System.out.print("Enter Employee ID: ");
        int id = scanner.nextInt();

        Employee employee = employeeManager.getEmployeeById(id);

        if (employee != null) {
            payrollManager.addToPayrollQueue(employee);
        } else {
            System.out.println("Employee not found!");
        }
    }
}
