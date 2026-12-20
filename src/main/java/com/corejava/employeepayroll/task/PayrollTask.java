
package com.corejava.employeepayroll.task;

import com.corejava.employeepayroll.model.Employee;
import com.corejava.employeepayroll.model.PayrollResult;

import java.util.concurrent.Callable;

public class PayrollTask implements Callable<PayrollResult> {

    private Employee employee;

    public PayrollTask(Employee employee) {
        this.employee = employee;
    }

    @Override
    public PayrollResult call() throws Exception {

        System.out.println(
                Thread.currentThread().getName()
                        + " processing payroll for "
                        + employee.getName()
        );

        double salary = employee.calculateSalary();

        if (salary < 0) {
            throw new Exception("Invalid salary!");
        }

        return new PayrollResult(
                employee.getEmployeeId(),
                employee.getName(),
                salary,
                "COMPLETED",
                "Payroll processed successfully"
        );
    }
}
