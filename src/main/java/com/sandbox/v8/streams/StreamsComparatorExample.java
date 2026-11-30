package com.sandbox.v8.streams;

import com.sandbox.v8.data.Employee;
import com.sandbox.v8.data.EmployeeDataBase;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;


public class StreamsComparatorExample {
    public static List<Employee> sortEmployeesByName(){
        //Sort the employe list by names
        List<Employee> sortedEmployeeNames = EmployeeDataBase.getAllEmployees().stream()
                .sorted(Comparator.comparing(Employee::getName))
                .collect(Collectors.toList());
        return sortedEmployeeNames;
    }
    public static List<Employee> sortEmployeesBySalary(){
        //Sort the employee list by salary
        List<Employee> sortedEmployees = EmployeeDataBase.getAllEmployees().stream()
                .sorted(Comparator.comparing(Employee::getSalary))
                .collect(Collectors.toList());
        return sortedEmployees;
    }
    public static List<Employee> sortEmployeesByLevelDesc(){
        //Sort the employee list by level descending order
        List<Employee> sortedEmployees = EmployeeDataBase.getAllEmployees().stream()
                .sorted(Comparator.comparing(Employee::getEmployeeLevel).reversed())
                .collect(Collectors.toList());
        return sortedEmployees;
    }

    public static List<Employee> sortEmployeesByDepartment(){
        //Sort the employee list by department
        List<Employee> sortedEmployees = EmployeeDataBase.getAllEmployees().stream()
                .sorted(Comparator.comparing(Employee::getDepartment))
                .collect(Collectors.toList());
        return sortedEmployees;
    }
    public static void main(String[] args) {
        //System.out.println("sortEmployeesByName:" +sortEmployeesByName());
        System.out.println("**********Employees sorted by name.********");
        sortEmployeesByName().forEach(System.out::println);
        System.out.println("**********Employees sorted by salary.********");
        sortEmployeesBySalary().forEach(System.out::println);
        System.out.println("**********Employees sorted by level Desc.********");
        sortEmployeesByLevelDesc().forEach(System.out::println);
        System.out.println("**********Employees sorted by department.********");
        sortEmployeesByDepartment().forEach(System.out::println);
    }
}
