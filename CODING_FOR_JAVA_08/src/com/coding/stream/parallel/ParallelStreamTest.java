package com.coding.stream.parallel;

import java.util.Arrays;
import java.util.List;

import com.coding.finterface.function.Employee;

public class ParallelStreamTest {
	
	public static List<Employee> getEmployees() {
        return Arrays.asList(
            new Employee("Alice", 70000, 5),
            new Employee("Bob", 50000, 3),
            new Employee("Chris", 170000, 12),
            new Employee("Charlie", 90000, 8),
            new Employee("Diana", 60000, 4),
            new Employee("Edward", 120000, 10),
            new Employee("Emi", 80000, 7),
            new Employee("Fiona", 40000, 2)
        );
    }

	public static void main(String[] args) {
		
		//Using Stream -> Sequential Operation
		getEmployees().stream()
		              .filter(emp -> emp.getExperience() > 4)
		              .limit(3)
		              .forEach(e -> System.out.println(e.getEname() + " " + e.getSalary()));
		
		System.out.println();
		
		//Using Parallel Stream
		getEmployees().parallelStream()
				      .filter(emp -> emp.getExperience() > 4)
				      .limit(3)
				      .forEach(e -> System.out.println(e.getEname() + " " + e.getSalary()));
		
		System.out.println();
		
		//Converting Stream -> Parallel Stream
		getEmployees().stream()
		              .parallel()
				      .filter(emp -> emp.getExperience() > 4)
				      .limit(3)
				      .forEach(e -> System.out.println(e.getEname() + " " + e.getSalary()));
	}

}
