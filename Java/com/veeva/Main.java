package com.veeva;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

class Employee {
    private final String name;
    private final String department;
    private final double salary;
    private final List<String> skills;

    Employee(String name, String department, double salary, List<String> skills) {
        this.name = name;
        this.department = department;
        this.salary = salary;
        this.skills = skills;
    }

    String getName() {
        return name;
    }

    String getDepartment() {
        return department;
    }

    double getSalary() {
        return salary;
    }

    List<String> getSkills() {
        return skills;
    }
}

public class Main {
    public static void main(String[] args) {
        List<Employee> staff = Arrays.asList(
                new Employee("Asha", "Dev", 75000, Arrays.asList("java", "SQL")),
                new Employee("Ravi", "Dev", 62000, Arrays.asList("java", "spring")),
                new Employee("Meena", "QA", 48000, Arrays.asList("Selenium", "SQL")),
                new Employee("kiran", "QA", 75000, Arrays.asList("selenium", "java")),
                new Employee("sita", "HR", 75000, Arrays.asList("Recruting")),
                new Employee("Arjun", "HR", 75000, Arrays.asList("Recruting", "Excel")),
                new Employee("Neha", "Dev", 90000, Arrays.asList("Java", "AWS", "Excel"))
        );

        List<Employee> sortedBySalary = new ArrayList<>(staff);
        sortedBySalary.sort((first, second) -> Double.compare(second.getSalary(), first.getSalary()));
        System.out.println("Employees sorted by salary (descending)");
        sortedBySalary.forEach(employee ->
                System.out.println(employee.getName() + " : " + employee.getSalary()));

        Map<String, List<String>> employeesByDepartment = new LinkedHashMap<>();
        for (Employee employee : staff) {
            employeesByDepartment
                    .computeIfAbsent(employee.getDepartment(), department -> new ArrayList<>())
                    .add(employee.getName());
        }

        System.out.println("\nGetting Employees Department Wise\n--------------------------");
        employeesByDepartment.forEach((department, names) ->
                System.out.println(department + " : " + names));

        Set<String> departments = new HashSet<>();
        for (Employee employee : staff) {
            departments.add(employee.getDepartment());
        }

        System.out.println("\nDepartments using Set\n------------------");
        for(String s : departments)
        {
            System.out.println(s);
        }
    }
}
