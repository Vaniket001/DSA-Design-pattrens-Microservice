package com.project;

public class Test4 {

	public static void main(String[] args) {
		
		System.out.println("reorganizeString :: " + reorganizeString("lovvv"));
	}
	
	public static String reorganizeString(String s) {
        int[] arr = new int['z' -'a' + 1];
        for(char ch : s.toCharArray()){
            arr[ch - 'a']++;
        }
        int maxCount = 0;
        for(int i = 0; i < arr.length; i++){
            if(arr[i] > maxCount){
                maxCount = arr[i];
            }
        }
        if(maxCount > (s.length() + 1) / 2){
            return "";
        }
        char[] carr = new char[s.length()];
        int idx = 0;
        for(int i = 0; i < arr.length; i++){
            while(arr[i] != 0){
            	carr[idx] = (char)(i + 'a');            		
                idx = (idx + 2) % carr.length;
                arr[i]--;
            }
        }
        return new String(carr);
    }

}
