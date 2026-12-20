
package com.corejava.employeepayroll.model;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

public abstract class Employee {

    private int employeeId;
    private String name;
    private int age;
    private String email;
    private String contactNumber;
    private String department;
    private String designation;
    private LocalDate joiningDate;
    private String employeeType;
    private Set<String> skills;
    private boolean employmentStatus;

    public Employee(int employeeId, String name, int age,
                    String email, String contactNumber,
                    String department, String designation,
                    LocalDate joiningDate, String employeeType) {

        this.employeeId = employeeId;
        this.name = name;
        this.age = age;
        this.email = email;
        this.contactNumber = contactNumber;
        this.department = department;
        this.designation = designation;
        this.joiningDate = joiningDate;
        this.employeeType = employeeType;
        this.skills = new HashSet<>();
        this.employmentStatus = true;
    }

    public abstract double calculateSalary();

    public int getEmployeeId() { return employeeId; }
    public String getName() { return name; }
    public int getAge() { return age; }
    public String getEmail() { return email; }
    public String getContactNumber() { return contactNumber; }
    public String getDepartment() { return department; }
    public String getDesignation() { return designation; }
    public LocalDate getJoiningDate() { return joiningDate; }
    public String getEmployeeType() { return employeeType; }
    public Set<String> getSkills() { return skills; }
    public boolean isEmploymentStatus() { return employmentStatus; }

    public void setName(String name) { this.name = name; }
    public void setAge(int age) { this.age = age; }
    public void setEmail(String email) { this.email = email; }
    public void setContactNumber(String contactNumber) { this.contactNumber = contactNumber; }
    public void setDepartment(String department) { this.department = department; }
    public void setDesignation(String designation) { this.designation = designation; }
    public void setEmploymentStatus(boolean employmentStatus) { this.employmentStatus = employmentStatus; }

    public void addSkill(String skill) { skills.add(skill); }
    public void removeSkill(String skill) { skills.remove(skill); }

    @Override
    public String toString() {
        return "Employee{" +
                "employeeId=" + employeeId +
                ", name='" + name + '\'' +
                ", age=" + age +
                ", email='" + email + '\'' +
                ", department='" + department + '\'' +
                ", designation='" + designation + '\'' +
                ", employeeType='" + employeeType + '\'' +
                ", skills=" + skills +
                ", employmentStatus=" + employmentStatus +
                '}';
    }
}
