package geometry;

import java.awt.Color;
import java.awt.Graphics;

public abstract class SurfaceShape extends Shape {
	//apstraktna baza za ,,popunjene" oblike to jest Rectangle, Circle, Donut (oni koji mogu imati fill color to jest innerColor)
	//Dodaje tim oblicima unutrašnju boju i fill (Graphics) i contains(Point)
	private Color innerColor;
	
	public abstract void fill(Graphics g);//popuniti bojom unutrašnjost (innerColor)

	public abstract boolean contains(Point p);//Da li je klik miša u okviru oblika? Pomaže panelu da shvati koji objekat da selektuje
	//Taj klik miše registruje panel u okviru mouseClicked

	public Color getInnerColor() {
		return innerColor;
	}

	public void setInnerColor(Color innerColor) {
		this.innerColor = innerColor;
	}
	
	/*Tok klika u programu
	  
	 Kliknem na Canvas
	 Panel proverava sve nacrtane oblike (od poslednjeg do prvog)
	 Svaki oblik je ,,pitan": Da li contains(x,y)
	 Prvi oblik koji odgovori sa "yes"--:biva IZABRAN setSelected(true), ostali su naravno deselektovani
	 Ako je za sve oblike odgovor "no", ništa nije selektovano 
	 
	  */

}
