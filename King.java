package ChessPackage;

import java.util.ArrayList;

import javax.swing.ImageIcon;

public class King extends Piece {
	private String name = "king";
	private int pointsWorth = 0;
	
	public King(int rowV, int colV, String teamV){
		super(rowV, colV, teamV, new ImageIcon(teamV.equals("white") ? "Resources/Images/WhiteKing.png" : "Resources/Images/BlackKing.png"));
	}
	
	@Override
	public void toggleMoves(Square[][] squares, ArrayList<Piece> allPieces) {
		String t = "";
		squares[row][col].toggleIsSelected();
		
		for(int i = 0; i < 8; i++) {
			int r = row;
			int c = col;
			
			switch(i) {
			case 0:		//up
				c--;
				if(r >= 0 && r <= 7 && c >= 0 && c <= 7) {		//on board
					if(squares[r][c].getIsFull()) {		//has a piece
						for(int p = 0; p < allPieces.size(); p++) {
							if(allPieces.get(p).getRow() == r && allPieces.get(p).getCol() == c) {
								t = allPieces.get(p).getTeam();
							}
						}
						
						if(team.equals(t)) {
							break;
						}else {		
							squares[r][c].toggleIsSelected();
							break;
						}
					}else {		//has no piece
						squares[r][c].toggleIsSelected();
					}
				}else {		//off board
					break;
				}
				break;
			
			case 1:		//up right
				r--;
				c++;
				if(r >= 0 && r <= 7 && c >= 0 && c <= 7) {		//on board
					if(squares[r][c].getIsFull()) {		//has a piece
						for(int p = 0; p < allPieces.size(); p++) {
							if(allPieces.get(p).getRow() == r && allPieces.get(p).getCol() == c) {
								t = allPieces.get(p).getTeam();
							}
						}
						
						if(team.equals(t)) {
							break;
						}else {		
							squares[r][c].toggleIsSelected();
							break;
						}
					}else {		//has no piece
						squares[r][c].toggleIsSelected();
					}
				}else {		//off board
					break;
				}
				break;
				
			case 2:		//right
				r++;
				if(r >= 0 && r <= 7 && c >= 0 && c <= 7) {		//on board
					if(squares[r][c].getIsFull()) {		//has a piece
						for(int p = 0; p < allPieces.size(); p++) {
							if(allPieces.get(p).getRow() == r && allPieces.get(p).getCol() == c) {
								t = allPieces.get(p).getTeam();
							}
						}
						
						if(team.equals(t)) {
							break;
						}else {		
							squares[r][c].toggleIsSelected();
							break;
						}
					}else {		//has no piece
						squares[r][c].toggleIsSelected();
					}
				}else {		//off board
					break;
				}
				break;
				
			case 3:		//down right
				r++;
				c++;
				if(r >= 0 && r <= 7 && c >= 0 && c <= 7) {		//on board
					if(squares[r][c].getIsFull()) {		//has a piece
						for(int p = 0; p < allPieces.size(); p++) {
							if(allPieces.get(p).getRow() == r && allPieces.get(p).getCol() == c) {
								t = allPieces.get(p).getTeam();
							}
						}
						
						if(team.equals(t)) {
							break;
						}else {		
							squares[r][c].toggleIsSelected();
							break;
						}
					}else {		//has no piece
						squares[r][c].toggleIsSelected();
					}
				}else {		//off board
					break;
				}
				break;
				
			case 4:		//down
				c++;
				if(r >= 0 && r <= 7 && c >= 0 && c <= 7) {		//on board
					if(squares[r][c].getIsFull()) {		//has a piece
						for(int p = 0; p < allPieces.size(); p++) {
							if(allPieces.get(p).getRow() == r && allPieces.get(p).getCol() == c) {
								t = allPieces.get(p).getTeam();
							}
						}
						
						if(team.equals(t)) {
							break;
						}else {		
							squares[r][c].toggleIsSelected();
							break;
						}
					}else {		//has no piece
						squares[r][c].toggleIsSelected();
					}
				}else {		//off board
					break;
				}
				break;
				
			case 5:		//down left
				r++;
				c--;
				if(r >= 0 && r <= 7 && c >= 0 && c <= 7) {		//on board
					if(squares[r][c].getIsFull()) {		//has a piece
						for(int p = 0; p < allPieces.size(); p++) {
							if(allPieces.get(p).getRow() == r && allPieces.get(p).getCol() == c) {
								t = allPieces.get(p).getTeam();
							}
						}
						
						if(team.equals(t)) {
							break;
						}else {		
							squares[r][c].toggleIsSelected();
							break;
						}
					}else {		//has no piece
						squares[r][c].toggleIsSelected();
					}
				}else {		//off board
					break;
				}
				break;
				
			case 6:		//left
				r--;
				if(r >= 0 && r <= 7 && c >= 0 && c <= 7) {		//on board
					if(squares[r][c].getIsFull()) {		//has a piece
						for(int p = 0; p < allPieces.size(); p++) {
							if(allPieces.get(p).getRow() == r && allPieces.get(p).getCol() == c) {
								t = allPieces.get(p).getTeam();
							}
						}
						
						if(team.equals(t)) {
							break;
						}else {		
							squares[r][c].toggleIsSelected();
							break;
						}
					}else {		//has no piece
						squares[r][c].toggleIsSelected();
					}
				}else {		//off board
					break;
				}
				break;
				
			case 7:		//up left
				r--;
				c--;
				if(r >= 0 && r <= 7 && c >= 0 && c <= 7) {		//on board
					if(squares[r][c].getIsFull()) {		//has a piece
						for(int p = 0; p < allPieces.size(); p++) {
							if(allPieces.get(p).getRow() == r && allPieces.get(p).getCol() == c) {
								t = allPieces.get(p).getTeam();
							}
						}
						
						if(team.equals(t)) {
							break;
						}else {		
							squares[r][c].toggleIsSelected();
							break;
						}
					}else {		//has no piece
						squares[r][c].toggleIsSelected();
					}
				}else {		//off board
					break;
				}
				break;
			}
		}
	}
	
	@Override
	public int getPointsWorth() {
		return pointsWorth;
	}
	
	@Override
	public String getName() {
		return name;
	}
}