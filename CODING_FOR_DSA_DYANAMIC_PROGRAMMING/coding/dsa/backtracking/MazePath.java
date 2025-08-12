package coding.dsa.backtracking;

public class MazePath {

	public static void main(String[] args) {
		
		int row = 3;
		int col = 3;
		System.out.println("numberOfPaths :: " + numberOfPaths(row -1, col -1));
//		printPath(0, 0, row- 1, col - 1, "");
//		System.out.println("allDirectionsPaths :: " + allDirectionsPaths(0, 0, row - 1, col - 1, 0));
		boolean[][] isVisited = new boolean[row][col];
		printAllDirectionsPaths(0, 0, row - 1, col - 1, "", isVisited);
	}
	
	public static int numberOfPaths(int row, int col) {
		if(row == 0 || col == 0) {
			return 1;
		}
         return numberOfPaths(row - 1, col) + numberOfPaths(row, col - 1);
	}
	
	public static void printPath(int i, int j, int row, int col, String path) {
		if(i == row && j == col) {
			System.out.println(path);
			return ;
		}
		
		if(i < row) {
			printPath(i + 1, j, row, col, path + "D");			
		}
		if(j < col) {
			printPath(i, j + 1, row, col, path + "R"); 			
		}
	}
	
	public static int allDirectionsPaths(int i, int j, int row, int col, int ans) {
		if(i == row && j == col) {
			return 0;
		}
		if(i > 0) {
			ans += allDirectionsPaths(i - 1, j, row, col, ans);
		}
		if(j > 0) {
			ans += allDirectionsPaths(i, j - 1, row, col, ans);
		}
		ans += allDirectionsPaths(i + 1, j, row, col, ans);
		ans += allDirectionsPaths(i, j + 1, row, col, ans);
		
		return ans;
	}
	
	public static void printAllDirectionsPaths(int i, int j, int row, int col, String path, boolean[][] isVisited) {
		if(isVisited[i][j]) return;
		if(i == row && j == col) {
			System.out.println(path);
			return;
		}
		
		isVisited[i][j] = true;
		if(j < col) {
			printAllDirectionsPaths(i, j + 1, row, col, path + "R", isVisited); 				
		}
		
		if(i < row) {
			printAllDirectionsPaths(i + 1, j, row, col, path + "D", isVisited); 				
		}
		
		if(j > 0) {
			printAllDirectionsPaths(i, j - 1, row, col, path + "L", isVisited); 				
		}
		
		if(i > 0) {
			printAllDirectionsPaths(i - 1, j, row, col, path + "U", isVisited); 				
		}
		
		isVisited[i][j] = false;
	}

}
