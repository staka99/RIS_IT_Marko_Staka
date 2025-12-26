package geometry;

import java.awt.Color;//boja
import java.awt.Graphics;//alati za crtanje

public class Point extends Shape {//Moveable, drawable, selectable, jer nasleđuje apstraktnu klasu Shape
	
	private int x;//koordinate tačke
	private int y;//koordinate tačke	
	public Point() {
		//prazan konstruktor
	}
	
	public Point(int x, int y) {
		this.x = x;
		this.y = y;
	}
	
	public Point(int x, int y, boolean selected) {
		this(x, y);
		setSelected(selected);	
	}
	
	public Point(int x, int y, boolean selected, Color color) {//konstruktor koji takođe sadrži boju okvira, to jest border-a
		this(x, y, selected);
		this.setColor(color);
	}
	
	@Override
	public int compareTo(Object o) {//računa udaljenost od origin-a da bi se tačke kasnije mogle sortirati na osnovu udaljenosti od origin-a
		if(o instanceof Point) {
			Point origin = new Point(0, 0);
			return (int) (this.distance(origin.getX(), origin.getY()) - ((Point) o).distance(origin.getX(), origin.getY()));
		}
		return 0;
	}

	
	@Override
	public void moveBy(int byX, int byY) {//pomeranje tačaka za X i Y (po koordinatama)
		this.x = this.x + byX;
		this.y = this.y + byY;
		
	}
	
	public void draw(Graphics g) {
		g.setColor(getColor());
		g.drawLine(this.x-2, this.y, this.x+2, this.y);
		g.drawLine(this.x, this.y-2, this.x, this.y+2);
		
		if(this.isSelected()) { //iscrtava + na (x,y) u trenutnoj boji i ukoliko je selectovano crta mali plavi pravougaonik okolo
			g.setColor(Color.BLUE);
			g.drawRect(this.x-2, this.y-2, 4, 4);
		}
	}
	
	public boolean contains(int x, int y) {
		if(this.distance(x, y) <=2) {//click-hit test; sve do 2 px se računa kao "hit-ovano" 
			return true;
		}else {
			return false;
		}
	}
	
	public double distance(int x2, int y2) { //udaljenost od neke druge koordinate
		double dx = this.x - x2;
		double dy = this.y - y2;
		double d = Math.sqrt(dx*dx + dy*dy);
		return d;
	}
	
	public boolean equals(Object obj) {//dve tačke su jednake jedino ukoliko su im i x i y jednaki (konjukcija)
		if(obj instanceof Point) {
			Point other = (Point) obj;
			if(this.x == other.x && this.y == other.y)
				return true;
			else
				return false;
		}else
			return false;
	}
	
	public int getX() {
		return this.x;
	}
	public void setX(int x) {
		this.x = x;
	}
	
	public int getY() {
		return this.y;
	}
	public void setY(int y) {
		this.y = y;
	}
	
	
	public String toString() {
		return "(" + x + "," + y + ")";//način ispisa tačke
	}

	@Override
	public void moveTo(int x, int y) {//pozicionira tačku tačno na poziciju (x,y)
		this.x = x;
		this.y = y;
		
	}


}
