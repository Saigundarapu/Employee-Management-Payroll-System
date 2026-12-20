
package com.corejava.employeepayroll.manager;

import com.corejava.employeepayroll.model.Department;
import com.corejava.employeepayroll.model.Employee;

import java.util.HashMap;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class DepartmentManager {

    private Map<Integer, Department> departmentMap = new HashMap<>();

    private Map<String, List<Employee>> departmentEmployees = new HashMap<>();

    // Add Department
    public void addDepartment(Department department) {

        int departmentId = department.getDepartmentId();

        if (departmentMap.containsKey(departmentId)) {
            System.out.println("Department ID already exists!");
            return;
        }

        departmentMap.put(departmentId, department);

        departmentEmployees.put(
                department.getDepartmentName(), new ArrayList<>());

        System.out.println("Department added successfully!");
    }

    // View All Departments
    public void viewAllDepartments() {

        if (departmentMap.isEmpty()) {
            System.out.println("No departments available!");
            return;
        }

        for (Department department : departmentMap.values()) {
            System.out.println(department);
        }
    }

    // Search Department
    public Department searchDepartment(int departmentId) {

        return departmentMap.get(departmentId);
    }

    // Update Department
    public boolean updateDepartment(int departmentId,
                                    String departmentName,
                                    String departmentHead,
                                    String location) {

        Department department = departmentMap.get(departmentId);

        if (department == null) {
            return false;
        }

        departmentEmployees.remove(department.getDepartmentName());

        department.setDepartmentName(departmentName);
        department.setDepartmentHead(departmentHead);
        department.setLocation(location);

        departmentEmployees.put(departmentName, new ArrayList<>());

        return true;
    }

    // Remove Department
    public boolean removeDepartment(int departmentId) {

        Department department = departmentMap.get(departmentId);

        if (department == null) {
            return false;
        }

        if (!department.getEmployees().isEmpty()) {
            System.out.println("Cannot remove department with employees!");
            return false;
        }

        departmentMap.remove(departmentId);
        departmentEmployees.remove(department.getDepartmentName());

        return true;
    }

    // Assign Employee
    public boolean assignEmployee(Employee employee, int departmentId) {

        Department department = departmentMap.get(departmentId);

        if (department == null) {
            return false;
        }

        department.addEmployee(employee);

        departmentEmployees
                .computeIfAbsent(department.getDepartmentName(),
                        key -> new ArrayList<>())
                .add(employee);

        employee.setDepartment(department.getDepartmentName());

        return true;
    }

    // Display Department Members
    public void displayDepartmentMembers(int departmentId) {

        Department department = departmentMap.get(departmentId);

        if (department == null) {
            System.out.println("Department not found!");
            return;
        }

        for (Employee employee : department.getEmployees()) {
            System.out.println(employee);
        }
    }

    // Get Employees By Department
    public List<Employee> getEmployeesByDepartment(String departmentName) {

        return new ArrayList<>(
                departmentEmployees.getOrDefault(
                        departmentName, new ArrayList<>()));
    }

    // Get All Departments
    public Map<Integer, Department> getAllDepartments() {

        return new HashMap<>(departmentMap);
    }
}
