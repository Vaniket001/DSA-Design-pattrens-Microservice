package coding.dsa.dynamicprograming;

public class LongestCommonSubstring {

	public static void main(String[] args) {
		
		String str1 = "javaaid";
		String str2 = "javaid";
		
		// max common substring - java
		System.out.println("longestCommonSubString :: " + longestCommonSubString(str1.toCharArray(), str2.toCharArray(), str1.length(),str2.length(),0));

	}
	
	public static int longestCommonSubString(char[] arr1, char[] arr2, int a, int b, int lcsCount) {
		
		if(a <= 0 || b <= 0) {
			return lcsCount;
		}
		int lcsCount1 = lcsCount;
		if(arr1[a-1] == arr2[b-1]) {
			lcsCount1 = longestCommonSubString(arr1, arr2, a-1, b-1, lcsCount+1);
		}
		
		int lcsCount2= longestCommonSubString(arr1, arr2, a-1, b, 0);
		int lcsCount3= longestCommonSubString(arr1, arr2, a, b-1, 0);
		
		return Math.max(lcsCount1, Math.max(lcsCount2, lcsCount3));
	}

}
