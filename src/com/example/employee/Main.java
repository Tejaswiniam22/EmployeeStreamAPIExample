package com.example.employee;

import java.text.NumberFormat;
import java.util.*;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {

        List<Employee> employees = Arrays.asList(
                new Employee(1, "Alice", "IT", 60000),
                new Employee(2, "Bob", "Finance", 45000),
                new Employee(3, "Charlie", "IT", 70000),
                new Employee(4, "David", "HR", 40000),
                new Employee(5, "Eva", "Finance", 80000)
        );


        List<String> highEarners = employees.stream()
                .filter(e -> e.getSalary() > 50_000)
                .map(Employee::getName)
                .collect(Collectors.toList());
        System.out.println("Employees with salary > 50000 → " + String.join(", ", highEarners));


        List<String> upperNames = employees.stream()
                .map(Employee::getName)
                .map(String::toUpperCase)
                .collect(Collectors.toList());
        System.out.println("Names in uppercase → " + upperNames);


        Map<String, List<String>> byDept = employees.stream()
                .collect(Collectors.groupingBy(
                        Employee::getDepartment,
                        Collectors.mapping(Employee::getName, Collectors.toList())
                ));
        System.out.println("Grouped by department → " + byDept);


        List<String> sortedBySalaryDesc = employees.stream()
                .sorted(Comparator.comparingDouble(Employee::getSalary).reversed())
                .map(Employee::getName)
                .collect(Collectors.toList());
        System.out.println("Sorted by salary → " + String.join(", ", sortedBySalaryDesc));


        double avgSalary = employees.stream()
                .collect(Collectors.averagingDouble(Employee::getSalary));
        String avgPretty = NumberFormat.getNumberInstance(Locale.US).format(avgSalary);
        System.out.println("Average salary → " + avgPretty);


        String firstEmployeeName = employees.stream()
                .findFirst()
                .map(Employee::getName)
                .orElse("No employees");
        System.out.println("First employee → " + firstEmployeeName);


        BonusCalculator tenPercentBonus = s -> s * 1.10;
        System.out.println("Bonus salaries (10% added) →");
        employees.forEach(e ->
                System.out.printf("  %s → %.2f%n", e.getName(), tenPercentBonus.calculate(e.getSalary()))
        );
    }
}
