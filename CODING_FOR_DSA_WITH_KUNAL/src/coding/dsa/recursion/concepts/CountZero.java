package coding.dsa.recursion.concepts;

public class CountZero {

	public static void main(String ...args) {
		
		int ans = findCountRecursive(4050201,0);
		System.out.println("Ans :: " + ans);
	}
	
	public static int findCountRecursive(int n, int count) {
		
		if(n < 1) {
			return count;
		}
		
//		if(n%10 == 0) count++;
//		
//		return findCountRecursive(n/10, count);	
		 
		return n%10 == 0 ? findCountRecursive(n/10, ++count) : findCountRecursive(n/10, count);
	}
}
