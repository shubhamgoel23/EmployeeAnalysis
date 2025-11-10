package org.example.service;

import org.example.dto.Employee;
import org.example.dto.ReportingLineViolation;
import org.example.dto.SalaryViolation;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;


import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@DisplayName("EmployeeService Tests")
class EmployeeServiceTest {

    private EmployeeService employeeService;

    @Mock
    private Employee manager;

    @Mock
    private Employee subordinate1;

    @Mock
    private Employee subordinate2;

    @Mock
    private Employee nonManager;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    @DisplayName("find underpaid manager")
    void testFindUnderpaidManagers() {

        double avgSubordinateSalary = 50000;
        double managerSalary = 55000; // Below 50000 * 1.2 = 60000
        double salaryDiff = 10000;

        when(manager.getSubordinates()).thenReturn(Arrays.asList(subordinate1, subordinate2));
        when(manager.calculateSalaryDiff()).thenReturn(salaryDiff);
        when(manager.getSalary()).thenReturn(managerSalary);
        when(manager.calculateAverageSubordinateSalary()).thenReturn(avgSubordinateSalary);

        when(nonManager.getSubordinates()).thenReturn(Collections.emptyList());

        employeeService = new EmployeeService(Arrays.asList(manager, nonManager));

        List<SalaryViolation> violations = employeeService.findUnderpaidManagers();

        assertEquals(1, violations.size());
        assertEquals(manager, violations.get(0).getEmployee());
        assertEquals(salaryDiff, violations.get(0).getAmount());
        assertEquals(SalaryViolation.ViolationType.UNDERPAID, violations.get(0).getType());
    }


    @Test
    @DisplayName("find overpaid manager")
    void testFindOverpaidManagers() {

        double avgSubordinateSalary = 50000;
        double managerSalary = 80000; // Above 50000 * 1.5 = 75000
        double salaryDiff = 10000;

        when(manager.getSubordinates()).thenReturn(Arrays.asList(subordinate1, subordinate2));
        when(manager.calculateSalaryDiff()).thenReturn(salaryDiff);
        when(manager.getSalary()).thenReturn(managerSalary);
        when(manager.calculateAverageSubordinateSalary()).thenReturn(avgSubordinateSalary);

        when(nonManager.getSubordinates()).thenReturn(Collections.emptyList());

        employeeService = new EmployeeService(Arrays.asList(manager, nonManager));

        List<SalaryViolation> violations = employeeService.findOverpaidManagers();

        assertEquals(1, violations.size());
        assertEquals(manager, violations.get(0).getEmployee());
        assertEquals(salaryDiff, violations.get(0).getAmount());
        assertEquals(SalaryViolation.ViolationType.OVERPAID, violations.get(0).getType());
    }

    @Test
    @DisplayName("find employees with long reporting lines")
    void testFindLongReportingLines() {
        int managerCount = 5;
        int excessManagerCount = 2;

        when(manager.hasLongReportingLine()).thenReturn(true);
        when(manager.getManagerCount()).thenReturn(managerCount);
        when(manager.getExcessManagerCount()).thenReturn(excessManagerCount);

        when(nonManager.hasLongReportingLine()).thenReturn(false);

        employeeService = new EmployeeService(Arrays.asList(manager, nonManager));


        List<ReportingLineViolation> violations = employeeService.findLongReportingLines();


        assertEquals(1, violations.size());
        assertEquals(manager, violations.get(0).getEmployee());
        assertEquals(managerCount, violations.get(0).getTotalManagerCount());
        assertEquals(excessManagerCount, violations.get(0).getExcessCount());
    }

}