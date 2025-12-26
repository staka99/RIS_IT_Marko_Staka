package geometry;

import java.awt.Color;
import java.awt.Graphics;

public class Circle extends SurfaceShape {
	
	private Point center;//centar kruga objekat tipa Point (tačka, naravno sa svojim koordinatama)
	private int radius;//prečnik kruga 
	
	public Circle() {
		//prazan default konstruktor, klasika
	}
	
	public Circle(Point center, int radius) { //nisam morala navoditi super() jer se podrazumeva
		this.center = center;
		this.radius = radius;
	}
	
	public Circle(Point center, int radius, boolean selected) {
		this(center, radius);
		setSelected(selected);
	}
	
	public Circle(Point center, int radius, boolean selected, Color color) {
		this(center, radius, selected);
		this.setColor(color);
	}
	
	public Circle(Point center, int radius, boolean selected, Color color, Color innerColor) {
		this(center, radius, selected, color);
		this.setInnerColor(innerColor);
	}
	
	@Override
	public int compareTo(Object o) { //poređenje krugova po površini po opadajućem poretku (kao i za ostale oblike kao što je recimo pravougaonik)
		if(o instanceof Circle) {
			// Sortiranje po opadajućem redosledu na osnovu površine
			return (int) (((Circle)o).area() - this.area());
		}
		return 0;
	}

	
	@Override
	public void moveBy(int byX, int byY) {
		this.center.moveBy(byX, byY);
		
	}
	
	@Override
	public void fill(Graphics g) {//popunjavanje kruga unutrašnjom bojom 
		g.setColor(getInnerColor());
		g.fillOval(this.center.getX()-this.radius+1, this.center.getY()-this.radius+1, this.radius*2-2, this.radius*2-2);
		
	}

	@Override
	public void draw(Graphics g) {//render-ing kruga, to jest crtanje
		g.setColor(getColor());
		g.drawOval(this.center.getX()-this.radius, this.center.getY()-this.radius, this.radius*2, this.radius*2);
		this.fill(g);
		
		if(this.isSelected()) {
			g.setColor(Color.blue);//boja za selektovani oblik je plava (kao i kod ostalih oblika)
			g.drawRect(this.center.getX()-2, this.center.getY()-2, 4, 4);
			g.drawRect(this.center.getX()-this.radius-2, this.center.getY()-2, 4, 4);
			g.drawRect(this.center.getX()+this.radius-2, this.center.getY()-2, 4, 4);
			g.drawRect(this.center.getX()-2, this.center.getY()-this.radius-2, 4, 4);
			g.drawRect(this.center.getX()-2, this.center.getY()+this.radius-2, 4, 4);
			
		}
	}
	
	public boolean contains(int x, int y) {
		return this.center.distance(x, y) <= this.radius;
	}
	
	
	public boolean contains(Point p) {
		return this.center.distance(p.getX(), p.getY()) <= this.radius;
	}
	
	public double area() {
		return radius * radius * Math.PI;//površina kruga je pi*r^2
	}
	
	public boolean equals(Object obj) {//poređenje dva kruga (centar i radius) su isti
		if(obj instanceof Circle) {
			Circle other = (Circle) obj;
			if(this.center.equals(other.center) && this.radius == other.radius) {
				return true;
			}else
				return false;
		}else
			return false;
	}
	
	

	public Point getCenter() {
		return center;
	}

	public void setCenter(Point center) {
		this.center = center;
	}

	public int getRadius() {
		return radius;
	}

	public void setRadius(int radius) throws Exception {
		if(radius <= 0) {
			throw new Exception("Radius must be greater than zero!");
		}
		this.radius = radius;
		
	}

	
	public String toString() {
		return "Center=" + center + ", Radius=" + radius;
	}

	@Override
	public void moveTo(int x, int y) {//centar je postavljen na nove apsolutne koordinate (x,y)
		this.center.moveTo(x, y);
		
	}

	
	
}
