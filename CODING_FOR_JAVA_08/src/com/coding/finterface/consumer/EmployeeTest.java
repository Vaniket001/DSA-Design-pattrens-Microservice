package com.coding.finterface.consumer;

import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

public class EmployeeTest {
	
	 public static List<Employee> getEmployees() {
	        return Arrays.asList(
	            new Employee("Alice", 70000, 5),
	            new Employee("Bob", 50000, 3),
	            new Employee("Charlie", 90000, 8),
	            new Employee("Diana", 60000, 4),
	            new Employee("Edward", 120000, 10),
	            new Employee("Fiona", 40000, 2)
	        );
	    }
	 

	public static void main(String[] args) {

		// Calculating the BONUS
		Function<Employee, Double> fn = emp ->{
			
			double sal = emp.getSalary();
			if(sal <= 50000) {
				return  (sal *10)/100;
			}else if(sal > 50000 && sal <= 70000) {
				return (sal * 20)/100;
			}
			else if(sal > 70000 && sal <= 90000) {
				return (sal * 30)/100;
			}else {
				return (sal * 40) /100;
			}
		};
		
		Predicate<Integer> p= sal -> sal> 50000; 
		
		Consumer<Employee> consumer = emp -> System.out.println(emp.getEname() + " : " + emp.getExperience() + " BONUS IS : " + fn.apply(emp));
		
		for(Employee  emp  : getEmployees()) {
			
			if(p.test((int) emp.getSalary())) {// if salary is more than 50000 then print the details of the employee
				consumer.accept(emp);
			}
		}
	}

}
