package com.designpatterns.prototype.without;

public class GameClient {

	/*
	 * Key Violations in the Code:
	 * 
	 * 1.) Manual Duplication of Objects:
	 * -New GamePiece instances are manually created for each object. 
	 * -The Prototype Pattern eliminates this by using a clone() method for duplication. 
	 * 
	 * 2.) Tight Coupling with Concrete Classes:
	 * -Directly references the GamePiece constructor. 
	 * -The clone() method allows duplication without knowing the class details. 
	 * 
	 * 3.) Violation of Object Independence:
	 * -Manual recreation risks errors if GamePiece changes (e.g., new properties).
	 * -The prototype pattern ensures consistent and error-free duplication. 
	 * 
	 * 4.) Missed Simplification:
	 * -Implementing clone() in GamePiece and GameBoard simplifies and abstracts duplication logic.
	 */
	 public static void main(String[] args) {
	        
	        GameBoard gameBoard = new GameBoard();
	        // Adding pieces to the original game board.
	        gameBoard.addPiece(new GamePiece("Red", 1));
	        gameBoard.addPiece(new GamePiece("Blue", 3));
	        gameBoard.addPiece(new GamePiece("Green", 7));
	        
	        gameBoard.showBoardState();

	        // Checkpoint this state
	        GameBoard copiedBoard = new GameBoard();

	        // Violation 1: Manual copying of objects
	        // Instead of leveraging the prototype design pattern to clone objects, the code
	        // manually creates a new `GamePiece` instance for each piece in the original board.
	        // This results in redundancy and repetitive code. The prototype pattern allows 
	        // objects to be cloned without knowing their exact class or requiring manual 
	        // construction.
	        for (GamePiece piece : gameBoard.getPieces()) {
	            copiedBoard.addPiece(new GamePiece(piece.getColor(), piece.getPosition()));
	        }

	        // The copied board is printed to show the copied state.
	        System.out.println("Copied Board");
	        copiedBoard.showBoardState();
	    }

}
