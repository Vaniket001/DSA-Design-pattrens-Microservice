package coding.dsa.recursion.questions;

public class MazeForAllPaths {

	public static void main(String[] args) {

		
		boolean board[][] = {
				{true,true,true},
				{true,true,true},
				{true,true,true},
		};
		
		findTotalWaysOfAllDirection("", board, 0, 0);
	}

	public static void findTotalWaysOfAllDirection(String ans, boolean[][] maze, int row, int col) {

		if (row == maze.length-1 && col == maze[0].length-1) {
			System.out.println(ans);
			return;
		}
		
		if(!maze[row][col]) {
			return;
		}
		
		maze[row][col] = false;

		if (row < maze.length-1) {
			findTotalWaysOfAllDirection(ans + "D", maze, row + 1, col);
		}

		if (col < maze[0].length-1) {
			findTotalWaysOfAllDirection(ans + "R", maze, row, col + 1);
		}
		
		if (row > 0) {
			findTotalWaysOfAllDirection(ans + "U", maze, row - 1, col);
		}
		
		if (col > 0) {
			findTotalWaysOfAllDirection(ans + "L", maze, row, col-1);
		}
		
		maze[row][col] = true;
	}
}
