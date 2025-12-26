package geometry;

import java.awt.Color;
import java.awt.Graphics;

public class Donut extends Circle {
	// Donut (krug sa rupom): validacija i contains vode računa da tačke unutar rupe NISU deo oblika;
	// u draw redosled je prilagođen da unutrašnja ivica ostane vidljiva nakon popunjavanja rupe (belo punjenje + inner border).
	
	private int innerRadius;
	
	public Donut() {
		
	}
	
	public Donut(Point center, int radius, int innerRadius) {
		super (center, radius);
		this.innerRadius = innerRadius;
	}
	
	public Donut(Point center, int radius, int innerRadius, boolean selected) {
		this(center, radius, innerRadius);
		setSelected(selected);
	}
	
	public Donut(Point center, int radius, int innerRadius, boolean selected, Color color) {
		this(center, radius, innerRadius, selected);
		this.setColor(color);
	}
	
	public Donut(Point center, int radius, int innerRadius, boolean selected, Color color, Color innerColor) {
		this(center, radius, innerRadius, selected, color);
		this.setInnerColor(innerColor);
	}
	
	@Override
	public int compareTo(Object o) {
		if(o instanceof Donut) {
			return (int) (this.area() - ((Donut)o).area());
		}
		return 0;
	}
	
	@Override
	public void fill(Graphics g) {
		g.setColor(getInnerColor());
		super.fill(g);
		g.setColor(Color.WHITE);
		g.fillOval(this.getCenter().getX()-this.innerRadius+1, this.getCenter().getY()-this.innerRadius+1, this.innerRadius*2-2, this.innerRadius*2-2);
		
	}

	@Override
	public void draw(Graphics g) {
        // Draw outer circle (border + fill of outer area)
        super.draw(g);
        // Recreate hole (white fill) and then draw inner border so it remains visible
        g.setColor(Color.WHITE);
        g.fillOval(this.getCenter().getX()-this.innerRadius+1, this.getCenter().getY()-this.innerRadius+1, this.innerRadius*2-2, this.innerRadius*2-2);
        g.setColor(getColor());
        g.drawOval(this.getCenter().getX()-this.innerRadius, this.getCenter().getY()-this.innerRadius, this.innerRadius*2, this.innerRadius*2);
	}
	
	public double area() {
		return super.area() - innerRadius*innerRadius*Math.PI;
	}
	
	public boolean equals(Object obj) {
		if(obj instanceof Donut) {
			Donut other = (Donut) obj;
			if(this.getCenter().equals(other.getCenter()) && this.getRadius() == other.getRadius() 
					&& this.innerRadius == other.innerRadius) {
				return true;
			}else {
				return false;
			}
		}else {
			return false;
		}
	}
	
	
	public boolean contains(int x, int y) {
		double dFromCenter = this.getCenter().distance(x, y);
		return super.contains(x, y) && dFromCenter > innerRadius;
	}
	
	public boolean contains(Point p) {
		double dFromCenter = this.getCenter().distance(p.getX(), p.getY());
		return super.contains(p.getX(), p.getY()) && dFromCenter > innerRadius;
	}
	
	public int getInnerRadius() {
		return innerRadius;
	}
	public void setInnerRadius(int innerRadius) {
		this.innerRadius = innerRadius;
	}
	
	public String toString() {
		return super.toString() + "Inner Radius=" + innerRadius;
	}

}
