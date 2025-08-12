package com.coding.questions;

public class Employee {

    private String ename;       
    private double salary;        
    private String department;    
    private double experience;
    
    
    
	public Employee(String ename, double salary, String department, double experience) {
		super();
		this.ename = ename;
		this.salary = salary;
		this.department = department;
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
	public String getDepartment() {
		return department;
	}
	public void setDepartment(String department) {
		this.department = department;
	}
	public double getExperience() {
		return experience;
	}
	public void setExperience(double experience) {
		this.experience = experience;
	}
	@Override
	public String toString() {
		return "Employee [ename=" + ename + ", salary=" + salary + ", department=" + department + ", experience="
				+ experience + "]";
	}
    
    
}
