package com.coding.questions;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class EmployeeTest {

	public static void main(String[] args) {
	
		
		
		double salaryThreshold = 60000;
//		System.out.println(calculateAverageSalary(getEmployees(), salaryThreshold));
		calculateAverageSalary(getEmployees(), salaryThreshold)
		.forEach((key,value)-> System.out.println(key + " : " + value));
	}
	
	/*
	 * Given a list of Employee objects, filter employees who earn more than X
	 * salary, group them by their department, and then calculate the average salary
	 * of employees in each department.
	 */
	public static Map<String, Double> calculateAverageSalary(List<Employee> employees, double salaryThreshold) {
		
		return employees.stream().filter(emp -> emp.getSalary() > salaryThreshold)
		         .collect(Collectors.groupingBy(Employee :: getDepartment, Collectors.averagingDouble(Employee::getSalary)));
	}

	
	public static List<Employee> getEmployees(){
		return Arrays.asList(
			    new Employee("Alice", 70000, "HR", 5),
			    new Employee("Bob", 85000, "Engineering", 7),
			    new Employee("Charlie", 50000, "HR", 3),
			    new Employee("Diana", 95000, "Engineering", 8),
			    new Employee("Eve", 40000, "Marketing", 2),
			    new Employee("Frank", 60000, "Marketing", 4),
			    new Employee("Grace", 120000, "Engineering", 10),
			    new Employee("Hank", 55000, "Sales", 3),
			    new Employee("Ivy", 65000, "Sales", 5),
			    new Employee("Jack", 45000, "HR", 2)
			);
	}

}
