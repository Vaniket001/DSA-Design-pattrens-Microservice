package coding.dsa.patterns;

public class PrintPattern {

	public static void main(String[] args) {

//		pattern1(5);
//		pattern2(5);
//		pattern3(5);
//		pattern4(5);
//		pattern5(5);
//		pattern6(5);
		pattern7(5);
		
	}

	public static void pattern1(int n) {

		for (int i = 1; i <= n; i++) {
			for (int j = 1; j <= n; j++) {
				System.out.print("* ");
			}
			System.out.println();
		}
	}

	public static void pattern2(int n) {

		for (int i = 1; i <= n; i++) {
			for (int j = 1; j <= i; j++) {
				System.out.print("* ");
			}
			System.out.println();
		}
	}
	
	public static void pattern3(int n) {

		for (int i = 1; i <= n; i++) {
			
			// 1st method
//			for (int j = n; j >= i; j--) {
//				System.out.print("* ");
//			}
			
			// 2nd method
			for (int j = 1; j <= n-i+1; j++) {
				System.out.print("* ");
			}
			System.out.println();
		}
	}
	
	public static void pattern4(int n) {

		for (int i = 1; i <= n; i++) {
			for (int j = 1; j <= i; j++) {
				System.out.print(j + " ");
			}
			System.out.println();
		}
	}

	public static void pattern5(int n) {
		
		int row = 2*n -1;

		for (int i = 1; i <= row; i++) {
			int col = i <= n ? i : 2*n -i;
			for (int j = 1; j <= col; j++) {
				System.out.print("* ");
			}
			System.out.println();
		}
	}
	
	public static void pattern6(int n) {
		
		int row = 2*n -1;

		for (int i = 1; i <= row; i++) {
			int col = i <= n ? i : 2*n -i;
			for(int j = 1; j<= n - col; j++) {
				System.out.print(" ");
			}
			for (int j = 1; j <= col; j++) {
				System.out.print("* ");
			}
			System.out.println();
		}
	}
	
	public static void pattern7(int n) {
		for (int i = 1; i <= n; i++) {
			for (int j = 1 ; j<=n-i ; j++) {
				System.out.print("  ");
			}
			for(int j = i; j>0; j--) {
				System.out.print(j + " ");
			}
			for(int j = 2; j<=i ; j++) {
				System.out.print(j + " ");
			}
			
			System.out.println();
		}
	}
}
