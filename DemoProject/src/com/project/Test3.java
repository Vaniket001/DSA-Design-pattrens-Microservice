package com.project;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class Test3 {

	public static void main(String[] args) {
		
		String str = "leetcodeisgreat";
		
		System.out.println("findTheLongestSubstring :: " + findTheLongestSubstring(str));
	}
	
	public static int findTheLongestSubstring(String s) {
        int ans = 0;
        Map<String, Integer> seen = new HashMap<>();
        int[] count = new int[5];
        String key = "00000";
        seen.put(key, -1);

        for(int i = 0; i < s.length(); i++){// leetcodeisgreat
            char ch = s.charAt(i);
            if(ch == 'a') count[0] ^= 1;
            else if(ch == 'e') count[1] ^= 1;
            else if(ch == 'i') count[2] ^= 1;
            else if(ch == 'o') count[3] ^= 1;
            else if(ch == 'u') count[4] ^= 1;

            key = Arrays.toString(count);

            if(seen.containsKey(key)){
                ans = Math.max(ans, i - seen.get(key));
            }else{
                seen.put(key, i);
            }
        }
        return ans;
    }

}
