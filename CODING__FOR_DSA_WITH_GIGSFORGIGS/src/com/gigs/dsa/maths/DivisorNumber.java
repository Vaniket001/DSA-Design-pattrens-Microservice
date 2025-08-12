package com.gigs.dsa.maths;

import java.util.ArrayList;
import java.util.List;

public class DivisorNumber {

	public static void main(String[] args) {

		int num = 52;
		System.out.println("findAllDividers :: " + findAllDividers(num)); 
		System.out.println("findAllDividers2 :: " + findAllDividers2(num));
	}

	public static List<Integer> findAllDividers(int num) {

		List<Integer> list = new ArrayList<>();

		for (int i = 1; i * i <= num; i++) {
			if (num % i == 0) {
				list.add(i);
				if (i != num / i)
					list.add(num / i);
			}
		}
		return list;
	}

	public static List<Integer> findAllDividers2(int num) {

		List<Integer> list = new ArrayList<>();

//		int i;  
//		
//		for (i = 1; i * i <= num; i++) {
//			if (num % i == 0) {
//				list.add(i);
//			}
//		}	
//		for(;i >=1 ; i--) {
//			if(num % i == 0) {
//				list.add(num/i);
//			}
//		}
		
		int i =1;
		while(i*i <= num) {
			if(num % i == 0) list.add(i);
			i++;
		}
		while(i>=1) {
			if(num % i ==0) list.add(num/i);
			i--;
		}
		
		return list;
	}

}
