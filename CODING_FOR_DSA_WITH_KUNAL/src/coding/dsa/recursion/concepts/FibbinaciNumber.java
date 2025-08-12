package coding.dsa.recursion.concepts;

public class FibbinaciNumber {

	public static void main(String[] args) {
		
		int n =3;
		
		System.out.println("findFibbonaciNumber :: " + findRecurFibbonaciNumber(n));
		System.out.println("findFibbonaciNumber :: " + findFibbonaciNumber(n));

	}
	
	// 0 1 1 2 3 5 8 13
	public static int findRecurFibbonaciNumber(int n) {
		
		if(n<2) {
			return n;
		}
		
		return findRecurFibbonaciNumber(n -1) + findRecurFibbonaciNumber(n-2);
	}
	
	public static int findFibbonaciNumber(int n) {
		
		if(n <=1) {
			return n;
		}
		
		int a =0, b=1;
		for(int i =2; i<=n;i++) {
			int next = a + b;
			a = b;
			b= next;
		}
		
		return b;
	}

}
