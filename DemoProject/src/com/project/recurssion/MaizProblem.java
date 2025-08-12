package com.project.recurssion;

import java.util.ArrayList;
import java.util.List;

public class MaizProblem {

	public static void main(String[] args) {
		
		boolean[][] board = {
				{true,true,true},
				{true, true, true},
				{true,true,true}
				};
		printPathsWithObstacle("",board, board.length - 1, board[0].length - 1);
		System.out.println("printPathsWithObstacleList:: " + printPathsWithObstacleList("",board, board.length - 1, board[0].length - 1));
		System.out.println("listOfAlldirectionPathBacktraking :: " + listOfAlldirectionPathBacktraking("",board, board.length - 1, board[0].length -1));
		System.out.println("listOfAllDirectionPathsBacktracking :: " + listOfAllDirectionPathsBacktracking("", board, 2, 2));
		int row = 3;
		int col = 3;
		
		System.out.println("countPaths :: "  + countPaths(row - 1, col -1));
		System.out.println("listOfAllPaths :: " + listOfAllPaths("", row - 1, col - 1));
		System.out.println("listOfAllPathsIncludesDiagonal :: " + listOfAllPathsIncludesDiagonal("", row - 1, col - 1));
		printPaths("", row - 1, col - 1);

	}
	
	public static int countPaths(int r, int c) {
		if(r == 0 || c == 0) {
			return 1;
		}
		return countPaths(r - 1, c) + countPaths(r, c - 1);
	}
	
	public static void printPaths(String ans, int r, int c) {
		if(r == 0 && c == 0) {
			System.out.println(ans);			
			return;
		}
		if(r > 0) {
			printPaths(ans + "D", r - 1, c);			
		}
		if(c > 0) {
			printPaths(ans + "R", r, c - 1);			
		}
	}
	
	public static void printPathsWithObstacle(String ans,boolean[][] maze, int r, int c) {
		if(r == 0 && c == 0) {
			System.out.println(ans);			
			return;
		}
		if(!maze[r][c]) {
			return;
		}
		if(r > 0) {
			printPathsWithObstacle(ans + "D",maze, r - 1, c);			
		}
		if(c > 0) {
			printPathsWithObstacle(ans + "R",maze, r, c - 1);			
		}
	}
	public static List<String> printPathsWithObstacleList(String ans,boolean[][] maze, int r, int c) {
		List<String> list = new ArrayList<>();
		if(r == 0 && c == 0) {
			list.add(ans);			
			return list;
		}
		if(!maze[r][c]) {
			return new ArrayList<>();
		}
		if(r > 0) {
			list.addAll(printPathsWithObstacleList(ans + "D",maze, r - 1, c));			
		}
		if(c > 0) {
			list.addAll(printPathsWithObstacleList(ans + "R",maze, r, c - 1));			
		}
		return list;
	}
	
	public static List<String> listOfAllPaths(String ans, int r, int c) {
		List<String> list = new ArrayList<>();
		if(r == 0 && c == 0) {
			list.add(ans);			
			return list;
		}
		if(r > 0) {
			list.addAll(listOfAllPaths(ans + "D", r - 1, c));			
		}
		if(c > 0) {
			list.addAll(listOfAllPaths(ans + "R", r, c - 1));			
		}
		return list;
	}
	
	public static List<String> listOfAllPathsIncludesDiagonal(String ans, int r, int c) {
		List<String> list = new ArrayList<>();
		if(r == 0 && c == 0) {
			list.add(ans);			
			return list;
		}
		if(r > 0) {
			list.addAll(listOfAllPathsIncludesDiagonal(ans + "D", r - 1, c));			
		}
		if(c > 0) {
			list.addAll(listOfAllPathsIncludesDiagonal(ans + "R", r, c - 1));			
		}
		if(r > 0 && c > 0) {
			list.addAll(listOfAllPathsIncludesDiagonal(ans + "d", r - 1, c - 1));
		}
		return list;
	}
	
	public static List<String> listOfAlldirectionPathBacktraking(String ans, boolean[][] maze, int r, int c){
		List<String> list = new ArrayList<>();
		if(r == 0 && c == 0) {
			list.add(ans);
			return list;
		}
		
		if(!maze[r][c]) {
			return list;
		}
		
		maze[r][c] = false;
		if(r > 0) {
		list.addAll(listOfAlldirectionPathBacktraking(ans + "D", maze, r - 1, c));
		}
		
		if(c > 0) {
		list.addAll(listOfAlldirectionPathBacktraking(ans + "R", maze, r, c - 1));
		}
		
		if(r < maze.length -1) {
		list.addAll(listOfAlldirectionPathBacktraking(ans + "U", maze, r + 1, c));
		}
		
		if(c < maze[0].length -1) {
		list.addAll(listOfAlldirectionPathBacktraking(ans + "L", maze, r, c + 1));
		}
		
		maze[r][c] = true;
		
		return list;
	}
	
	public static List<String> listOfAllDirectionPathsBacktracking(String path, boolean[][] maze, int r, int c) {
	    List<String> result = new ArrayList<>();
	    
	    // Base case: reach top-left corner (0,0)
	    if (r == 0 && c == 0) {
	        result.add(path);
	        return result;
	    }
	    
	    // If cell is blocked or visited
	    if (!maze[r][c]) {
	        return result;
	    }
	    
	    // Mark as visited
	    maze[r][c] = false;
	    
	    // Move Up (r-1)
	    if (r > 0) {
	        result.addAll(listOfAllDirectionPathsBacktracking(path + "D", maze, r - 1, c));
	    }
	    
	    // Move Left (c-1)
	    if (c > 0) {
	        result.addAll(listOfAllDirectionPathsBacktracking(path + "R", maze, r, c - 1));
	    }
	    
	    // Move Down (r+1)
	    if (r < maze.length - 1) {
	        result.addAll(listOfAllDirectionPathsBacktracking(path + "U", maze, r + 1, c));
	    }
	    
	    // Move Right (c+1)
	    if (c < maze[0].length - 1) {
	        result.addAll(listOfAllDirectionPathsBacktracking(path + "L", maze, r, c + 1));
	    }
	    
	    // Backtrack
	    maze[r][c] = true;
	    
	    return result;
	}

}
