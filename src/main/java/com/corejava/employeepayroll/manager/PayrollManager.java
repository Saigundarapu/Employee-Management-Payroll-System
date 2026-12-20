
package com.corejava.employeepayroll.manager;

import com.corejava.employeepayroll.model.Employee;
import com.corejava.employeepayroll.model.Payroll;
import com.corejava.employeepayroll.model.PayrollResult;
import com.corejava.employeepayroll.task.PayrollTask;

import java.util.*;
import java.util.concurrent.*;

public class PayrollManager {

    private final List<Payroll> payrollHistory = new ArrayList<>();

    private final Map<Integer, Payroll> payrollMap = new HashMap<>();

    private final Queue<Employee> payrollQueue = new ArrayDeque<>();

    private final Map<Integer, PayrollResult> payrollResults =
            new ConcurrentHashMap<>();

    private final ExecutorService executorService =
            Executors.newFixedThreadPool(3);

    private int payrollIdCounter = 1000;

    // Generate payroll
    public synchronized Payroll generatePayroll(
            Employee employee,
            double allowances,
            double deductions) {

        if (allowances < 0 || deductions < 0) {
            throw new IllegalArgumentException(
                    "Allowances and deductions cannot be negative!");
        }

        double grossSalary = employee.calculateSalary() + allowances;
        double netSalary = grossSalary - deductions;

        if (netSalary < 0) {
            throw new IllegalArgumentException(
                    "Net salary cannot be negative!");
        }

        Payroll payroll = new Payroll(
                ++payrollIdCounter,
                employee.getEmployeeId(),
                employee.getName(),
                employee.getEmployeeType(),
                allowances,
                deductions,
                grossSalary,
                netSalary
        );

        payrollHistory.add(payroll);
        payrollMap.put(payroll.getPayrollId(), payroll);

        System.out.println("Payroll generated successfully!");

        return payroll;
    }

    // View payroll history
    public void viewPayrollHistory() {

        if (payrollHistory.isEmpty()) {
            System.out.println("No payroll records found!");
            return;
        }

        for (Payroll payroll : payrollHistory) {
            System.out.println(payroll);
        }
    }

    // View pending payroll
    public void viewPendingPayroll() {

        for (Payroll payroll : payrollHistory) {

            if (payroll.getStatus().equals("PENDING")) {
                System.out.println(payroll);
            }
        }
    }

    // View completed payroll
    public void viewCompletedPayroll() {

        for (Payroll payroll : payrollHistory) {

            if (payroll.getStatus().equals("COMPLETED")) {
                System.out.println(payroll);
            }
        }
    }

    // Add employee to payroll queue
    public void addToPayrollQueue(Employee employee) {

        payrollQueue.offer(employee);

        System.out.println("Employee added to payroll queue!");
    }

    // Process next employee in queue
    public void processNextEmployee() {

        Employee employee = payrollQueue.poll();

        if (employee == null) {
            System.out.println("Payroll queue is empty!");
            return;
        }

        System.out.println(
                "Processing payroll for: " + employee.getName());

        Payroll payroll = generatePayroll(employee, 0, 0);

        payroll.setStatus("COMPLETED");

        System.out.println("Payroll completed!");
    }

    // Process payroll using multiple threads
    public void processPayrollInParallel(List<Employee> employees) {

        List<Future<PayrollResult>> futures = new ArrayList<>();

        for (Employee employee : employees) {

            Future<PayrollResult> future =
                    executorService.submit(new PayrollTask(employee));

            futures.add(future);
        }

        for (Future<PayrollResult> future : futures) {

            try {

                PayrollResult result = future.get();

                payrollResults.put(result.getEmployeeId(), result);

                System.out.println(result);

            } catch (InterruptedException e) {

                Thread.currentThread().interrupt();

                System.out.println("Payroll processing interrupted!");

                break;

            } catch (ExecutionException e) {

                System.out.println(
                        "Payroll processing failed: " +
                                e.getCause().getMessage());
            }
        }
    }

    // View multithreaded payroll results
    public void viewPayrollResults() {

        if (payrollResults.isEmpty()) {
            System.out.println("No payroll results available!");
            return;
        }

        for (PayrollResult result : payrollResults.values()) {
            System.out.println(result);
        }
    }

    // Shutdown thread pool
    public void shutdown() {

        executorService.shutdown();

        try {

            if (!executorService.awaitTermination(
                    10, TimeUnit.SECONDS)) {

                executorService.shutdownNow();
            }

        } catch (InterruptedException e) {

            executorService.shutdownNow();

            Thread.currentThread().interrupt();
        }
    }
}
