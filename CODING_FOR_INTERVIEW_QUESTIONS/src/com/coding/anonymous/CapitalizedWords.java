package com.coding.anonymous;

public class CapitalizedWords {

	public static void main(String[] args) {
		
		// Find the Count of Capitalized Words.

//		String name = "AniketKumarSinghAsASoftwareEngineer";
		
		String name = " helloAniketKumarSinghAsASoftwareEngineer";
		//if a small world will be in the begning...
		
		if(name.trim().charAt(0) >= 'a' && name.trim().charAt(0) <= 'z') {
			name = 'A' + name;// temperory handled code
		}
		
		char[] charArr = name.toCharArray();
		
		//1.
		int count = 0;
		for(int i=0;i<charArr.length;i++) {
			if(charArr[i] >= 'A' && charArr[i] <= 'Z') {
				count++;
			}
		}
		
		System.out.println("Capitalized Word :: " + count);
		
		//2. Via Ascii value
		int count2 = 0;
		for(int i=0;i<charArr.length;i++) {
			if(charArr[i] >= 65 && charArr[i] <= 90) {
				count2++;
			}
		}
		
		System.out.println("Ascii : Capitalized Word :: " + count2);
		
		//3. Character Class
		int count3 = 0;
		for(int i=0;i<charArr.length;i++) {
			if(Character.isUpperCase(charArr[i])) {
				count3++;
			}
		}
		
		System.out.println("Character Class : Capitalized Word :: " + count3);
		
		//4. Stream : JAVA8
		long count4= name.chars().filter(ch -> ch>='A' && ch<='Z').count();
//		long count4= name.chars().filter(ch -> ch>=65 && ch<=90).count();
		System.out.println("Stream : Capitalized Word :: " + count4);
	}

}
