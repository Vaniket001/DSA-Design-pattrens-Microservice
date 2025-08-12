package com.designpatterns.prototype;

public class GameClient {

	 public static void main(String[] args) {
	        
	        GameBoard gameBoard = new GameBoard();
	        // Adding pieces to the original game board.
	        gameBoard.addPiece(new GamePiece("Red", 1));
	        gameBoard.addPiece(new GamePiece("Blue", 3));
	        gameBoard.addPiece(new GamePiece("Green", 7));
	        
	        gameBoard.showBoardState();

	        // Checkpoint this state
	        GameBoard copiedBoard = gameBoard.clone();


	        // The copied board is printed to show the copied state.
	        System.out.println("Copied Board");
	        copiedBoard.showBoardState();

	    }

}
