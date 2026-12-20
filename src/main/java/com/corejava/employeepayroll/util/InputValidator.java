
package com.corejava.employeepayroll.util;

public class InputValidator {

    // Validate Employee Name
    public static boolean isValidName(String name) {
        return name != null && !name.trim().isEmpty();
    }

    // Validate Age
    public static boolean isValidAge(int age) {
        return age >= 18 && age <= 65;
    }

    // Validate Email
    public static boolean isValidEmail(String email) {

        return email != null &&
                email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");
    }

    // Validate Contact Number
    public static boolean isValidContactNumber(String contactNumber) {

        return contactNumber != null &&
                contactNumber.matches("[0-9]{10}");
    }

    // Validate Salary
    public static boolean isValidSalary(double salary) {
        return salary >= 0;
    }

    // Validate Employee ID
    public static boolean isValidEmployeeId(int employeeId) {
        return employeeId > 0;
    }

    // Validate Department Name
    public static boolean isValidDepartmentName(String departmentName) {

        return departmentName != null &&
                !departmentName.trim().isEmpty();
    }
}
