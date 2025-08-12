package coding.dsa.dynamicprograming;

public class HouseRobber {

	public static void main(String[] args) {

		int eachHousemoney[] = { 2, 7, 9, 3, 1 };

		int eachHousemoney2[] = { 5, 3, 4, 11, 2 };

		System.out.println("Max Money collected by robbing -> " + rob(eachHousemoney, eachHousemoney.length - 1));
		System.out.println("Max Money collected by robbing -> " + rob(eachHousemoney2, eachHousemoney2.length - 1));

		System.out.println();
		int[] cache = new int[eachHousemoney.length];
		System.out.println("Max Money collected by robbing -> " + rob2(eachHousemoney, eachHousemoney.length - 1,cache));
		int[] cache2 = new int[eachHousemoney2.length];
		System.out.println("Max Money collected by robbing -> " + rob2(eachHousemoney2, eachHousemoney2.length - 1,cache2));
		
		System.out.println();
		System.out.println("robDP :: " + robDP(eachHousemoney));
		System.out.println("robDP :: " + robDP(eachHousemoney2));
		
		// Efficient way
		System.out.println();
		System.out.println("robEfficient :: " + robEfficient(eachHousemoney));
		System.out.println("robEfficient :: " + robEfficient(eachHousemoney2));

	}

	// by recurrsion -Tme Coplexity-> o(2^n)
	public static int rob(int[] arr, int i) {

		if (i < 0) {
			return 0;
		}

		int ith_house_is_selected = rob(arr, i - 2) + arr[i];
		int ith_house_is_not_selected = rob(arr, i - 1);

		return Integer.max(ith_house_is_selected, ith_house_is_not_selected);

	}

	public static int rob2(int[] arr, int i, int[] cache) {
		// Base case: no more houses to consider
		if (i < 0) {
			return 0;
		}

		// If the result is already cached, return it
		if (cache[i] != 0) {
			return cache[i];
		}

		// Two choices: rob the current house or skip it
		int ith_house_is_selected = rob2(arr, i - 2, cache) + arr[i];
		int ith_house_is_not_selected = rob2(arr, i - 1, cache);

		// Store the result in the cache
		cache[i] = Math.max(ith_house_is_selected, ith_house_is_not_selected);

		return cache[i];
	}
	
	// pure dp solution
	
	public static int robDP(int[] arr) {
		
		int cache[] = new int[arr.length];
		cache[0] = arr[0];
		cache[1] = Math.max(arr[0], arr[1]);
		
		for(int i = 2 ; i < arr.length; i++) {
			cache[i] = Math.max(cache[i-2]+ arr[i], cache[i-1]);
		}
		
		return cache[arr.length -1];
	}
	
	// Most Efficient Solution
	
	public static int robEfficient(int arr[]) {
		
		int prev2 = arr[0];
		int prev1 = Math.max(arr[0], arr[1]);
		
		for(int i=2; i<arr.length; i++) {
			int temp = prev1;
			prev1 = Math.max(prev2 + arr[i], prev1);
			prev2= temp;
		}
		
		return prev1;
	}

}
