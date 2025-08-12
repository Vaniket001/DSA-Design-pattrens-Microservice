package com.coding.java8;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class StudentTest {

	public static void main(String[] args) {
		
		List<Student> students = getStudents();
		
		// Find Max Max
		Optional<Student> maxMarksStudent = students.stream().max((o1,o2)-> Double.compare(o1.getMarks(), o2.getMarks()));
		System.out.println("maxMarksStudent :: " + maxMarksStudent.get());
		
	    Optional<Student> maxMarksStudent1 =	students.stream().sorted((o1,o2)->Double.compare(o2.getMarks(), o1.getMarks())).findFirst();
		System.out.println("maxMarksStudent1 :: " + maxMarksStudent1.get());
	    
		Optional<Double> maxMarks = students.stream().map(stu->stu.getMarks()).max((o1,o2)-> Double.compare(o1, o2));
		System.out.println("maxMarks :: " + maxMarks.get());
		
		// Get All Student List for max Marks
		List<Student> allMaxMarksStudents = students.stream().filter(s-> s.getMarks() == maxMarks.get()).collect(Collectors.toList());
		System.out.println("allMaxMarksStudents :: " + allMaxMarksStudents);
		
	}
	 
	public static List<Student> getStudents(){
		
		return Arrays.asList
				(new Student("Patlu",101,12,80),
				new Student("Sonu",102,9,95),
				new Student("Golu",103,13,75),
				new Student("Motu",104,12,60),
				new Student("Molu",105,15,70),
				new Student("Tolu",106,13,95),
				new Student("Bholu",107,11,65),
				new Student("Shahu",108,10,90));
	}

}
