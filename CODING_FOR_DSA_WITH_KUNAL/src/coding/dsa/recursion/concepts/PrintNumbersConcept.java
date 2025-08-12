package coding.dsa.recursion.concepts;

public class PrintNumbersConcept {

	public static void main(String ...str) {
		
		concept(5);
		
//		printRecur(5);
	}
	
//	--n vs n--
	public static void concept(int n) {
		if(n <1) {
			return;
		}
		System.out.println(n);
//		concept(n--);
		concept(--n);

	}
	
	public static void printRecur(int n) {
		if(n <1) {
			return;
		}
		System.out.println(n);
		printRecur(n-1);
		System.out.println(n);
	} 
}
