package org.example.dto;

import java.util.ArrayList;
import java.util.List;

public class Employee {
    private int id;
    private String firstName;
    private String lastName;
    private double salary;
    private Employee manager;
    private final List<Employee> subordinates = new ArrayList<>();

    public Employee(int id, String firstName, String lastName, double salary) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.salary = salary;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public Employee getManager() {
        return manager;
    }

    public void setManager(Employee manager) {
        if (manager != null && manager.getId() == this.id) {
            return;
        }
        this.manager = manager;
    }

    public List<Employee> getSubordinates() {
        return new ArrayList<>(subordinates);
    }

    public void addSubordinate(Employee subordinate) {
        if (subordinate == null || subordinate.getId() == this.id) {
            return;
        }
        if (!subordinates.stream().anyMatch(e -> e.getId() == subordinate.getId())) {
            subordinates.add(subordinate);
            subordinate.setManager(this);
        }
    }

    public boolean isSalaryCompliant() {
        if (subordinates.isEmpty()) {
            return true;
        }

        double avgSubordinateSalary = calculateAverageSubordinateSalary();

        return salary >= avgSubordinateSalary * 1.2 &&
                salary <= avgSubordinateSalary * 1.5;
    }

    public double calculateSalaryDiff() {
        double avgSubordinateSalary = calculateAverageSubordinateSalary();
        if (avgSubordinateSalary == 0) return 0;

        double minRequired = avgSubordinateSalary * 1.2;
        double maxAllowed = avgSubordinateSalary * 1.5;

        if (salary < minRequired) {
            return minRequired - salary;
        } else if (salary > maxAllowed) {
            return salary - maxAllowed;
        }
        return 0;
    }

    public double calculateAverageSubordinateSalary() {
        if (subordinates.isEmpty()) {
            return 0;
        }
        return subordinates.stream()
                .mapToDouble(Employee::getSalary)
                .average()
                .orElse(0);
    }

    public int getManagerCount() {
        if (this.manager == null) {
            return 0;
        }
        return 1 + this.manager.getManagerCount();
    }

    public boolean hasLongReportingLine() {
        return getManagerCount() > 4;
    }

    public int getExcessManagerCount() {
        int totalManagers = getManagerCount();
        return Math.max(0, totalManagers - 4);
    }

    @Override
    public String toString() {
        return "Employee{" +
                "id=" + id +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                '}';
    }
}
