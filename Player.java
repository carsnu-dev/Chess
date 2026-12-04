package ChessPackage;

public class Player {
	private String team = "";
	private int totalPoints = 39;
	private int wins = 0;
	private int selectedRow;
	private int selectedCol;
	private boolean isSelected = false;
	private boolean isTurn;
	
	public Player(String teamV, boolean isTurnV){
		team = teamV;
		isTurn = isTurnV;
	}
	
	public String getTeam() {
		return team;
	}
	
	public boolean getIsSelected() {
		return isSelected;
	}
	
	public int getTotalPoints() {
		return totalPoints;
	}
	
	public boolean getIsTurn() {
		return isTurn;
	}
	
	public int getSelectedRow() {
		return selectedRow;
	}
	 
	public int getSelectedCol() {
		return selectedCol;
	}
	
	public int getWins() {
		return wins;
	}
	
	public void toggleSelect(int row, int col) {
		if(isSelected) {
			isSelected = false;
		}else {
			isSelected = true;
			selectedRow = row;
			selectedCol = col;
		}
	}
	
	public void toggleIsTurn() {
		if(isTurn) {
			isTurn = false;
		}else {
			isTurn = true;
		}
	}
	
	public void removePoints(int num) {
		totalPoints -= num;
	}
	
	public void win() {
		wins++;
	}
	
	public void unSelect() {
		isSelected = false;
	}
}