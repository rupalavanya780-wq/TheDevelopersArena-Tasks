package com.internship.employee.io;

import com.internship.employee.model.Employee;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;

/** Reads and writes employee records in a CSV text file. */
public class EmployeeFileHandler {
    private static final String HEADER = "id,name,department,position,salary,joinDate";

    public List<Employee> load(Path file) throws IOException {
        List<Employee> loaded = new ArrayList<>();
        if (!Files.exists(file)) return loaded;

        try (BufferedReader reader = Files.newBufferedReader(file, StandardCharsets.UTF_8)) {
            String line;
            int lineNumber = 0;
            while ((line = reader.readLine()) != null) {
                lineNumber++;
                if (lineNumber == 1 && line.trim().equalsIgnoreCase(HEADER)) continue;
                if (line.trim().isEmpty()) continue;
                try {
                    List<String> fields = parseCsvLine(line);
                    if (fields.size() != 6) {
                        throw new IllegalArgumentException("Expected 6 CSV fields, found " + fields.size());
                    }
                    loaded.add(new Employee(fields.get(0), fields.get(1), fields.get(2), fields.get(3),
                            Double.parseDouble(fields.get(4)), LocalDate.parse(fields.get(5))));
                } catch (IllegalArgumentException | DateTimeParseException ex) {
                    throw new IOException("Invalid employee data at line " + lineNumber + ": " + ex.getMessage(), ex);
                }
            }
        }
        return loaded;
    }

    public void save(Path file, List<Employee> employees) throws IOException {
        Path parent = file.toAbsolutePath().getParent();
        if (parent != null) Files.createDirectories(parent);
        try (BufferedWriter writer = Files.newBufferedWriter(file, StandardCharsets.UTF_8)) {
            writer.write(HEADER);
            writer.newLine();
            for (Employee employee : employees) {
                writer.write(csv(employee.getId()) + "," + csv(employee.getName()) + ","
                        + csv(employee.getDepartment()) + "," + csv(employee.getPosition()) + ","
                        + employee.getSalary() + "," + employee.getFormattedJoinDate());
                writer.newLine();
            }
        }
    }

    private String csv(String value) {
        String escaped = value.replace("\"", "\"\"");
        if (escaped.contains(",") || escaped.contains("\"") || escaped.contains("\n") || escaped.contains("\r")) {
            return "\"" + escaped + "\"";
        }
        return escaped;
    }

    /** Parses one CSV record, including quoted fields and escaped double quotes. */
    private List<String> parseCsvLine(String line) {
        List<String> fields = new ArrayList<>();
        StringBuilder field = new StringBuilder();
        boolean quoted = false;
        for (int i = 0; i < line.length(); i++) {
            char ch = line.charAt(i);
            if (ch == '"') {
                if (quoted && i + 1 < line.length() && line.charAt(i + 1) == '"') {
                    field.append('"');
                    i++;
                } else {
                    quoted = !quoted;
                }
            } else if (ch == ',' && !quoted) {
                fields.add(field.toString());
                field.setLength(0);
            } else {
                field.append(ch);
            }
        }
        if (quoted) throw new IllegalArgumentException("Unclosed quoted CSV field.");
        fields.add(field.toString());
        return fields;
    }
}
