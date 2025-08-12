package com.coding.groupby;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Test {

	public static void main(String[] args) {

		List<Employee> employees = getEmployees();

//		Map<String, List<String>> groupByDept = employees.stream()
//				.collect(Collectors.groupingBy(Employee:: getDepartment, Collectors.mapping(Employee:: getEname, Collectors.toList())));
//		groupByDept.forEach((key,value) -> System.out.println(key + " : " + value));
		
		Map<String, List<Double>> groupByDept = employees.stream()
				.collect(Collectors.groupingBy(Employee:: getDepartment, Collectors.mapping(Employee:: getExperience, Collectors.toList())));
		groupByDept.forEach((key,value) -> System.out.println(key + " : " + value));
		
		System.out.println();
		
		Map<String, List<Double>> groupByDept2 = employees.stream().filter(emp ->emp.getExperience() > 3)
				.collect(Collectors.groupingBy(Employee:: getDepartment, Collectors.mapping(emp -> emp.getExperience(), Collectors.toList())));
		groupByDept2.forEach((key,value) -> System.out.println(key + " : " + value));
		
		Map<Boolean, List<Employee>> partitionBySal = employees.stream()
				.collect(Collectors.partitioningBy(emp -> emp.getSalary()>80000));
		
		System.out.println("\nEmployees having sal less than RS.80000\n");
		partitionBySal.get(false).forEach(System.out::println);
		
		System.out.println("\nEmployees having sal greater than RS.80000\n");
		partitionBySal.get(true).forEach(System.out::println);
	}

	public static List<Employee> getEmployees() {
		List<Employee> employees = new ArrayList<>();
		employees.add(new Employee("John Doe", 75000, "IT", 5.5));
		employees.add(new Employee("Jane Smith", 50000, "Finance", 3.0));
		employees.add(new Employee("Alice Johnson", 60000, "HR", 3.0));
		employees.add(new Employee("Bob Brown", 95000, "IT", 8.5));
		employees.add(new Employee("Charlie Davis", 70000, "Marketing", 4.5));
		employees.add(new Employee("Diana Wilson", 120000, "Finance", 10.0));
		employees.add(new Employee("Ethan Thomas", 55000, "HR", 2.0));
		employees.add(new Employee("Fiona Green", 80000, "Marketing", 6.0));
		employees.add(new Employee("George Harris", 65000, "IT", 3.5));
		employees.add(new Employee("Helen Clark", 90000, "Finance", 9.0));
		return employees;
	}

}
