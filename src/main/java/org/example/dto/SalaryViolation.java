package org.example.dto;

public class SalaryViolation {
    private Employee employee;
    private double amount;
    private ViolationType type;

    public SalaryViolation(Employee employee, double amount, ViolationType type) {
        this.employee = employee;
        this.amount = amount;
        this.type = type;
    }

    public Employee getEmployee() {
        return employee;
    }

    public void setEmployee(Employee employee) {
        this.employee = employee;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public ViolationType getType() {
        return type;
    }

    public void setType(ViolationType type) {
        this.type = type;
    }

    @Override
    public String toString() {
        return employee + " - " + type + ": " + String.format("%.2f", amount);
    }

    public enum ViolationType {
        UNDERPAID, OVERPAID
    }
}