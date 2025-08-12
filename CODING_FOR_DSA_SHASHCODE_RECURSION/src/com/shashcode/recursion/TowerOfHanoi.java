package com.shashcode.recursion;

/*Problem Statement:
1.) You are given n disks and three rods named Source (A), Auxiliary (B), and Destination (C). 
The objective is to move all the disks from the Source rod to the Destination rod following these rules:
2.) Only one disk can be moved at a time.
3.) A larger disk cannot be placed on top of a smaller disk.
4.) You may only move the topmost disk from a rod.
Write a recursive Java function to print the sequence of moves required to solve the Tower of Hanoi problem for n disks.
*/
public class TowerOfHanoi {
	
	static int moveCounts = 0;

	public static void main(String[] args) {

		solveTowerOfHanoi(3,'A','B','C');
		System.out.println("moveCounts :: " + moveCounts);
	}
	
	public static void solveTowerOfHanoi(int n, char source, char auxiliary, char destination) {
		if(n ==0) {
			return;
		}
		solveTowerOfHanoi(n-1,source,destination,auxiliary);
		
		moveCounts++;
		System.out.println("Move disk " + n + " from " + source + " to " + destination);
		solveTowerOfHanoi(n-1,auxiliary,source,destination);
	}

}
