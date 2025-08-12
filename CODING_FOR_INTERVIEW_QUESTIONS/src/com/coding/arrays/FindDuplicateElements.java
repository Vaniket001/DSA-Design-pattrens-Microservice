package com.coding.arrays;

import java.util.HashSet;

public class FindDuplicateElements {
	
	public static void main(String... args) {
	
		String infra[] =  {"Amazon", "GCP", "Azure", "Amazon", "Ali Baba","SauceLabs","Azure","GCP"};
		
		HashSet<String> hs = new HashSet<>();
		
//		for(int i = 0; i< infra.length; i++) {
//			
//			if(hs.contains(infra[i])) {
//				System.out.println(infra[i]);
//			}else {
//				hs.add(infra[i]);
//			}
//		}
		
	for(int i = 0; i< infra.length; i++) {
			
			if(!hs.add(infra[i])) {
				System.out.println(infra[i]);
			}
		}
	}

}
