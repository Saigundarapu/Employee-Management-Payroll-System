
package com.corejava.employeepayroll.model;

import java.time.LocalDate;

public class PermanentEmployee extends Employee {

    private double basicSalary;
    private double hra;
    private double da;
    private double allowances;
    private double deductions;

    public PermanentEmployee(int employeeId, String name, int age,
                             String email, String contactNumber,
                             String department, String designation,
                             LocalDate joiningDate,
                             double basicSalary, double hra,
                             double da, double allowances,
                             double deductions) {

        super(employeeId, name, age, email, contactNumber,
                department, designation, joiningDate, "PERMANENT");

        this.basicSalary = basicSalary;
        this.hra = hra;
        this.da = da;
        this.allowances = allowances;
        this.deductions = deductions;
    }

    @Override
    public double calculateSalary() {
        return basicSalary + hra + da + allowances - deductions;
    }

    public double getBasicSalary() {
        return basicSalary;
    }

    public double getHra() {
        return hra;
    }

    public double getDa() {
        return da;
    }

    public double getAllowances() {
        return allowances;
    }

    public double getDeductions() {
        return deductions;
    }

    public void setBasicSalary(double basicSalary) {
        this.basicSalary = basicSalary;
    }

    public void setHra(double hra) {
        this.hra = hra;
    }

    public void setDa(double da) {
        this.da = da;
    }

    public void setAllowances(double allowances) {
        this.allowances = allowances;
    }

    public void setDeductions(double deductions) {
        this.deductions = deductions;
    }
}
