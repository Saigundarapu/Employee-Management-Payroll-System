
package com.corejava.employeepayroll.model;

import java.time.LocalDate;

public class Payroll {

    private int payrollId;
    private int employeeId;
    private String employeeName;
    private String payBasis;
    private double allowances;
    private double deductions;
    private double grossSalary;
    private double netSalary;
    private String status;
    private LocalDate processingDate;

    public Payroll(int payrollId, int employeeId, String employeeName,
                   String payBasis, double allowances, double deductions,
                   double grossSalary, double netSalary) {

        this.payrollId = payrollId;
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.payBasis = payBasis;
        this.allowances = allowances;
        this.deductions = deductions;
        this.grossSalary = grossSalary;
        this.netSalary = netSalary;
        this.status = "PENDING";
        this.processingDate = LocalDate.now();
    }

    public int getPayrollId() {
        return payrollId;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public String getPayBasis() {
        return payBasis;
    }

    public double getAllowances() {
        return allowances;
    }

    public double getDeductions() {
        return deductions;
    }

    public double getGrossSalary() {
        return grossSalary;
    }

    public double getNetSalary() {
        return netSalary;
    }

    public String getStatus() {
        return status;
    }

    public LocalDate getProcessingDate() {
        return processingDate;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Payroll{" +
                "payrollId=" + payrollId +
                ", employeeId=" + employeeId +
                ", employeeName='" + employeeName + '\'' +
                ", grossSalary=" + grossSalary +
                ", netSalary=" + netSalary +
                ", status='" + status + '\'' +
                '}';
    }
}
