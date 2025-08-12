package com.project.backtraking;

import java.util.ArrayList;
import java.util.List;

public class MaizProblem {

	public static void main(String[] args) {

		int m = 3;
		int n = 3;

		System.out.println("noOfPaths :: " + noOfPaths(0, 0, m, n));
		printAllPaths(0, 0, m, n, "");

		System.out.println("listAllPaths :: " + listAllPaths(0, 0, m, n, ""));

		System.out.println("listInPlaceAllPaths :: " + listInPlaceAllPaths(0, 0, m, n, "", new ArrayList<>()));

		System.out.println("listAllPathsDigonal :: " + listAllPathsDigonal(0, 0, m, n, ""));
		
		boolean[][] board = {
				{true, true, true},
				{true, false, true},
				{true, true, true}
				};
		
		System.out.println("allPathsRestrictions :: " + allPathsRestrictions(board, 0, 0));
		printAllPathsRestrictions(board, 0, 0, "");
		System.out.println("listAllPathsRestrictions :: " + listAllPathsRestrictions(board, 0, 0, ""));
	}

	public static int noOfPaths(int i, int j, int m, int n) {
		if (i == m - 1 || j == n - 1) {
			return 1;
		}
		return noOfPaths(i + 1, j, m, n) + noOfPaths(i, j + 1, m, n);

	}

	public static void printAllPaths(int i, int j, int m, int n, String path) {

		if (i == m - 1 && j == n - 1) {
			System.out.println(path);
			return;
		}
		if (i < m) {
			printAllPaths(i + 1, j, m, n, path + "D");
		}
		if (j < n) {
			printAllPaths(i, j + 1, m, n, path + "R");
		}
	}

	public static List<String> listAllPaths(int i, int j, int m, int n, String path) {
		List<String> list = new ArrayList<>();
		if (i == m - 1 && j == n - 1) {
			list.add(path);
			return list;
		}
		if (i < m) {
			list.addAll(listAllPaths(i + 1, j, m, n, path + "D"));
		}
		if (j < n) {
			list.addAll(listAllPaths(i, j + 1, m, n, path + "R"));
		}
		return list;
	}

	public static List<String> listInPlaceAllPaths(int i, int j, int m, int n, String path, List<String> ans) {
		if (i == m - 1 && j == n - 1) {
			ans.add(path);
			return ans;
		}
		if (i < m) {
			listInPlaceAllPaths(i + 1, j, m, n, path + "D", ans);
		}
		if (j < n) {
			listInPlaceAllPaths(i, j + 1, m, n, path + "R", ans);
		}
		return ans;
	}

	public static List<String> listAllPathsDigonal(int i, int j, int m, int n, String path) {
		List<String> list = new ArrayList<>();
		if (i == m - 1 && j == n - 1) {
			list.add(path);
			return list;
		}
		if (i < m && j < n) {
			list.addAll(listAllPathsDigonal(i + 1, j + 1, m, n, path + "D"));
		}

		if (i < m) {
			list.addAll(listAllPathsDigonal(i + 1, j, m, n, path + "V"));
		}
		if (j < n) {
			list.addAll(listAllPathsDigonal(i, j + 1, m, n, path + "H"));
		}
		return list;
	}
	
	public static int allPathsRestrictions(boolean[][] maize, int r, int c) {

		if (r == maize.length - 1 || c == maize[0].length - 1) {
			return 1;
		}
		if (!maize[r][c])
			return 0;

		return allPathsRestrictions(maize, r + 1, c) + allPathsRestrictions(maize, r, c + 1);

	}

	public static void printAllPathsRestrictions(boolean[][] maize, int r, int c, String path) {

		if (r == maize.length - 1 && c == maize[0].length -1) {
			System.out.println(path);
			return;
		}
		if(!maize[r][c]) return;
		
		if (r < maize.length - 1) {
			printAllPathsRestrictions(maize, r + 1, c, path + "D");
		}
		if (c < maize[0].length - 1) {
			printAllPathsRestrictions(maize, r, c + 1, path + "R");
		}
	}
	
	public static List<String> listAllPathsRestrictions(boolean[][] maize, int r, int c, String path) {
		List<String> list = new ArrayList<>();
		if (r == maize.length - 1 && c == maize[0].length -1) {
			list.add(path);
			return list;
		}
		if(!maize[r][c]) return new ArrayList<>();
		
		if (r < maize.length - 1) {
			list.addAll(listAllPathsRestrictions(maize, r + 1, c, path + "D"));
		}
		if (c < maize[0].length - 1) {
			list.addAll(listAllPathsRestrictions(maize, r, c + 1, path + "R"));
		}
		return list;
	}

}
