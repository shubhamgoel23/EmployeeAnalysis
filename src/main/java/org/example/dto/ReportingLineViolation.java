package org.example.dto;

public class ReportingLineViolation {
    private final Employee employee;
    private final int totalManagerCount;
    private final int excessCount;

    public ReportingLineViolation(Employee employee, int totalManagerCount, int excessCount) {
        this.employee = employee;
        this.totalManagerCount = totalManagerCount;
        this.excessCount = excessCount;
    }

    public Employee getEmployee() {
        return employee;
    }

    public int getTotalManagerCount() {
        return totalManagerCount;
    }

    public int getExcessCount() {
        return excessCount;
    }

    @Override
    public String toString() {
        return employee + " :: Total managers: " + totalManagerCount +
                " exceeds limit by " + excessCount;
    }
}
