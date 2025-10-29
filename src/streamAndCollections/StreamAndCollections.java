package streamAndCollections;

import java.util.*;
import java.util.stream.Collectors;

class Employee {
    int id;
    String name;
    String department;
    double salary;
    int joiningYear;

    public Employee(int id, String name, String department, double salary, int joiningYear) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
        this.joiningYear = joiningYear;
    }

    public String toString() {
        return name + " (ID: " + id + ", Salary: " + salary + ")";
    }
}

class Main {
    public static void main(String[] args) {
        List<Employee> employees = Arrays.asList(
                new Employee(1, "Alice", "IT", 95000, 2019),
                new Employee(2, "Bob", "Sales", 88000, 2021),
                new Employee(3, "Charlie", "IT", 99000, 2022),
                new Employee(4, "Diana", "HR", 87000, 2023),
                new Employee(5, "Eve", "Finance", 91000, 2020),
                new Employee(6, "Frank", "IT", 87000, 2021)
        );

        System.out.println("Task 1:");
        Map<String, Optional<Employee>> topEarners = employees.stream()
                .collect(Collectors.groupingBy(
                        e -> e.department,
                        Collectors.maxBy(Comparator.comparingDouble(e -> e.salary))
                ));

        topEarners.forEach((dept, emp) -> {
            System.out.println(dept + " -> " + emp.get());
        });

        System.out.println("Task 2:");
        long count = employees.stream()
                .filter(e -> e.joiningYear > 2020)
                .count();

        System.out.println("Employees joined after 2020: " + count);

        System.out.println("Task 3:");
        Map<String, List<String>> deptToNames = employees.stream()
                .collect(Collectors.groupingBy(
                        e -> e.department,
                        Collectors.mapping(e -> e.name, Collectors.toList())
                ));

        deptToNames.forEach((dept, names) -> {
            System.out.println(dept + " -> " + names);
        });
    }
}