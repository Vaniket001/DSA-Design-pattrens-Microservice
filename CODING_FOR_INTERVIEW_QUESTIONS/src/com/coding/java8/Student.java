package com.coding.java8;

public class Student {

	private String name;
	
	private long rollNo;
	
	private int age;
	
	private double marks;

	public Student(String name, long rollNo, int age, double marks) {
		super();
		this.name = name;
		this.rollNo = rollNo;
		this.age = age;
		this.marks = marks;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public long getRollNo() {
		return rollNo;
	}

	public void setRollNo(long rollNo) {
		this.rollNo = rollNo;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public double getMarks() {
		return marks;
	}

	public void setMarks(double marks) {
		this.marks = marks;
	}

	@Override
	public String toString() {
		return "Student [name=" + name + ", rollNo=" + rollNo + ", age=" + age + ", marks=" + marks + "]";
	}

}
