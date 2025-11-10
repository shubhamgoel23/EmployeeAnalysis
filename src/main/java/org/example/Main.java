package org.example;

import org.example.dto.Employee;
import org.example.dto.ReportingLineViolation;
import org.example.dto.SalaryViolation;
import org.example.service.CSVReader;
import org.example.service.EmployeeService;

import java.io.IOException;
import java.util.List;

public class Main {
    static void main() {
        try {
            CSVReader csvReader = new CSVReader();
            List<Employee> employees = csvReader.readEmployees("emp.csv");

            System.out.println("=== Employee Analysis Report ===");
            System.out.println("Total employees: " + employees.size());
            System.out.println();

            EmployeeService service = new EmployeeService(employees);

            printUnderpaidManagers(service);
            printOverpaidManagers(service);
            printLongReportingLines(service);

        } catch (IOException e) {
            System.err.println("Error reading file: " + e.getMessage());
            e.printStackTrace();
            System.exit(1);
        } catch (IllegalArgumentException e) {
            System.err.println("Invalid data format: " + e.getMessage());
            e.printStackTrace();
            System.exit(1);
        }
    }

    private static void printUnderpaidManagers(EmployeeService service) {
        List<SalaryViolation> underpaidManagers = service.findUnderpaidManagers();

        System.out.println("--- UNDERPAID MANAGERS ---");
        if (underpaidManagers.isEmpty()) {
            System.out.println("No underpaid managers found.");
        } else {
            System.out.println("Managers earning less than required (at least 20% more than avg subordinate salary):");
            for (SalaryViolation violation : underpaidManagers) {
                System.out.println("  " + violation);
            }
        }
        System.out.println();
    }

    private static void printOverpaidManagers(EmployeeService service) {
        List<SalaryViolation> overpaidManagers = service.findOverpaidManagers();

        System.out.println("--- OVERPAID MANAGERS ---");
        if (overpaidManagers.isEmpty()) {
            System.out.println("No overpaid managers found.");
        } else {
            System.out.println("Managers earning more than allowed (maximum 50% more than avg subordinate salary):");
            for (SalaryViolation violation : overpaidManagers) {
                System.out.println("  " + violation);
            }
        }
        System.out.println();
    }

    private static void printLongReportingLines(EmployeeService service) {
        List<ReportingLineViolation> longLines = service.findLongReportingLines();

        System.out.println("--- LONG REPORTING LINES ---");
        if (longLines.isEmpty()) {
            System.out.println("No employees with reporting lines longer than 4 managers.");
        } else {
            System.out.println("Employees with more than 4 managers in their reporting line:");
            for (ReportingLineViolation violation : longLines) {
                System.out.println("  " + violation);
            }
        }
        System.out.println();
    }
}
