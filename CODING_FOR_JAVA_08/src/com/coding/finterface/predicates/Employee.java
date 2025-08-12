package com.coding.finterface.predicates;

public class Employee {
	
	private String ename;
	private double salary;
	private double experience;
	
	public Employee(String ename, double salary, double experience) {
		super();
		this.ename = ename;
		this.salary = salary;
		this.experience = experience;
	}

	public String getEname() {
		return ename;
	}

	public void setEname(String ename) {
		this.ename = ename;
	}

	public double getSalary() {
		return salary;
	}

	public void setSalary(double salary) {
		this.salary = salary;
	}

	public double getExperience() {
		return experience;
	}

	public void setExperience(double experience) {
		this.experience = experience;
	}

	@Override
	public String toString() {
		return "Employee [ename=" + ename + ", salary=" + salary + ", experience=" + experience + "]";
	}
	

}
