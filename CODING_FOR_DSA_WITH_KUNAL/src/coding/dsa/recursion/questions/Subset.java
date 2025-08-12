package coding.dsa.recursion.questions;

import java.util.ArrayList;
import java.util.List;

public class Subset {

	public static void main(String[] args) {
		
		String str = "abc";
		
		findAllSubset(str, "");
		
		System.out.println("returnAllSubset :: " + returnAllSubset(str,""));
		
	}
	
	public static void findAllSubset(String str, String ans) {
		
		if(str.isEmpty()) {
			System.out.println(ans);
			return;
		}
		findAllSubset(str.substring(1), ans + str.charAt(0));
		findAllSubset(str.substring(1), ans);
			
	}
	
	public static List<String> returnAllSubset(String str, String ans){
		
		if(str.isEmpty()) {
			List<String> list = new ArrayList<>();
			list.add(ans);
			return list;
		}
		
		List<String> left =  returnAllSubset(str.substring(1), ans + str.charAt(0));
		List<String> right = returnAllSubset(str.substring(1), ans);
		
		left.addAll(right);
		
		return left;	
	}
	

}
