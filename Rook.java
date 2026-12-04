package ChessPackage;

import java.util.ArrayList;

import javax.swing.ImageIcon;

public class Rook extends Piece {
	private String name = "rook";
	private int pointsWorth = 5;
	
	public Rook(int rowV, int colV, String teamV){
		super(rowV, colV, teamV, new ImageIcon(teamV.equals("white") ? "Resources/Images/WhiteRook.png" : "Resources/Images/BlackRook.png"));
	}
	
	@Override
	public void toggleMoves(Square[][] squares, ArrayList<Piece> allPieces) {
		String t = "";
		squares[row][col].toggleIsSelected();
		
		for(int i = 0; i < 4; i++) {
			int r = row;
			int c = col;
			boolean hitEdge = false;
			
			while(!hitEdge) {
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
								hitEdge = true;
							}else {		
								squares[r][c].toggleIsSelected();
								hitEdge = true;
							}
						}else {		//has no piece
							squares[r][c].toggleIsSelected();
						}
					}else {		//off board
						hitEdge = true;
					}
					break;
					
				case 1:		//right
					r++;
					if(r >= 0 && r <= 7 && c >= 0 && c <= 7) {		//on board
						if(squares[r][c].getIsFull()) {		//has a piece
							for(int p = 0; p < allPieces.size(); p++) {
								if(allPieces.get(p).getRow() == r && allPieces.get(p).getCol() == c) {
									t = allPieces.get(p).getTeam();
								}
							}
							
							if(team.equals(t)) {
								hitEdge = true;
							}else {		
								squares[r][c].toggleIsSelected();
								hitEdge = true;
							}
						}else {		//has no piece
							squares[r][c].toggleIsSelected();
						}
					}else {		//off board
						hitEdge = true;
					}
					break;
					
				case 2:		//down
					c++;
					if(r >= 0 && r <= 7 && c >= 0 && c <= 7) {		//on board
						if(squares[r][c].getIsFull()) {		//has a piece
							for(int p = 0; p < allPieces.size(); p++) {
								if(allPieces.get(p).getRow() == r && allPieces.get(p).getCol() == c) {
									t = allPieces.get(p).getTeam();
								}
							}
							
							if(team.equals(t)) {
								hitEdge = true;
							}else {		
								squares[r][c].toggleIsSelected();
								hitEdge = true;
							}
						}else {		//has no piece
							squares[r][c].toggleIsSelected();
						}
					}else {		//off board
						hitEdge = true;
					}
					break;
					
				case 3:		//left
					r--;
					if(r >= 0 && r <= 7 && c >= 0 && c <= 7) {		//on board
						if(squares[r][c].getIsFull()) {		//has a piece
							for(int p = 0; p < allPieces.size(); p++) {
								if(allPieces.get(p).getRow() == r && allPieces.get(p).getCol() == c) {
									t = allPieces.get(p).getTeam();
								}
							}
							
							if(team.equals(t)) {
								hitEdge = true;
							}else {		
								squares[r][c].toggleIsSelected();
								hitEdge = true;
							}
						}else {		//has no piece
							squares[r][c].toggleIsSelected();
						}
					}else {		//off board
						hitEdge = true;
					}
					break;
				}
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