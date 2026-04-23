package w1d5.task1;

import java.util.*;
import java.util.stream.Collectors;

public class EmployeeTester {
    public static void main(String[] args) {
        List<Employee> list = Arrays.asList(
                new Employee("Alex", 90000),
                new Employee("John", 70000),
                new Employee("Xavier", 85000),
                new Employee("Mike", 60000)
        );
        double avg = list.stream()
                .mapToInt(Employee::getSalary)
                .average()
                .orElse(0);
        System.out.println("Average salary is :" + avg);

        list.stream()
                .filter(e -> e.getSalary() > 8000)
                .map(Employee::getName)
                .forEach(System.out::println);

        Map<String, Employee> map = list.stream()
                .collect(Collectors.toMap(Employee::getName, e->e));

        Optional<Employee> emp = list.stream()
                .filter(e -> e.getName().startsWith("X"))
                .findAny();

        System.out.println(
                emp.map(Employee::getName)
                        .orElse("no such employee exists")
        );

        String names = list.stream()
                .map(Employee::getName)
                .collect(Collectors.joining());
        System.out.println(names);
    }
}
