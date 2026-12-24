package com.internship.employee.app;

import com.internship.employee.model.Employee;
import com.internship.employee.service.EmployeeManager;
import java.io.IOException;
import java.nio.file.Path;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

/** Console user interface for the Employee Management System. */
public class EmployeeManagementSystem {
    private static final Path DATA_FILE = Path.of("data", "employees.csv");
    private final EmployeeManager manager = new EmployeeManager();
    private final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        new EmployeeManagementSystem().run();
    }

    private void run() {
        try {
            int count = manager.loadFromFile(DATA_FILE);
            System.out.println("Loaded " + count + " employee(s) from " + DATA_FILE + ".");
        } catch (IOException ex) {
            System.out.println("Could not load employee data: " + ex.getMessage());
            System.out.println("Starting with an empty employee list.");
        }

        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt("Enter your choice: ");
            try {
                switch (choice) {
                    case 1 -> addEmployee();
                    case 2 -> displayEmployees(manager.getAllEmployees());
                    case 3 -> searchEmployees();
                    case 4 -> updateEmployee();
                    case 5 -> deleteEmployee();
                    case 6 -> generateReports();
                    case 7 -> saveEmployees();
                    case 8 -> loadEmployees();
                    case 9 -> running = false;
                    default -> System.out.println("Invalid choice. Select 1-9.");
                }
            } catch (IllegalArgumentException ex) {
                System.out.println("Invalid employee details: " + ex.getMessage());
            }
        }
        System.out.println("Thank you for using the Employee Management System.");
        scanner.close();
    }

    private void printMenu() {
        System.out.println("\\n=== EMPLOYEE MANAGEMENT SYSTEM ===");
        System.out.println("1. Add New Employee");
        System.out.println("2. View All Employees");
        System.out.println("3. Search Employee");
        System.out.println("4. Update Employee");
        System.out.println("5. Delete Employee");
        System.out.println("6. Generate Reports");
        System.out.println("7. Save to File");
        System.out.println("8. Load from File");
        System.out.println("9. Exit");
    }

    private void addEmployee() {
        System.out.println("\\n=== ADD NEW EMPLOYEE ===");
        String id = readText("Enter Employee ID: ");
        if (manager.findById(id) != null) {
            System.out.println("Employee ID already exists.");
            return;
        }
        Employee employee = new Employee(id, readText("Enter Name: "),
                readText("Enter Department: "), readText("Enter Position: "),
                readSalary("Enter Salary: "));
        if (manager.addEmployee(employee)) {
            System.out.println("Employee added successfully!");
            saveEmployees();
        } else {
            System.out.println("Employee could not be added; check for duplicate ID.");
        }
    }

    private void searchEmployees() {
        System.out.println("\\n1. Search by ID\\n2. Search by Name\\n3. Search by Department");
        int choice = readInt("Enter choice: ");
        switch (choice) {
            case 1 -> {
                Employee employee = manager.findById(readText("Enter Employee ID: "));
                if (employee == null) System.out.println("Employee not found.");
                else System.out.println(employee);
            }
            case 2 -> displayEmployees(manager.searchByName(readText("Enter name or part of name: ")));
            case 3 -> displayEmployees(manager.searchByDepartment(readText("Enter department: ")));
            default -> System.out.println("Invalid search choice.");
        }
    }

    private void updateEmployee() {
        System.out.println("\\n=== UPDATE EMPLOYEE ===");
        String id = readText("Enter Employee ID: ");
        Employee current = manager.findById(id);
        if (current == null) {
            System.out.println("Employee not found.");
            return;
        }
        System.out.println("Enter the new details:");
        String name = readText("Name: ");
        String department = readText("Department: ");
        String position = readText("Position: ");
        double salary = readSalary("Salary: ");
        if (manager.updateEmployee(id, name, department, position, salary)) {
            System.out.println("Employee updated successfully!");
            saveEmployees();
        }
    }

    private void deleteEmployee() {
        String id = readText("Enter Employee ID to delete: ");
        if (manager.deleteEmployee(id)) {
            System.out.println("Employee deleted successfully!");
            saveEmployees();
        } else {
            System.out.println("Employee not found.");
        }
    }

    private void generateReports() {
        List<Employee> employees = manager.getAllEmployees();
        System.out.println("\\n=== EMPLOYEE REPORTS ===");
        if (employees.isEmpty()) {
            System.out.println("No employee data available.");
            return;
        }
        System.out.printf("Total employees: %d%nTotal salary: ₹%.2f%nAverage salary: ₹%.2f%n",
                employees.size(), manager.getTotalSalary(), manager.getAverageSalary());
        Employee highest = manager.getHighestPaidEmployee();
        Employee lowest = manager.getLowestPaidEmployee();
        System.out.printf("Highest salary: ₹%.2f (%s)%n", highest.getSalary(), highest.getName());
        System.out.printf("Lowest salary: ₹%.2f (%s)%n", lowest.getSalary(), lowest.getName());
        System.out.println("\\nDepartment-wise summary:");
        for (Map.Entry<String, List<Employee>> entry : manager.getDepartmentGroups().entrySet()) {
            double total = 0;
            for (Employee employee : entry.getValue()) total += employee.getSalary();
            System.out.printf("%s: %d employee(s), average salary ₹%.2f%n",
                    entry.getKey(), entry.getValue().size(), total / entry.getValue().size());
        }
    }

    private void displayEmployees(List<Employee> employees) {
        if (employees.isEmpty()) {
            System.out.println("No employees found.");
            return;
        }
        System.out.printf("%-10s %-20s %-16s %-20s %-14s %-12s%n",
                "ID", "Name", "Department", "Position", "Salary", "Join Date");
        System.out.println("-".repeat(100));
        for (Employee e : employees) {
            System.out.printf("%-10s %-20s %-16s %-20s ₹%-13.2f %-12s%n",
                    e.getId(), e.getName(), e.getDepartment(), e.getPosition(),
                    e.getSalary(), e.getJoinDate());
        }
    }

    private void saveEmployees() {
        try {
            manager.saveToFile(DATA_FILE);
            System.out.println("Employee data saved to " + DATA_FILE + ".");
        } catch (IOException ex) {
            System.out.println("Error saving employee data: " + ex.getMessage());
        }
    }

    private void loadEmployees() {
        try {
            int count = manager.loadFromFile(DATA_FILE);
            System.out.println("Loaded " + count + " employee(s) from file.");
        } catch (IOException ex) {
            System.out.println("Error loading employee data: " + ex.getMessage());
        }
    }

    private String readText(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    private double readSalary(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                double salary = Double.parseDouble(scanner.nextLine().trim());
                if (Double.isFinite(salary) && salary >= 0) return salary;
                System.out.println("Salary must be a valid non-negative number.");
            } catch (NumberFormatException ex) {
                System.out.println("Invalid salary. Enter a numeric value.");
            }
        }
    }

    private int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException ex) {
                System.out.println("Invalid input. Enter a whole number.");
            }
        }
    }
}
