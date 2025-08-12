package coding.dsa.dynamicprograming;

public class LongestCommonSubsequence {

	public static void main(String[] args) {

		String str1 = "javaaid";
		String str2 = "javaid";
		
		// max common subsequence - javaid
		System.out.println("longestCommonSubSequence :: " + longestCommonSubSequence(str1.toCharArray(), str2.toCharArray(), str1.length(),str2.length()));

	}

	private static int longestCommonSubSequence(char[] charArray1, char[] charArray2, int a, int b) {
		
		if(a <= 0 || b <= 0) {
			return 0;
		}
		
		if(charArray1[a-1] == charArray2[b-1]) {
			return 1 + longestCommonSubSequence(charArray1, charArray2, a-1,b-1);
		}else {
			return Math.max(longestCommonSubSequence(charArray1,charArray2,a-1,b),longestCommonSubSequence(charArray1,charArray2,a,b-1));
		}
	}

}
