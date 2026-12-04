package com.sandbox.v8.streams;

import com.sandbox.v8.data.Employee;
import com.sandbox.v8.data.EmployeeDataBase;

import java.util.function.Predicate;
import java.util.stream.Collectors;

public class StreamsFilterExample {
    public static Predicate<Employee> isLevel2Eligible = e -> e.getEmployeeLevel() == 2 && e.getSalary() <= 70_000;
    public static Predicate<Employee> isLevel3Eligible = e -> e.getEmployeeLevel() == 3 && e.getSalary() <= 80_000;
    public static Predicate<Employee> isLevel4Eligible = e -> e.getEmployeeLevel() == 4 && e.getSalary() <= 85_000;
    public static Predicate<Employee> isEligibleForBonus = isLevel2Eligible.or(isLevel3Eligible).or(isLevel4Eligible);

    public static void main(String[] args) {
        EmployeeDataBase.getAllEmployees().stream()
                .filter(isEligibleForBonus)
                .map(Employee::getName)
                .forEach(name -> System.out.println(name));
    }
    /**
     * TODO : Calculate Bonus and Salary Post Bonus
     */



}
