package com.coding.anonymous;

import java.util.HashMap;
import java.util.Map;

public class EmployeeHashMapTest {

	public static void main(String[] args) {
		
		Employee e1= new Employee("Chris", 27);
		Employee e2= new Employee("Brooklyn", 20);
		
		Map<Employee, String> map = new HashMap<>();
		
		map.put(e1, "Sunlife");
		map.put(e2, "Techm");
		
		System.out.println(map.get(e1));
//		e1.setName("James");
		e1.setAge(29);// hascode and equals method override on only age not on name.
		System.out.println(map.get(e1));

	}

}
