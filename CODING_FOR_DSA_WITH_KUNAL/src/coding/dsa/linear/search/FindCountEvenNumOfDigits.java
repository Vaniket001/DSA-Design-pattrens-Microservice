package coding.dsa.linear.search;

public class FindCountEvenNumOfDigits {

	public static void main(String[] args) {
	
		int arr[] = {14,634,1,7653,566,122,53,9};
		System.out.println("countsOfEvenNumberofDigits :: " + countsOfEvenNumberofDigits(arr));

	}
	
	public static int countsOfEvenNumberofDigits(int arr[]) {
		int totalEvenDigitNumbersCount = 0;
		for(int i = 0; i< arr.length ; i++) {
			if(isContainsEvenNumberofDigits(arr[i])) {
				totalEvenDigitNumbersCount++;
			}
		}
		return totalEvenDigitNumbersCount;
	}
	
	private static boolean isContainsEvenNumberofDigits(int num) {

		int count = 0;
		while (num != 0) {
			 num /= 10;
			count++;
		}
		if (count != 0 && count % 2 == 0) {
			return true;
		}
		return false;
	}

}
