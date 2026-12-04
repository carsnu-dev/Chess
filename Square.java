package ChessPackage;

import java.awt.Color;
import javax.swing.ImageIcon;
import javax.swing.JButton;

public class Square {
	private final Color color;
	private final int row;
	private final int col;
	private final JButton button;
	private boolean isSelected = false;
	private boolean isFull = false;
	
	public Square(Color colorV, int rowV, int colV, JButton buttonV) {
		color = colorV;
		row = rowV;
		col = colV;
		button = buttonV;
		button.setBackground(color);
	}
	
	public void setIcon(ImageIcon image) {
		button.setIcon(image);
	}
	
	public void toggleIsSelected(){
		if(isSelected){
			isSelected = false;
			button.setBackground(color);
		}else{
			isSelected = true;
			button.setBackground(color.brighter().brighter());
		}
	}
	
	public void toggleIsFull() {
		if(isFull) {
			isFull = false;
		}else {
			isFull = true;
		}
	}
	
	public int getRow() {
		return row;
	}
	
	public int getCol() {
		return col;
	}
	
	public boolean getIsSelected() {
		return isSelected;
	}
	
	public boolean getIsFull() {
		return isFull;
	}
	
	public void setIsSelected(boolean isSelectedV) {
		isSelected = isSelectedV;
	}
	
	public void setIsFull(boolean isFullV) {
		isFull = isFullV;
	}
}