package com.project.recurssion;

import java.util.ArrayList;
import java.util.List;

public class ArraysProblems {

	public static void main(String[] args) {
		
		int[] arr = {5,6,12,17,25,29,30,31,52,65};
		
		System.out.println("isArraySorted :: " + isArraySorted(arr));
		
		int[] arr1 = {5,11,34,23,76,35,34,54,34,8,2,43,34};
		System.out.println("linearSearch :: " + linearSearch(arr1, 34, 0));
		
		List<Integer> list  = new ArrayList<>();
		System.out.println("linearAllSearch :: " + linearAllSearch(arr1, 34, 0, list));
		
		System.out.println("linearAllSearch :: " + linearAllSearch(arr1, 34, 0));
	}
	
	public static boolean isArraySorted(int[] arr) {
		return isArraySorted(arr, 0);
	}
	private static boolean isArraySorted(int[] arr, int index) {
		if(index >= arr.length -1) {
			return true;
		}
		return arr[index] < arr[index + 1] ? isArraySorted(arr, ++index) : false;
	}
	
	public static int linearSearch(int[] arr,int target, int index){
		if(index == arr.length) {
			return -1;
		}
		return arr[index] != target ? linearSearch(arr,target, ++index) : index;
	}
	
	public static List<Integer> linearAllSearch(int[] arr, int target, int index, List<Integer> list) {
		if (index == arr.length) {
			return list;
		}
		if (arr[index] == target) {
			list.add(index);
		}
		return linearAllSearch(arr, target, ++index, list);
	}
	
	public static List<Integer> linearAllSearch(int[] arr, int target, int index) {
		List<Integer> list = new ArrayList<Integer>();
		if (index == arr.length) {
			return list;
		}
		if (arr[index] == target) {
			list.add(index);
		}
		list.addAll(linearAllSearch(arr, target, ++index));
		return list;
		
	}

}
