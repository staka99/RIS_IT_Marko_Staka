package geometry;

import java.awt.Color;
import java.awt.Graphics;

public abstract class Shape implements Moveable, Comparable { //Comparable interface je ugrađen u Javu putem java.lang
	//nije bilo koja klasa, već apstraktna, za sve oblike koji su drawable/selectable
	//fields aka properties: opis stanja u okviru klase-šablon za svaku kreiranu instancu(objekat)
	//MEĐUTIM sama apstraktna klasa Shape ne može da se instancira 
	/*Sve klase oblika imaju zajedničku osobinu selected i odgovarajuće
	metode pristupa isSelected i setSelected*/
	//na ovaj način eliminišem dupli kod u izvedenim klasama (nema te redundantnosti i manja je šansa da će se napraviti logička greška-nekonzistentnost)
	// DODATNO: draw(Graphics) i contains(x,y) su kontrakti koje svaka izvedena klasa implementira na svoj način.
	// - draw: kako se oblik vizuelno iscrtava na panelu
	// - contains: hit-test (da li je tačka klika unutar oblika), panel koristi za selekciju
	private boolean selected;
	private Color color;
	
	public  Shape() {
		//no-argument prazan konstruktor
	}
	
	public Shape(Color color) {
		this.color = color;
	}
	
	public Shape(Color color, boolean selected) {
		this(color);
		this.selected = selected;
	}
	
	public abstract boolean contains(int x, int y);//zahteva implementaciju u potklasi
	public abstract void draw(Graphics g);//zahteva implementaciju u potklasi
	
	//get-eri i set-eri (za bool je različito jer je to true/false vrednost, pa se koristi isSelected umesto getSelected i setSelected)
	public boolean isSelected() {
		return selected;
	}
	public void setSelected(boolean selected) {
		this.selected = selected;
	}
	public Color getColor() {
		return color;
	}
	public void setColor(Color color) {
		this.color = color;
	}

	/*Mogu da se uoče operacije koje ima svaka izvedena klasa ali se te operacije
	izvršavaju na različite načine
	○ svaki oblik se crta na različit način
	○ određivanje sadržavanja zadate tačke se za svaki oblik određuje na različit način*/
	
	//Dakle, neko osnovne stvari moraju biti implementirani u svakoj potklasi, ali nismo uslovljeni NAČINOM implementacije
}
