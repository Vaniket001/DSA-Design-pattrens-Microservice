package com.coding.comparator;

import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Test {

	public static void main(String[] args) {
		
		List<String> list =Arrays.asList("Bhima","Avinas","Sonu","Monu","Dinesh");
		int[] arr = {5,3,7,1,8,3,5};

		Collections.sort(list);
		System.out.println(list);
		
//		Collections.sort(list, Collections.reverseOrder());
//		System.out.println(list);
		
		Comparator<String> reverSorted = (o1,o2)->o2.compareTo(o1);
		Collections.sort(list,reverSorted);
		System.out.println("reverSorted :: " + list);
		
		Arrays.sort(arr);
		System.out.println(Arrays.toString(arr));
		
		Integer[] arrWrapper = Arrays.stream(arr).boxed().toArray(Integer[]::new);
		Arrays.sort(arrWrapper, Collections.reverseOrder());
		System.out.println(Arrays.toString(arrWrapper));
		
//		System.out.println(Arrays.toString(arr));
		
		List<Integer> nums = Arrays.asList(5,1,8,4,1,9,6);
		
		Comparator<Integer> reverseSortedInteger = (n1,n2)-> n2.compareTo(n1);
		Collections.sort(nums,reverseSortedInteger);
		System.out.println("reverseSortedInteger ::" + nums);
	}

}
