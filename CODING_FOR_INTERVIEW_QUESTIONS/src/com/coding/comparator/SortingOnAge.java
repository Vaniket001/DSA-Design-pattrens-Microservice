package com.coding.comparator;

import java.util.Comparator;

public class SortingOnAge implements Comparator<Student> {

	@Override
	public int compare(Student o1, Student o2) {

		return o1.getAge() == o2.getAge() ? o1.getName().compareTo(o2.getName())
				: Integer.compare(o1.getAge(), o2.getAge());
	}

}
