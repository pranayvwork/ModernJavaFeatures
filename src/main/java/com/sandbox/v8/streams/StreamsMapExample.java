package com.sandbox.v8.streams;

import com.sandbox.v8.data.Employee;
import com.sandbox.v8.data.EmployeeDataBase;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class StreamsMapExample {
    /**
     * map() is a STATELESS intermediate operation that performs
     * a 1-to-1 transformation on every element flowing through the stream pipeline.
     * Every SINGLE element entering map() produces EXACTLY ONE output element. 1 input -> 1 output.
     * Stream<Employee> -> Stream<String> -> Stream<Integer>
     * map() holds no memory of previously seen elements and executes nothing until a terminal operation executes.
     * JVM fuses consecutive filter() and map() steps into a single pass per element.
     * If a stream contains a null element, Always place .filter(Objects::nonNull) before .map(...)
     * Never mutate external variables or the input object itself inside. Return a new value/Record instead,
     * so the pipeline stays safe for parallel execution and debugging.
     */

    public static List<String> getEmployeeNamesListUsingMap(){
        List<String> employeeNames = EmployeeDataBase.getAllEmployees().stream() //Stream of Employee objects
                // Input Employee Obj->Transform using Map-> Output as String Name
                .map(Employee::getName) // Transform Employee to Stream of Name strings
                .map(String::toUpperCase) // performed another transformation but String names  to upperCase String.
                .collect(Collectors.toList()); // Terminal operation of collection in a list.
        return employeeNames;
    }

    //
    public static Set<String> getEmployeeNamesSetUsingMap(){
        Set<String> employeeNames = EmployeeDataBase.getAllEmployees().stream() //Stream of Employee objects
                // Input Employee Obj->Transform using Map-> Output as String Name
                .map(Employee::getName) // Transform Employee to Stream of Name strings
                .map(String::toUpperCase) // performed another transformation but String names  to upperCase String.
                .collect(Collectors.toSet()); // Terminal operation of collection in a set.
        return employeeNames;
    }
    public static void main(String[] args) {
        System.out.println(getEmployeeNamesListUsingMap()); //prints list of names
        System.out.println(getEmployeeNamesSetUsingMap()); //prints a set of names
    }
}
