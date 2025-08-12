package coding.dsa.recursion.questions;

import java.util.ArrayList;
import java.util.List;

public class Maze {

	public static void main(String[] args) {

		System.out.println("countTotalWays :: " + countTotalWays(3, 3));

		findTotalWays("", 3, 3);
		
		System.out.println("returnTotalWays :: " + returnTotalWays("",3,3));
		
		System.out.println("returnTotalWaysWithDiagonal :: " + returnTotalWaysWithDiagonal("",3,3));
	}

	public static int countTotalWays(int row, int col) {

		if (row == 1 || col == 1) {
			return 1;
		}

		return countTotalWays(row - 1, col) + countTotalWays(row, col - 1);
	}

	public static void findTotalWays(String ans, int row, int col) {

		if (row == 1 && col == 1) {
			System.out.println(ans);
			return;
		}

		if (row > 1) {
			findTotalWays(ans + "D", row - 1, col);
		}

		if (col > 1) {
			findTotalWays(ans + "R", row, col - 1);
		}
	}

	public static List<String> returnTotalWays(String ans, int row, int col) {

		if (row == 1 && col == 1) {
			List<String> list = new ArrayList<>();
			list.add(ans);
			return list;
		}
		
		List<String> allList = new ArrayList<>();

		if (row > 1) {
			allList.addAll(returnTotalWays(ans + "D", row - 1, col));
		}

		if (col > 1) {
			allList.addAll(returnTotalWays(ans + "R", row, col - 1));
		}
		
		return allList;
	}
	
	public static List<String> returnTotalWaysWithDiagonal(String ans, int row, int col) {

		if (row == 1 && col == 1) {
			List<String> list = new ArrayList<>();
			list.add(ans);
			return list;
		}
		
		List<String> allList = new ArrayList<>();
		
		if (row > 1 && col >1) {
			allList.addAll(returnTotalWaysWithDiagonal(ans + "D", row - 1, col-1));
		}
		

		if (row > 1) {
			allList.addAll(returnTotalWaysWithDiagonal(ans + "V", row - 1, col));
		}

		if (col > 1) {
			allList.addAll(returnTotalWaysWithDiagonal(ans + "H", row, col - 1));
		}
		
		return allList;
	}

}
