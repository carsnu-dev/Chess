package ChessPackage;

import java.util.ArrayList;
import javax.swing.ImageIcon;

public abstract class Piece {
	int row;
	int col;
	String team = "";
	ImageIcon image;
	
	Piece(int rowV, int colV, String teamV, ImageIcon imageV) {
		row = rowV;
		col = colV;
		team = teamV;
		image = imageV;
	}
	
	public void move(int r, int c, Square[][] squares) {
		squares[row][col].setIcon(null);
		squares[row][col].toggleIsFull();
		
		row = r;
		col = c;
		
		squares[row][col].setIcon(image);
		if(!squares[row][col].getIsFull()) {
			squares[row][col].toggleIsFull();
		}
	}
	
	public abstract void toggleMoves(Square[][] squares, ArrayList<Piece> allPieces);
	
	public abstract int getPointsWorth();
	
	public abstract String getName();
	
	public int getRow() {
		return row;
	}
	
	public int getCol(){
		return col;
	}
	
	public String getTeam() {
		return team;
	}
	
	public ImageIcon getImage() {
		return image;
	}
}