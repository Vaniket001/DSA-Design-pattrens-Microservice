package com.project.maths;

import java.util.HashMap;
import java.util.Map;

public class PointOnSameLine {

	public static void main(String[] args) {
		
//		int[][] points = {{1,1},{2,2},{3,3}};
//		System.out.println("maxPoints :: " + maxPoints(points));

		int[] arr = {1,0,1,0,1}; int goal = 2;
		System.out.println("numSubarraysWithSum :: " + numSubarraysWithSum(arr, goal));
	}

	public static int maxPoints(int[][] points) {
		if (points.length <= 2) {
			return points.length;
		}
		int ans = 2;
		for (int i = 0; i < points.length; i++) {
			Map<String, Integer> hm = new HashMap<>();
			for (int j = 0; j < points.length; j++) {
				if (j != i) {
					int dy = points[i][1] - points[j][1];
					int dx = points[i][0] - points[j][0];

					int y = Math.abs(dy / gcd(dy, dx));
					int x = Math.abs(dx / gcd(dy, dx));
					String key = y + "-" + x;
					hm.put(key, hm.getOrDefault(key, 0) + 1);
					ans = Math.max(ans, hm.get(key));
				}
			}
		}
		return ans;
	}

	public static int gcd(int a, int b) {
		if (a == 0)
			return b;
		return gcd(b % a, a);
	}

	 public static int numSubarraysWithSum(int[] nums, int goal) {
	        int ans = 0;
	        int j = 0;
	        int sum = 0;
	        for(int i = 0; i < nums.length; i++){// 1,0,1,0,1
	            sum += nums[i];
	            if(sum == goal) ans++;
	            
	            while(j < i && sum > goal){
	                sum -= nums[j++];
	                if(sum == goal) ans++;
	            }
	        }
	        return ans;
	    }
}
