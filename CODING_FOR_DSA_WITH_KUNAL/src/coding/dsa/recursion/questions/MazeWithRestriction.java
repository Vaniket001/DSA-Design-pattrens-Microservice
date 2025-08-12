package coding.dsa.recursion.questions;

public class MazeWithRestriction {

	public static void main(String[] args) {
		
		boolean board[][] = {
				{true,true,true},
				{true,false,true},
				{true,true,true},
		};
		
		findTotalWaysWithRestriction("", board, 0,0);

	}

	public static void findTotalWaysWithRestriction(String ans, boolean[][] maze, int row, int col) {

		if (row == maze.length-1 && col == maze[0].length-1) {
			System.out.println(ans);
			return;
		}
		
		if(!maze[row][col]) {
			return;
		}

		if (row < maze.length-1) {
			findTotalWaysWithRestriction(ans + "D", maze, row + 1, col);
		}

		if (col < maze[0].length-1) {
			findTotalWaysWithRestriction(ans + "R", maze, row, col + 1);
		}
	}
}
