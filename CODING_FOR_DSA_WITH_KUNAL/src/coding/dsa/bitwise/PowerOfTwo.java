package coding.dsa.bitwise;

public class PowerOfTwo {

	public static void main(String[] args) {
		
		System.out.println("isPowerOfTwo :: " + isPowerOfTwo(16));
	}
	
	public static boolean isPowerOfTwo(int num) {
		
		if(num == 0) return false; // exception case
		
		return (num & (num - 1)) == 0;
	}

}
