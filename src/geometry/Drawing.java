package geometry;

import java.awt.Color;
import java.awt.Graphics;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

import javax.swing.JFrame;
import javax.swing.JPanel;

public class Drawing extends JPanel {

	public static void main(String[] args) {//glavni program za testiranje odnosno demonstraciju (program entry point)
		
		JFrame frame = new JFrame("Drawing");//novi okvir
		frame.setSize(800, 600);//veličina okvira
		Drawing drawing = new Drawing();//novi panel za crtanje, to jest kreiranje instance Drawing klase
		frame.getContentPane().add(drawing);//dodavanje panela u okvir
		frame.setVisible(true);//vidljivost okvira
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);//zatvaranje okvira na klik na X

	}//kraj main-a
	
	public void paint(Graphics g) {//override paint metode, jer bi u suprotnom samo pozvala paint metodu iz JPanel klase (JPanel inače samo nacrta blank pozadinu)
		//Pravim instance klasa koje sam prethodno kreirala
		Point p = new Point(50, 50, false, Color.BLUE);//plava tačka sa datim koordinatama koja nije selektovana
		p.draw(g);//crta je (tačku) na panelu
		
		Line l = new Line(new Point(70, 50), new Point(70, 140), true, Color.RED);
		l.draw(g);
		
		Circle c = new Circle(new Point(150, 200), 50, false, Color.WHITE, Color.RED);
		c.draw(g);
		
		Donut d = new Donut(new Point(300, 300), 100, 50, true, Color.CYAN, Color.BLACK);
		d.draw(g);
		 
		//kolokcije za dinamičko retrieve-ovanje i čuvanje objekata, fetch-ovanje vrednosti
		ArrayList<Shape> shapes = new ArrayList<Shape>();//dinamička lista oblika, trnutno prazna []
		shapes.add(p);//0
		shapes.add(l);//1
		shapes.add(d);//2
		shapes.add(2, c);//dodaje krug na indeks poziciju broj 2 i na taj način ga smesta izmedju linije i kruga, te se naredni elementi pomeraju za jednu poziciju desno
		//0  1  2   3
		//p  l	c   d       d se pomerilo za jednu poziciju desno
		
		HashMap<String, Shape> hm = new HashMap<String, Shape>();//key-value parovi
		hm.put("point", p); //{"point" = p}
		System.out.println(hm.get("point"));//uzimamo vrednost tog ključa i prikazaće se onako kako smo override toString
		//Output: (50,50)
		/*
		 public String toString() {
		return "(" + x + "," + y + ")";//način ispisa tačke
	} */
	
		
	}
	   
}
