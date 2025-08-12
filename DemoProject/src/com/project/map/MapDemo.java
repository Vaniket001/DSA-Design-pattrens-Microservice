package com.project.map;

import java.util.HashMap;
import java.util.Map;

public class MapDemo {

	public static void main(String[] args) {
		
		int[] arr = {-4, 4, 3, 3, 8, -2};// -4, 0, 3, 6, 24, 22
		System.out.println("findSubarraySum :: " + findSubarraySum(arr, arr.length, 6));
	}
    public static int findSubarraySum(int[] arr, int n, int sum) {
        Map<Integer, Integer> hm = new HashMap<>();
        hm.put(0, 1);
        int ans = 0;
        int csum = 0;
        for(int num : arr){
          csum += num;
          if(!hm.containsKey(csum - sum)){
            hm.put(csum, 1);
          }else{
            ans += hm.get(csum - sum);
            hm.put(csum, hm.get(csum - sum) + 1);
          }
        }
        return ans;
      }

}
