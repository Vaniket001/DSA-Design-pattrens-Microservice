package com.coding.anonymous;

public class ReverseNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		
//		System.out.println("reverse :: " + reverse(12039,0));
//		
//		Random r = new Random();
//		r.ints(5, 10,19).forEach(System.out::println);
		
		int arr[] = {7,6,4,3,1};
		int arr1[] = {2,1,2,1,0,1,2};
		
		System.out.println(maxProfit(arr1));
	}
	
	// Reverse a number by recursion
	public static int reverse(int num, int ans) {
		
		if(num == 0) {
			return ans;
		}
		
		return reverse(num/10, ans*10+num%10);
		
	}
	
	// 7,6,4,3,1
	// 2,1,2,1,0,1,2
	 public static  int maxProfit(int[] prices) {
	        
	        int j = 0;
	        int max = Integer.MIN_VALUE;
	        for(int i =j+1; i< prices.length; i++){
	            if( max  < prices[i] - prices[j]){
	                max = prices[i] - prices[j];
	            }
	            if(j <prices.length-1 && prices[j] > prices[i]){
	                j++;
	            }
	        }
	        return max;
	    }

}
