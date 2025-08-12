package com.coding.stream.filter;

import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;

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
		
	List<Employee> higherSal =getEmployees().stream().filter(emp -> emp.getSalary() > 60000).collect(Collectors.toList());
	higherSal.forEach(System.out :: println);
	}

}
