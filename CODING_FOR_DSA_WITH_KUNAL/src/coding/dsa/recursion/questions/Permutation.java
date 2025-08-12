package coding.dsa.recursion.questions;

import java.util.ArrayList;
import java.util.List;

public class Permutation {

	public static void main(String[] args) {

		findPermutations("abc", "");
		
		System.out.println("returnPermutations :: " + returnPermutations("abc", ""));

	}

	public static void findPermutations(String str, String ans) {

		if (str.isEmpty()) {
			System.out.println(ans);
			return;
		}

		char ch = str.charAt(0);
		for (int i = 0; i <= ans.length(); i++) {

			String first = ans.substring(0, i);
			String second = ans.substring(i, ans.length());
			findPermutations(str.substring(1), first + ch + second);
		}
	}

	public static List<String> returnPermutations(String str, String ans) {

		if (str.isEmpty()) {
			
			List<String> list = new ArrayList<>();
			list.add(ans);
			return list;
		}

		List<String> finalAns = new ArrayList<>();
		char ch = str.charAt(0);
		for (int i = 0; i <= ans.length(); i++) {

			String first = ans.substring(0, i);
			String second = ans.substring(i, ans.length());
			finalAns.addAll(returnPermutations(str.substring(1), first + ch + second));
		}		
		return finalAns;
	}

}
