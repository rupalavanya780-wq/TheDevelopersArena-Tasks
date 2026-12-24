package com.internship.employee.model;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/** Domain model for an employee. */
public class Employee {
    private String id;
    private String name;
    private String department;
    private String position;
    private double salary;
    private LocalDate joinDate;

    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ISO_LOCAL_DATE;

    public Employee(String id, String name, String department, String position,
                    double salary, LocalDate joinDate) {
        setId(id);
        setName(name);
        setDepartment(department);
        setPosition(position);
        setSalary(salary);
        setJoinDate(joinDate);
    }

    public Employee(String id, String name, String department, String position, double salary) {
        this(id, name, department, position, salary, LocalDate.now());
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getDepartment() { return department; }
    public String getPosition() { return position; }
    public double getSalary() { return salary; }
    public LocalDate getJoinDate() { return joinDate; }

    public void setId(String id) { this.id = requireText(id, "Employee ID"); }
    public void setName(String name) { this.name = requireText(name, "Name"); }
    public void setDepartment(String department) { this.department = requireText(department, "Department"); }
    public void setPosition(String position) { this.position = requireText(position, "Position"); }

    public void setSalary(double salary) {
        if (!Double.isFinite(salary) || salary < 0) {
            throw new IllegalArgumentException("Salary must be a valid non-negative number.");
        }
        this.salary = salary;
    }

    public void setJoinDate(LocalDate joinDate) {
        if (joinDate == null) throw new IllegalArgumentException("Join date is required.");
        this.joinDate = joinDate;
    }

    public String getFormattedJoinDate() { return joinDate.format(DATE_FORMAT); }

    private static String requireText(String value, String field) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(field + " cannot be empty.");
        }
        return value.trim();
    }

    @Override
    public String toString() {
        return String.format("ID: %s | Name: %s | Department: %s | Position: %s | Salary: ₹%.2f | Joined: %s",
                id, name, department, position, salary, getFormattedJoinDate());
    }
}
