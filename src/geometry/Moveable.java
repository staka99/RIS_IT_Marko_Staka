package geometry;

public interface Moveable {//ovo je user-generated interface, dok je Comparable built-in (java.lang)
	//Ovo je interface koji definiše API-je za kretanje (moveBy, moveTo)
	//Svi oblici koriste ovaj interface da bi se mogli kretati (repozicionirati)
	//Znam da će svi oblici koristiti, jer Shape parent klasa implement-uje Moveable, a Shape extend-uju Point, Line, Rectangle, Circle, Donut...
	//Dakle, ako parent klasa implemetuje neki interface, automatski će linijom nasledstva sve child klase takođe implement-ovati isti interface 
	//Implementacija može biti različita, ali svaki oblik koji treba da se repozicionira mora da obezbedi istu (kod nas je to sve što je OBLIK to jest svaki oblik)
	public abstract void moveBy(int byX, int byY);
	void moveTo(int x, int y);
	
	/*
	 * ● Komponenta kojoj su sve metode javne i apstraktne
			○ izostavljaju se modifikatori public abstract jer se podrazumevaju
	● Može da ima promenljive koje su javne statičke konstante
	● Klase implementiraju interfejse
	● Jedna klasa može da implementira više interfejsa
	● Klase koje implementiraju interfejs ali ne implementiraju sve metode moraju biti
	deklarisane kao apstraktne
	*/

}
