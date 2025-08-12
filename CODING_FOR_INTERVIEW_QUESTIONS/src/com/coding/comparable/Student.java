package com.coding.comparable;

public class Student implements Comparable<Student> {

	private int id;
	private String name;
	private int age;
	private String phoneNo;
	
	public Student(int id, String name, int age, String phoneNo) {
		super();
		this.id = id;
		this.name = name;
		this.age = age;
		this.phoneNo = phoneNo;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public String getPhoneNo() {
		return phoneNo;
	}

	public void setPhoneNo(String phoneNo) {
		this.phoneNo = phoneNo;
	}

	@Override
	public String toString() {
		return "Student [id=" + id + ", name=" + name + ", age=" + age + ", phoneNo=" + phoneNo + "]";
	}

//	@Override
//	public int compareTo(Student o) {
//		return this.getAge() > o.getAge() ? 1 : this.getAge() < o.getAge() ? -1 :0 ;
//	}
	
//	@Override
//	public int compareTo(Student o) {
//		return Integer.compare(this.getAge(), o.getAge());
//	}
	
	@Override
	public int compareTo(Student o) {
		return this.getName().compareTo(o.getName());
	}
	
//	@Override
//	public int compareTo(Student o) {
//		return this.getName().equals(o.getName()) ? Integer.compare(this.getAge(), o.getAge())
//				: this.getName().compareTo(o.getName());
//	}
	
}
