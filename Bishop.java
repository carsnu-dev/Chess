package ChessPackage;

import java.util.ArrayList;
import javax.swing.ImageIcon;

public class Bishop extends Piece {
	private String name = "bishop";
	private int pointsWorth = 1;

	public Bishop(int rowV, int colV, String teamV) {
		super(rowV, colV, teamV, new ImageIcon(teamV.equals("white") ? "Resources/Images/WhiteBishop.png" : "Resources/Images/BlackBishop.png"));
	}
	
	@Override
	public void toggleMoves(Square[][] squares, ArrayList<Piece> allPieces){
		String t = "";
		squares[row][col].toggleIsSelected();
		
		for(int i = 0; i < 4; i++) {
			int r = row;
			int c = col;
			boolean hitEdge = false;
			
			while(!hitEdge) {
				switch(i) {
				case 0:		//up left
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
					
				case 2:		//down right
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
					
				case 3:		//down left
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