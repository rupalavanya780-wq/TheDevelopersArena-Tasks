package com.internship.employee.service;

import com.internship.employee.io.EmployeeFileHandler;
import com.internship.employee.model.Employee;
import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Business logic: ArrayList maintains order; HashMap supports fast ID lookup. */
public class EmployeeManager {
    private final List<Employee> employees = new ArrayList<>();
    private final Map<String, Employee> employeeMap = new HashMap<>();
    private final EmployeeFileHandler fileHandler = new EmployeeFileHandler();

    public boolean addEmployee(Employee employee) {
        if (employee == null || employeeMap.containsKey(normalize(employee.getId()))) return false;
        employees.add(employee);
        employeeMap.put(normalize(employee.getId()), employee);
        return true;
    }

    public Employee findById(String id) {
        if (id == null) return null;
        return employeeMap.get(normalize(id));
    }

    public List<Employee> getAllEmployees() {
        return new ArrayList<>(employees);
    }

    public boolean updateEmployee(String id, String name, String department,
                                  String position, double salary) {
        Employee employee = findById(id);
        if (employee == null) return false;
        employee.setName(name);
        employee.setDepartment(department);
        employee.setPosition(position);
        employee.setSalary(salary);
        return true;
    }

    public boolean deleteEmployee(String id) {
        Employee employee = findById(id);
        if (employee == null) return false;
        employees.remove(employee);
        employeeMap.remove(normalize(employee.getId()));
        return true;
    }

    public List<Employee> searchByName(String name) {
        String term = name == null ? "" : name.trim().toLowerCase();
        List<Employee> results = new ArrayList<>();
        for (Employee employee : employees) {
            if (employee.getName().toLowerCase().contains(term)) results.add(employee);
        }
        return results;
    }

    public List<Employee> searchByDepartment(String department) {
        String term = department == null ? "" : department.trim().toLowerCase();
        List<Employee> results = new ArrayList<>();
        for (Employee employee : employees) {
            if (employee.getDepartment().toLowerCase().contains(term)) results.add(employee);
        }
        return results;
    }

    public double getTotalSalary() {
        double total = 0;
        for (Employee employee : employees) total += employee.getSalary();
        return total;
    }

    public double getAverageSalary() {
        return employees.isEmpty() ? 0 : getTotalSalary() / employees.size();
    }

    public Employee getHighestPaidEmployee() {
        return employees.stream().max(Comparator.comparingDouble(Employee::getSalary)).orElse(null);
    }

    public Employee getLowestPaidEmployee() {
        return employees.stream().min(Comparator.comparingDouble(Employee::getSalary)).orElse(null);
    }

    public Map<String, List<Employee>> getDepartmentGroups() {
        Map<String, List<Employee>> groups = new java.util.TreeMap<>(String.CASE_INSENSITIVE_ORDER);
        for (Employee employee : employees) {
            groups.computeIfAbsent(employee.getDepartment(), key -> new ArrayList<>()).add(employee);
        }
        return groups;
    }

    public void saveToFile(Path path) throws IOException {
        fileHandler.save(path, employees);
    }

    public int loadFromFile(Path path) throws IOException {
        List<Employee> loaded = fileHandler.load(path);
        employees.clear();
        employeeMap.clear();
        for (Employee employee : loaded) {
            if (!addEmployee(employee)) {
                throw new IOException("Duplicate employee ID in data file: " + employee.getId());
            }
        }
        return employees.size();
    }

    private String normalize(String id) { return id.trim().toLowerCase(); }
}
