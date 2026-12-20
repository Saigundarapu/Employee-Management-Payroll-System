
package com.corejava.employeepayroll.model;

import java.time.LocalDateTime;

public class PayrollResult {

    private int employeeId;
    private String employeeName;
    private double netSalary;
    private String status;
    private String message;
    private LocalDateTime processingTime;

    public PayrollResult(int employeeId, String employeeName,
                         double netSalary, String status, String message) {

        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.netSalary = netSalary;
        this.status = status;
        this.message = message;
        this.processingTime = LocalDateTime.now();
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public double getNetSalary() {
        return netSalary;
    }

    public String getStatus() {
        return status;
    }

    public String getMessage() {
        return message;
    }

    public LocalDateTime getProcessingTime() {
        return processingTime;
    }

    @Override
    public String toString() {
        return "PayrollResult{" +
                "employeeId=" + employeeId +
                ", employeeName='" + employeeName + '\'' +
                ", netSalary=" + netSalary +
                ", status='" + status + '\'' +
                ", message='" + message + '\'' +
                ", processingTime=" + processingTime +
                '}';
    }
}
