package ChessPackage;

import java.awt.*;
import java.util.ArrayList;
import javax.swing.*;

public class Chess {
	private static JFrame frame = new JFrame("Chess");
	private static Square[][] squares = new Square[8][8];
	private static ArrayList<Piece> whitePieces = new ArrayList<>();
	private static ArrayList<Piece> blackPieces = new ArrayList<>();
	private static ArrayList<Piece> allPieces = new ArrayList<>();
	private static Player whitePlayer = new Player("white", true);
	private static Player blackPlayer = new Player("black", false);
	private static JLabel blackScoreLabel = new JLabel("Black: 0", SwingConstants.CENTER);
	private static JLabel whiteScoreLabel = new JLabel("White: 0", SwingConstants.CENTER);
	
	public static void main(String[] args) {
		JPanel board = new JPanel(new GridLayout(8, 8));
		
		for(int r = 0; r < 8; r++) {
			for(int c = 0; c < 8; c++) {
				JButton b = makeButton(r, c);
				board.add(b);
				squares[r][c] = makeSquare(r, c, b);
			}
		}
		
		blackScoreLabel.setPreferredSize(new Dimension(640, 30));
		whiteScoreLabel.setPreferredSize(new Dimension(640, 30));
		
		frame.add(blackScoreLabel, BorderLayout.NORTH);
		frame.add(board, BorderLayout.CENTER);
		frame.add(whiteScoreLabel, BorderLayout.SOUTH);
		
		resetGame();
		
		frame.add(board);
		frame.setSize(640, 640);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setSize(640, 700);
		frame.setVisible(true);
	}
	
	private static JButton makeButton (int row, int col) {
		JButton b = new JButton();
		b.setContentAreaFilled(false);
		b.setOpaque(true);
	    b.setBorderPainted(false);
	    b.setFocusPainted(false);
	    b.setRolloverEnabled(false); 
	    b.addActionListener(e -> handleClick(row, col));
	    return b;
	}
	
	private static Square makeSquare(int row, int col, JButton button) {
		Color color;
		if((row + col) % 2 == 0) {
			color = new Color(0, 80, 0);
		}else {
			color = new Color(80, 0, 0);
		}
		Square s = new Square(color, row, col, button);
		return s;
	}
	
	private static void handleClick(int row, int col) {
	    if(whitePlayer.getIsTurn()) {
	        if(searchTeamPiecesByCoords(row, col, "white") == null) {	//empty square/enemy piece
	            if(!whitePlayer.getIsSelected()) {
	                return;
	            }else {		//has piece selected
	                int fromRow = whitePlayer.getSelectedRow();
	                int fromCol = whitePlayer.getSelectedCol();
	                Piece p = searchTeamPiecesByCoords(fromRow, fromCol, "white");

	                if(searchTeamPiecesByCoords(row, col, "black") != null && squares[row][col].getIsSelected()) {
	                    p.toggleMoves(squares, allPieces);
	                    if(destroyPiecesByCoords(row, col, "black")) {		//game won
	                    	whitePlayer.win();
	                    	resetGame();
	                    	return;
	                    }
	                    p.move(row, col, squares);
	                    whitePlayer.toggleSelect(fromRow, fromCol);
	                    swapTurns();
	                }else if(squares[row][col].getIsSelected()) {
	                    p.toggleMoves(squares, allPieces);
	                    p.move(row, col, squares);
	                    whitePlayer.toggleSelect(fromRow, fromCol);
	                    swapTurns();
	                }
	            }
	        }else {		//team piece
	            if(whitePlayer.getIsSelected()) {
	                int oldRow = whitePlayer.getSelectedRow();
	                int oldCol = whitePlayer.getSelectedCol();
	                searchTeamPiecesByCoords(oldRow, oldCol, "white").toggleMoves(squares, allPieces);
	                whitePlayer.toggleSelect(oldRow, oldCol);		

	                if(oldRow != row || oldCol != col) {			
	                    whitePlayer.toggleSelect(row, col);
	                    searchTeamPiecesByCoords(row, col, "white").toggleMoves(squares, allPieces);
	                }
	            }else {
	                whitePlayer.toggleSelect(row, col);
	                searchTeamPiecesByCoords(row, col, "white").toggleMoves(squares, allPieces);
	            }
	        }
	    }else {		//black turn
	        if(searchTeamPiecesByCoords(row, col, "black") == null) {	//empty square/enemy piece
	            if(!blackPlayer.getIsSelected()) {
	                return;
	            }else {		//has piece selected
	                int fromRow = blackPlayer.getSelectedRow();
	                int fromCol = blackPlayer.getSelectedCol();
	                Piece p = searchTeamPiecesByCoords(fromRow, fromCol, "black");

	                if(searchTeamPiecesByCoords(row, col, "white") != null && squares[row][col].getIsSelected()) {
	                    p.toggleMoves(squares, allPieces);
	                    if(destroyPiecesByCoords(row, col, "white")) {		//game won
	                    	blackPlayer.win();
	                    	resetGame();
	                    	return;
	                    }
	                    p.move(row, col, squares);
	                    blackPlayer.toggleSelect(fromRow, fromCol);
	                    swapTurns();
	                }else if(squares[row][col].getIsSelected()) {
	                    p.toggleMoves(squares, allPieces);
	                    p.move(row, col, squares);
	                    blackPlayer.toggleSelect(fromRow, fromCol);
	                    swapTurns();
	                }
	            }
	        }else {		//team piece
	            if(blackPlayer.getIsSelected()) {
	                int oldRow = blackPlayer.getSelectedRow();
	                int oldCol = blackPlayer.getSelectedCol();
	                searchTeamPiecesByCoords(oldRow, oldCol, "black").toggleMoves(squares, allPieces);
	                blackPlayer.toggleSelect(oldRow, oldCol);

	                if(oldRow != row || oldCol != col) {
	                    blackPlayer.toggleSelect(row, col);
	                    searchTeamPiecesByCoords(row, col, "black").toggleMoves(squares, allPieces);
	                }
	            }else {
	                blackPlayer.toggleSelect(row, col);
	                searchTeamPiecesByCoords(row, col, "black").toggleMoves(squares, allPieces);
	            }
	        }
	    }
	    
	    updateScore();
	}
	
	private static void resetGame() {
		whitePieces.clear();
		blackPieces.clear();
		allPieces.clear();
		
		for(int r = 0; r < 8; r++) {
			for(int c = 0; c < 8; c++) {
				squares[r][c].setIcon(null);
				squares[r][c].setIsFull(false);
				squares[r][c].setIsSelected(false);
			}
		}
		
		whitePlayer.unSelect();
		blackPlayer.unSelect();
		
		if(!whitePlayer.getIsTurn()) {
			swapTurns();
		}
		
		for(int c = 0; c < 8; c++) {
			Pawn wPawn = new Pawn(6, c, "white");
			whitePieces.add(wPawn);
			squares[6][c].toggleIsFull();
			Pawn bPawn = new Pawn(1, c, "black");
			blackPieces.add(bPawn);
			squares[1][c].toggleIsFull();
		}
		
		for(int c = 0; c < 8; c += 7) {
			Rook wRook = new Rook(7, c, "white");
			whitePieces.add(wRook);
			squares[7][c].toggleIsFull();
			Rook bRook = new Rook(0, c, "black");
			blackPieces.add(bRook);
			squares[0][c].toggleIsFull();
		}
		
		for(int c = 1; c < 7; c += 5) {
			Knight wKnight = new Knight(7, c, "white");
			whitePieces.add(wKnight);
			squares[7][c].toggleIsFull();
			Knight bKnight = new Knight(0, c, "black");
			blackPieces.add(bKnight);
			squares[0][c].toggleIsFull();
		}
		
		for(int c = 2; c < 6; c += 3) {
			Bishop wBishop = new Bishop(7, c, "white");
			whitePieces.add(wBishop);
			squares[7][c].toggleIsFull();
			Bishop bBishop = new Bishop(0, c, "black");
			blackPieces.add(bBishop);
			squares[0][c].toggleIsFull();
		}
		
		Queen wQueen = new Queen(7, 3, "white");
		whitePieces.add(wQueen);
		squares[7][3].toggleIsFull();
		Queen bQueen = new Queen(0, 3, "black");
		blackPieces.add(bQueen);
		squares[0][3].toggleIsFull();
		
		King wKing = new King(7, 4, "white");
		whitePieces.add(wKing);
		squares[7][4].toggleIsFull();
		King bKing = new King(0, 4, "black");
		blackPieces.add(bKing);
		squares[0][4].toggleIsFull();
		
		allPieces.addAll(whitePieces);
		allPieces.addAll(blackPieces);
		
		drawPieces();
		updateScore();
	}
	
	private static void drawPieces() {
		for(int i = 0; i < whitePieces.size(); i++) {
			squares[whitePieces.get(i).getRow()][whitePieces.get(i).getCol()].setIcon(whitePieces.get(i).getImage());
		}
		
		for(int i = 0; i < blackPieces.size(); i++) {
			squares[blackPieces.get(i).getRow()][blackPieces.get(i).getCol()].setIcon(blackPieces.get(i).getImage());
		}
	}
	
	private static Piece searchTeamPiecesByCoords(int row, int col, String team) {
		if(team.equals("white")) {
			for(int i = 0; i < whitePieces.size(); i++) {
				if(whitePieces.get(i).getRow() == row && whitePieces.get(i).getCol() == col) {
					return whitePieces.get(i);
				}
			}
		}else {
			for(int i = 0; i < blackPieces.size(); i++) {
				if(blackPieces.get(i).getRow() == row && blackPieces.get(i).getCol() == col) {
					return blackPieces.get(i);
				}
			}
		}
		
		return null;
	}
	
	private static boolean destroyPiecesByCoords(int row, int col, String team) {
	    Piece p = searchTeamPiecesByCoords(row, col, team);
	    if(p == null) {
	        return false;
	    }

	    if(team.equals("white")) {
	        whitePieces.remove(p);
	        whitePlayer.removePoints(p.getPointsWorth());
	    }else {
	        blackPieces.remove(p);
	        blackPlayer.removePoints(p.getPointsWorth());
	    }
	    
	    squares[row][col].setIcon(null);
	    allPieces.remove(p);
	    
	    if(p.getName().equals("king")) {
	    	return true;
	    }
	    return false;
	}
	
	private static void swapTurns() {
		whitePlayer.toggleIsTurn();
		blackPlayer.toggleIsTurn();
	}
	
	private static void updateScore() {
		whiteScoreLabel.setText("White: " + whitePlayer.getTotalPoints());
		blackScoreLabel.setText("Black: " + blackPlayer.getTotalPoints());
		
		if(whitePlayer.getWins() > 0 || blackPlayer.getWins() > 0) {
			whiteScoreLabel.setText("White: " + whitePlayer.getTotalPoints() + "     Wins: " + whitePlayer.getWins());
			blackScoreLabel.setText("Black: " + blackPlayer.getTotalPoints() + "     Wins: " + blackPlayer.getWins());
		}
	}
}