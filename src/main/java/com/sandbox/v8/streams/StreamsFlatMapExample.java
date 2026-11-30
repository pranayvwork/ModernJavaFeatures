package com.sandbox.v8.streams;

import com.sandbox.v8.data.Employee;
import com.sandbox.v8.data.EmployeeDataBase;

import java.util.List;
import java.util.stream.Collectors;

public class StreamsFlatMapExample {
    public static List<String> printEmployeeSkills(){
        List<String> employeeSkills = EmployeeDataBase.getAllEmployees().stream() //Stream<Employee>
                .map(Employee::getSkills) // Stream<List<String>>
                .flatMap(List::stream) //Stream<String>
                .distinct() // unique skills only, no duplicacy
                .sorted() //sort in natural order
                .collect(Collectors.toList());
        return employeeSkills;
    }
    public static void main(String[] args) {
        System.out.println("printEmployeeSkills():"+ printEmployeeSkills() );
    }
}
