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
    public static void main(String[] args) {
        System.out.println("sortEmployeesByName:" +sortEmployeesByName());
    }
}
