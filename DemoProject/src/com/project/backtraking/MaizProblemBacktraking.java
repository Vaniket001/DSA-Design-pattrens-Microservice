package com.project.backtraking;

public class MaizProblemBacktraking {

	public static void main(String[] args) {
		
		int m = 3;
		int n = 3;
		boolean[][] board = new boolean[m][n];
		
		printAllDirectionsPaths(board, 0, 0, "");
	}
	
	public static void printAllDirectionsPaths(boolean[][] board, int i, int j, String path) {

		if (i == board.length - 1 && j == board[0].length - 1) {
			System.out.println(path);
			return;
		}
		if(board[i][j]) return;
		
		board[i][j] = true;
		
		if (i < board.length - 1) {
			printAllDirectionsPaths(board, i + 1, j, path + "D");
		}
		
		if (i > 0) {
			printAllDirectionsPaths(board, i - 1, j, path + "U");
		}
		if (j < board[0].length -1) {
			printAllDirectionsPaths(board, i, j + 1, path + "R");
		}
		
		if (j > 0) {
			printAllDirectionsPaths(board, i, j - 1, path + "L");
		}
		
		board[i][j] = false;
	}

}
