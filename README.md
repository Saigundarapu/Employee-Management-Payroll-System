# Employee Management & Payroll Processing System

## Project Overview

The Employee Management & Payroll Processing System is a console-based Java application developed using Core Java, Collections Framework, and Multithreading concepts.

The application helps manage employee information, department details, and payroll operations. It demonstrates object-oriented programming principles and Java concurrency concepts through practical implementation.

## Technologies Used

- Java
- IntelliJ IDEA
- Collections Framework
- Multithreading
- ExecutorService
- Callable and Future
- ConcurrentHashMap

## Project Structure

```text
com.corejava.employeepayroll
│
├── main
│   └── EmployeeManagementApplication.java
│
├── model
│   ├── Employee.java
│   ├── PermanentEmployee.java
│   ├── ContractEmployee.java
│   ├── Intern.java
│   ├── Department.java
│   ├── Payroll.java
│   └── PayrollResult.java
│
├── manager
│   ├── EmployeeManager.java
│   ├── DepartmentManager.java
│   └── PayrollManager.java
│
├── task
│   └── PayrollTask.java
│
├── exception
│
└── util
    └── InputValidator.java
```

## Features

### 1. Employee Management
- Add employees.
- View all employees.
- Search employees by ID.
- Remove employees.
- Support permanent, contract, and intern employee types.

### 2. Department Management
- Add departments.
- View department details.

### 3. Payroll Management
- Generate employee payroll.
- Calculate gross and net salary.
- Maintain payroll history.
- View pending and completed payroll records.

### 4. Collections Framework
- ArrayList for employee and payroll records.
- HashMap for employee and department management.
- HashSet for employee skills.
- Queue for payroll processing.
- ConcurrentHashMap for payroll result tracking.

### 5. Multithreading
- Process payroll for multiple employees.
- Use ExecutorService for thread-pool management.
- Use Callable to perform payroll tasks and return results.
- Use Future to retrieve task results.

## Concepts Demonstrated

- Classes and Objects
- Encapsulation
- Inheritance
- Abstraction
- Method Overriding
- Runtime Polymorphism
- Collections Framework
- Exception Handling
- Multithreading
- Thread Pool Management
- Concurrent Collections

## How to Run the Project

1. Clone the repository:

```bash
git clone https://github.com/YOUR-USERNAME/Employee-Management-Payroll-System.git
```

2. Open the project in IntelliJ IDEA.
3. Configure a compatible JDK (Java 17 or above).
4. Open `EmployeeManagementApplication.java`.
5. Run the main method.
6. Follow the console menu to perform operations.

## Application Type

- Console-based application
- In-memory data storage
- No database integration
- No external frameworks

## Learning Objective

This project was developed as part of practical Java industrial training to understand and implement Core Java, Object-Oriented Programming, Collections Framework, and Multithreading concepts in a real-time application scenario.

## Author

Sai Teja Kumari Gundarapu
