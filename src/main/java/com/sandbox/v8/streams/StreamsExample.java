package com.sandbox.v8.streams;

import com.sandbox.v8.data.Employee;
import com.sandbox.v8.data.EmployeeDataBase;

import java.util.List;
import java.util.Map;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class StreamsExample {
    static Predicate<Employee> isEmployeeLevelThreeOrHigh = employee -> employee.getEmployeeLevel() >=3;
    static Predicate<Employee> isEmployeeWellPaid = employee -> employee.getSalary() >=75000;
    public static void main(String[] args) {
        //employee name and skills in a map.
        // use peek to check the values being passed  at each step.
        Map<String, List<String>> employeeMap =  EmployeeDataBase.getAllEmployees().stream()
                /*.peek(employee -> {
                    System.out.println(employee);
                })*/
                .filter(isEmployeeLevelThreeOrHigh)
                /*.peek(employee -> {
                    System.out.println("after 1st filter:" + employee);
                })*/
                .filter(isEmployeeWellPaid)
                /*.peek(employee -> {
                    System.out.println("after 2n filter:" + employee);
                })*/
                .collect(Collectors.toMap(Employee::getName, Employee::getSkills));
        System.out.println(employeeMap);
    }
}
