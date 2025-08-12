package com.coding.finterface.predicates;

import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;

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
		
		Predicate<Employee> p = employee -> employee.getExperience() > 3 && employee.getSalary() > 68000;
		
		for(Employee emp : getEmployees()) {
			if(p.test(emp)) System.out.println(emp);
		}
	}

}
