package coding.dsa.bitwise;

public class BitWiseOperator {

	public static void main(String[] args) {
		
		System.out.println("isOddNumber :: " + isOddNumber(6));
		
		int arr[] = {5,1,5,6,6,7,9,1,7};
		
		System.out.println("findNonDuplicateNum :: " + findNonDuplicateNum(arr));
		
		System.out.println("findIthBit :: " + findIthBit(43,6)); // 101011 - 43
		
		System.out.println("setIthBit :: " + setIthBit(43,3)); // 101011 - 43
		System.out.println("setIthBit :: " + Integer.toBinaryString(setIthBit(43,3))); // 101011 - 43
		
		System.out.println("reSetIthBit :: " + reSetIthBit(43,4)); // 101011 - 43
		System.out.println("reSetIthBit :: " + Integer.toBinaryString(reSetIthBit(43,4))); // 101011 - 43

	}
	
	public static boolean isOddNumber(int num) {
		return (num & 1) == 1;
	}
	
	public static int findNonDuplicateNum(int arr[]) {
		
		int ans = 0;
		
		for(int i =0; i< arr.length; i++) {
			ans ^= arr[i];
		}
		
		return ans;
	}
	
	public static int findIthBit(int num, int ith) {
		return (num & (1 << (ith-1))) != 0 ? 1 : 0;
	}
	
	public static int setIthBit(int num, int ith) {
		return num | (1 << (ith-1));
	}
	
	public static int reSetIthBit(int num, int ith) {
		return num & ~(1 << (ith-1));
	}

}
