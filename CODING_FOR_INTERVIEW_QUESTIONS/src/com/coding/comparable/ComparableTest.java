package com.coding.comparable;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class ComparableTest {

	public static void main(String[] args) {
		
		List<Student> students = getStudents();
		
		Collections.sort(students);
		
		students.forEach(System.out::println);
		
		List<String> list = Arrays.asList("Pears", "Banana","Apple", "Cherry");
		Collections.sort(list, (a, b) -> a.compareTo(b)); // Using lambda
		System.out.println(list);
	}

	public static List<Student> getStudents() {
		return Arrays.asList(
				new Student(1, "Bhanu", 19, "123456783"),
				new Student(2, "Anmol", 17, "123456785"),
				new Student(3, "Shubh", 19, "123456781"),
				new Student(4, "Bhanu", 18, "123456782"),
				new Student(5, "Heena", 25, "123456788"),
				new Student(6, "Charu", 19, "123456789"),
				new Student(7, "Pawan", 16, "123456784"),
				new Student(8, "Ashis", 23, "123456786"));
	}
}
