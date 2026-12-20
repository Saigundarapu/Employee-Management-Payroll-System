
package com.corejava.employeepayroll.model;

import java.time.LocalDate;

public class Intern extends Employee {

    private double stipend;
    private double allowance;

    public Intern(int employeeId, String name, int age,
                  String email, String contactNumber,
                  String department, String designation,
                  LocalDate joiningDate,
                  double stipend, double allowance) {

        super(employeeId, name, age, email, contactNumber,
                department, designation, joiningDate, "INTERN");

        this.stipend = stipend;
        this.allowance = allowance;
    }

    @Override
    public double calculateSalary() {
        return stipend + allowance;
    }

    public double getStipend() {
        return stipend;
    }

    public double getAllowance() {
        return allowance;
    }

    public void setStipend(double stipend) {
        this.stipend = stipend;
    }

    public void setAllowance(double allowance) {
        this.allowance = allowance;
    }
}
