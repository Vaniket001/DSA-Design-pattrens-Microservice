package coding.dsa.recursion.questions;

public class RemoveALetterFromString {

	public static void main(String[] args) {
		
		String str = "baccad";
		char ch = 'a';
		String ans = "";
		
		System.out.println("removeALetterFromString ::" + removeALetterFromString(str,ch,0,ans));
		
		System.out.println("skip(str,ans) :: " + skip(str,ans));
		
		System.out.println("skip(str) :: " + skip(str));

	}
	
	// 1st
	public static String removeALetterFromString(String str, char ch,int i, String ans) {
		
		if(i == str.length()) {
			return ans;
		}
		if(str.charAt(i) != ch) {
			return removeALetterFromString(str,ch,i+1,ans+str.charAt(i));
		}else {
			return removeALetterFromString(str,ch,i+1,ans);
		}
	}
	
	// 2nd
	public static String skip(String str, String ans) {
		
		if(str.isEmpty()) {
			return ans;
		}
		
		char ch = str.charAt(0);
		if(ch == 'a') {
			return skip(str.substring(1), ans);
		}else {
			return skip(str.substring(1), ans+ch);
		}
	}
	
	// 3rd baccad
	public static String skip(String str) {
		
		if(str.isEmpty()) {
			return "";
		}
		
		char ch = str.charAt(0);
		
		if(ch == 'a') {
			return skip(str.substring(1));
		}else {
			return ch + skip(str.substring(1));
		}
	}

}
