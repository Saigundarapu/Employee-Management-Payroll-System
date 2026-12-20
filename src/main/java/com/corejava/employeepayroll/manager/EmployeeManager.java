
package com.corejava.employeepayroll.manager;

import com.corejava.employeepayroll.model.Employee;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class EmployeeManager {

    private List<Employee> employeeList = new ArrayList<>();

    private Map<Integer, Employee> employeeMap = new HashMap<>();

    // Add Employee
    public void addEmployee(Employee employee) {

        if (employeeMap.containsKey(employee.getEmployeeId())) {
            System.out.println("Employee ID already exists!");
            return;
        }

        employeeList.add(employee);

        employeeMap.put(employee.getEmployeeId(), employee);

        System.out.println("Employee added successfully!");
    }

    // View All Employees
    public void viewAllEmployees() {

        if (employeeList.isEmpty()) {
            System.out.println("No employees found!");
            return;
        }

        for (Employee employee : employeeList) {
            System.out.println(employee);
        }
    }

    // Search Employee By ID
    public Employee searchEmployeeById(int employeeId) {

        return employeeMap.get(employeeId);
    }

    // Search Employee By Name
    public void searchEmployeeByName(String name) {

        boolean found = false;

        for (Employee employee : employeeList) {

            if (employee.getName().equalsIgnoreCase(name)) {
                System.out.println(employee);
                found = true;
            }
        }

        if (!found) {
            System.out.println("Employee not found!");
        }
    }

    // Update Employee
    public boolean updateEmployee(int employeeId, String name,
                                  String email, String designation) {

        Employee employee = employeeMap.get(employeeId);

        if (employee == null) {
            return false;
        }

        employee.setName(name);
        employee.setEmail(email);
        employee.setDesignation(designation);

        return true;
    }

    // Remove Employee
    public boolean removeEmployee(int employeeId) {

        Employee employee = employeeMap.remove(employeeId);

        if (employee == null) {
            return false;
        }

        employeeList.remove(employee);

        return true;
    }

    // Activate / Deactivate Employee
    public boolean updateEmployeeStatus(int employeeId, boolean status) {

        Employee employee = employeeMap.get(employeeId);

        if (employee == null) {
            return false;
        }

        employee.setEmploymentStatus(status);

        return true;
    }

    // Get Employee By ID
    public Employee getEmployeeById(int employeeId) {

        return employeeMap.get(employeeId);
    }

    // Get All Employees
    public List<Employee> getAllEmployees() {

        return new ArrayList<>(employeeList);
    }

    // Get Employee Count
    public int getEmployeeCount() {

        return employeeList.size();
    }
}
