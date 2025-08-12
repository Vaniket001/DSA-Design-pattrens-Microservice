package com.coding.stream.map;

import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class EmployeeTest {
	
	 public static List<Employee> getEmployees() {
	        return Arrays.asList(
	            new Employee("Alice", 75000, 5),
	            new Employee("Bob", 55000, 3),
	            new Employee("Charlie", 90000, 8),
	            new Employee("Diana", 67000, 4),
	            new Employee("Edward", 120000, 10),
	            new Employee("Fiona", 48000, 2)
	        );
	    }
	 

	public static void main(String[] args) {
	// add 10% bonus to all employees...
//	List<Employee> revisedSal = getEmployees().stream()
//			.map(emp -> new Employee(emp.getEname(), emp.getSalary() * 1.10, emp.getExperience()))
//			.collect(Collectors.toList());
		
		List<Employee> revisedSal =	getEmployees().stream().map(emp ->{
			emp.setExperience(emp.getSalary()*1.10);
			return emp;
		}).collect(Collectors.toList());
		
		revisedSal.forEach(System.out :: println);
	
	}
}
