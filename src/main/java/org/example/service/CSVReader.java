package org.example.service;

import org.example.dto.Employee;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CSVReader {


    public List<Employee> readEmployees(String filePath) throws IOException {
        Map<Integer, Employee> employeeMap = new HashMap<>();
        Map<Integer, Integer> managerRelations = new HashMap<>();

        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(
                        ClassLoader.getSystemResourceAsStream(filePath)
                ))) {
            String headerLine = reader.readLine();
            if (headerLine == null) {
                throw new IllegalArgumentException("CSV file is empty");
            }

            String line;
            int lineNumber = 1;

            // Create employee objects
            while ((line = reader.readLine()) != null) {
                lineNumber++;
                String[] parts = line.split(",");

                if (parts.length < 4) {
                    throw new IllegalArgumentException("Invalid CSV format");
                }

                try {
                    int id = Integer.parseInt(parts[0].trim());
                    String firstName = parts[1].trim();
                    String lastName = parts[2].trim();
                    double salary = Double.parseDouble(parts[3].trim());
                    String managerIdStr = "";
                    if (parts.length > 4 && !parts[4].trim().isEmpty()) {
                        managerIdStr = parts[4].trim();
                    }


                    Employee employee = new Employee(id, firstName, lastName, salary);
                    employeeMap.put(id, employee);

                    if (!managerIdStr.isEmpty()) {
                        int managerId = Integer.parseInt(managerIdStr);
                        managerRelations.put(id, managerId);
                    }
                } catch (NumberFormatException e) {
                    throw new IllegalArgumentException("Invalid number format");
                }
            }

            // set up manager
            for (Map.Entry<Integer, Integer> relation : managerRelations.entrySet()) {
                int employeeId = relation.getKey();
                int managerId = relation.getValue();

                Employee employee = employeeMap.get(employeeId);
                Employee manager = employeeMap.get(managerId);

                if (employee == null) {
                    throw new IllegalArgumentException("Employee with ID " + employeeId + " not found");
                }
                if (manager == null) {
                    throw new IllegalArgumentException("Manager with ID " + managerId + " not found for employee " + employeeId);
                }

                employee.setManager(manager);
                manager.addSubordinate(employee);
            }
        }

        return new ArrayList<>(employeeMap.values());
    }
}