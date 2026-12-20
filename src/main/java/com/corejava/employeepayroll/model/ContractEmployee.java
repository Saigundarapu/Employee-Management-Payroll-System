
package com.corejava.employeepayroll.model;

import java.time.LocalDate;

public class ContractEmployee extends Employee {

    private double hourlyRate;
    private int hoursWorked;

    public ContractEmployee(int employeeId, String name, int age,
                            String email, String contactNumber,
                            String department, String designation,
                            LocalDate joiningDate,
                            double hourlyRate, int hoursWorked) {

        super(employeeId, name, age, email, contactNumber,
                department, designation, joiningDate, "CONTRACT");

        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    @Override
    public double calculateSalary() {
        return hourlyRate * hoursWorked;
    }

    public double getHourlyRate() {
        return hourlyRate;
    }

    public int getHoursWorked() {
        return hoursWorked;
    }

    public void setHourlyRate(double hourlyRate) {
        this.hourlyRate = hourlyRate;
    }

    public void setHoursWorked(int hoursWorked) {
        this.hoursWorked = hoursWorked;
    }
}
