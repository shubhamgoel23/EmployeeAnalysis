package org.example.service;

import org.example.dto.Employee;
import org.example.dto.ReportingLineViolation;
import org.example.dto.SalaryViolation;

import java.util.List;
import java.util.stream.Collectors;

public class EmployeeService {

    private final List<Employee> employees;

    public EmployeeService(List<Employee> employees) {
        this.employees = employees;
    }


    public List<SalaryViolation> findUnderpaidManagers() {
        return employees.stream()
                .filter(emp -> !emp.getSubordinates().isEmpty())
                .filter(emp -> emp.calculateSalaryDiff() > 0 && emp.getSalary() < getMinRequiredSalary(emp))
                .map(emp -> new SalaryViolation(emp, emp.calculateSalaryDiff(), SalaryViolation.ViolationType.UNDERPAID))
                .collect(Collectors.toList());
    }

    private double getMinRequiredSalary(Employee manager) {
        double avgSubordinateSalary = manager.calculateAverageSubordinateSalary();
        return avgSubordinateSalary * 1.2;
    }

    public List<SalaryViolation> findOverpaidManagers() {
        return employees.stream()
                .filter(emp -> !emp.getSubordinates().isEmpty())
                .filter(emp -> emp.calculateSalaryDiff() > 0 && emp.getSalary() > getMaxAllowedSalary(emp))
                .map(emp -> new SalaryViolation(emp, emp.calculateSalaryDiff(), SalaryViolation.ViolationType.OVERPAID))
                .collect(Collectors.toList());
    }

    private double getMaxAllowedSalary(Employee manager) {
        double avgSubordinateSalary = manager.calculateAverageSubordinateSalary();
        return avgSubordinateSalary * 1.5;
    }

    public List<ReportingLineViolation> findLongReportingLines() {
        return employees.stream()
                .filter(Employee::hasLongReportingLine)
                .map(emp -> new ReportingLineViolation(emp, emp.getManagerCount(), emp.getExcessManagerCount()))
                .collect(Collectors.toList());
    }
}
