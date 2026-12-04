package ChessPackage;

import java.util.ArrayList;

import javax.swing.ImageIcon;

public class Pawn extends Piece{
	private String name = "pawn";
	private int pointsWorth = 1;
	private boolean isFirstMove = true;
	
	public Pawn(int rowV, int colV, String teamV){
		super(rowV, colV, teamV, new ImageIcon(teamV.equals("white") ? "Resources/Images/WhitePawn.png" : "Resources/Images/BlackPawn.png"));
	}
	
	@Override
	public void toggleMoves(Square[][] squares, ArrayList<Piece> allPieces) {
		String t = team;
		squares[row][col].toggleIsSelected();
		
		
		
		if(t.equals("white")) {
			
			for(int i = 0; i < 5; i++) {
				int r = row;
				int c = col;
				
				switch(i) {
				case 0:		//forward
					r--;
					
					if(r >= 0 && r <= 7 && c >= 0 && c <= 7) {		//on board
						if(squares[r][c].getIsFull()) {
							break;
						}else {		
							squares[r][c].toggleIsSelected();
						}
					}
					break;
					
				case 1:		//double forward
					r -= 2;
					
					if(r >= 0 && r <= 7 && c >= 0 && c <= 7) {		//on board
						if(squares[r][c].getIsFull() || squares[r+1][c].getIsFull()) {
							break;
						}else  if(isFirstMove){	
							squares[r][c].toggleIsSelected();
						}
					}
					break;
					
				case 2:		//up left
					r--;
					c--;
					
					if(r >= 0 && r <= 7 && c >= 0 && c <= 7) {
						if(squares[r][c].getIsFull() ) {
							for(int p = 0; p < allPieces.size(); p++) {
								if(allPieces.get(p).getRow() == r && allPieces.get(p).getCol() == c && allPieces.get(p).getTeam().equals("black")) {
									squares[r][c].toggleIsSelected();
								}
							}
						}
					}
					break;
					
				case 3:		//up right
					r--;
					c++;
					
					if(r >= 0 && r <= 7 && c >= 0 && c <= 7) {
						if(squares[r][c].getIsFull() ) {
							for(int p = 0; p < allPieces.size(); p++) {
								if(allPieces.get(p).getRow() == r && allPieces.get(p).getCol() == c && allPieces.get(p).getTeam().equals("black")) {
									squares[r][c].toggleIsSelected();
								}
							}
						}
					}
					break;
			
				}
			}
			
			
		}else {		//black pawn
			for(int i = 0; i < 4; i++) {
				int r = row;
				int c = col;
				
				switch(i) {
				case 0:		//forward
					r++;
					
					if(r >= 0 && r <= 7 && c >= 0 && c <= 7) {		//on board
						if(squares[r][c].getIsFull()) {
							break;
						}else {	
							squares[r][c].toggleIsSelected();
						}
					}
					break;
					
				case 1:		//double forward
					r += 2;
					
					if(r >= 0 && r <= 7 && c >= 0 && c <= 7) {		//on board
						if(squares[r][c].getIsFull() || squares[r-1][c].getIsFull() && isFirstMove) {
							break;
						}else if(isFirstMove){
							squares[r][c].toggleIsSelected();
						}
					}
					break;
					
				case 2:		//up left
					r++;
					c--;
					
					if(r >= 0 && r <= 7 && c >= 0 && c <= 7) {
						if(squares[r][c].getIsFull() ) {
							for(int p = 0; p < allPieces.size(); p++) {
								if(allPieces.get(p).getRow() == r && allPieces.get(p).getCol() == c && allPieces.get(p).getTeam().equals("white")) {
									squares[r][c].toggleIsSelected();
								}
							}
						}
					}
					break;
					
				case 3:		//up right
					r++;
					c++;
					
					if(r >= 0 && r <= 7 && c >= 0 && c <= 7) {
						if(squares[r][c].getIsFull() ) {
							for(int p = 0; p < allPieces.size(); p++) {
								if(allPieces.get(p).getRow() == r && allPieces.get(p).getCol() == c && allPieces.get(p).getTeam().equals("white")) {
									squares[r][c].toggleIsSelected();
								}
							}
						}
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
	
	@Override
	public void move(int r, int c, Square[][] squares) {
		squares[row][col].setIcon(null);
		squares[row][col].toggleIsFull();
		
		row = r;
		col = c;
		isFirstMove = false;
		
		squares[row][col].setIcon(image);
		if(!squares[row][col].getIsFull()) {
			squares[row][col].toggleIsFull();
		}
	}
}