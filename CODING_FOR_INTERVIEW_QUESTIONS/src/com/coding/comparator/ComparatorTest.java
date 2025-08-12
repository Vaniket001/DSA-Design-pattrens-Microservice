package com.coding.comparator;

import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;


public class ComparatorTest {

	public static void main(String[] args) {
		
		List<Student> studentList = getStudents();
		
		
//		Collections.sort(studentList, new SortingOnName());
//		Collections.sort(studentList, new SortingOnAge());
		
//		Comparator<Student> sotingOnPhoneNo = (s1,s2)->s1.getPhoneNo().compareTo(s2.getPhoneNo());
//		
//		Collections.sort(studentList, sotingOnPhoneNo);
		
		// Sort on the basis of Name , If Name same then Age, If Age Same then Phone No.
		
		Comparator<Student> sortOnNameAgePhone = (s1, s2) -> s1.getName().equals(s2.getName())
				? s1.getAge() == s2.getAge() ? s1.getPhoneNo().compareTo(s2.getPhoneNo())
						: Integer.compare(s1.getAge(), s2.getAge())
				: s1.getName().compareTo(s2.getName());
		
		Collections.sort(studentList, sortOnNameAgePhone);
		
		studentList.forEach(System.out::println);
		
		List<String> list = Arrays.asList("Pears","Apple", "Banana", "Cherry");
		Collections.sort(list, (a, b) -> b.compareTo(a)); // Reverse order using lambda
		System.out.println(list);
	}

	public static List<Student> getStudents() {
		return Arrays.asList(
				new Student(1, "Bhanu", 20, "123456783"),
				new Student(2, "Anmol", 17, "123456785"),
				new Student(3, "Shubh", 19, "123456781"),
				new Student(4, "Bhanu", 18, "123456772"),
				new Student(5, "Heena", 25, "123456788"),
				new Student(6, "Charu", 19, "123456789"),
				new Student(7, "Pawan", 16, "123456774"),
				new Student(8, "Ashis", 23, "123456786"),
				new Student(9, "Bhanu", 20, "123456782"),
				new Student(10, "Heena", 21, "123456774"),
				new Student(11, "Ashis", 17, "123456786"));
	}

}
