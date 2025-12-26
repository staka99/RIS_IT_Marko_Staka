package geometry;

import java.awt.Color;
import java.awt.Graphics;

public class Rectangle extends SurfaceShape {//ovo je posebna vrsta površinskih oblika
	
	private Point upperLeftPoint;//izabrana karakteristična tačka za određivanje pozicije pravougaonika
	//na osnovu njene pozicije se određuje pozicija pravougaonika
	private int width;
	private int height;
	
	public Rectangle() {
		
	}
	
	public Rectangle(Point point, int width, int height) {
		this.upperLeftPoint = point;
		this.width = width;
		this.height = height;
	}
	
	public Rectangle(Point upperLeftPoint, int width, int height, boolean selected) {
		this(upperLeftPoint, width, height);
		setSelected(selected);
	}
	
	public Rectangle(Point upperLeftPoint, int width, int height, boolean selected, Color color) {
		this(upperLeftPoint, width, height, selected);
		this.setColor(color);
	}
	
	public Rectangle(Point upperLeftPoint, int width, int height, boolean selected, Color color, Color innerColor) {
		this(upperLeftPoint, width, height, selected, color);
		this.setInnerColor(innerColor);
	}
	
	@Override
	public int compareTo(Object o) {
		if(o instanceof Rectangle) {
			return this.area() - ((Rectangle)o).area();
		}
		return 0;
	}
	
	@Override
	public void moveBy(int byX, int byY) {//pomeranje pravougaonika za zadatu vrednost u x i y pravcu; relativno u odnosu na trenutnu poziciju
		this.upperLeftPoint.moveBy(byX, byY);
	}
	
	@Override
	public void fill(Graphics g) {//popunjavanje pravougaonika unutrašnjom bojom 
		g.setColor(getInnerColor());
		g.fillRect(this.upperLeftPoint.getX()+1, this.upperLeftPoint.getY()+1, this.width-1, this.height-1);
	}

	@Override
	public void draw(Graphics g) {//render-ing pravougaonika, to jest crtanje
		g.setColor(getColor());//outline boja
		g.drawRect(this.upperLeftPoint.getX(), this.upperLeftPoint.getY(), this.width, this.height);
		this.fill(g);//popunjava pravougaonik inner color-om
		
		if(this.isSelected()) {//ako je selektovan, iscrtavaju se plavi kvadratići na uglovima pravougaonika, kao vizualni feedback (potvrda da je pravougaonik uspešno selektovan)
			g.setColor(Color.BLUE);
			g.drawRect(this.upperLeftPoint.getX()-2, this.upperLeftPoint.getY()-2, 4, 4);
			g.drawRect(this.upperLeftPoint.getX()+this.width-2, this.upperLeftPoint.getY()-2, 4, 4);
			g.drawRect(this.upperLeftPoint.getX()-2, this.upperLeftPoint.getY()+this.height-2, 4, 4);
			g.drawRect(this.upperLeftPoint.getX()+this.width-2, this.upperLeftPoint.getY()+this.height-2, 4, 4);
		}
	
	}
	
	public boolean contains(int x, int y) {//da li se tačka sa koordinatama (x,y) nalazi unutar pravougaonika 
		if(this.upperLeftPoint.getX() <= x && this.upperLeftPoint.getY() <= y
				&& x <= this.upperLeftPoint.getX() + this.width &&
				y <= this.upperLeftPoint.getY() + this.height) {
			return true;
		}else {
			return false;
		}		
	}
	
	//ista metoda, razlikuje se samo po tipu parametra
	//ovde se proverava za objekat tipa Point koji se zove p
	public boolean contains(Point p) {//da li se tačka p nalazi unutar pravougaonika 
		//površina važenja jurisdikcije pravougaonika, gde kad se tačka tu nalazi ona se može smatrati delom pravougaonika, određena je gornjom levom tačkom, širinom i visinom
		if(this.upperLeftPoint.getX() <= p.getX() && this.upperLeftPoint.getY() <= p.getY()
				&& p.getX() <= this.upperLeftPoint.getX() + this.width &&
				p.getY() <= this.upperLeftPoint.getY() + this.height) {
			return true;
		}else {
			return false;
		}		
	}
	
	public int area() {//računanje površine pravougaonika
		return this.width * this.height;//P=a*b (odnosno množi se širina i visina)
	}
	
	public boolean equals(Object obj) {//provera jednakosti dva pravougaonika 
		//dva pravougaonika su jednaka, jedino ukoliko sadrže istu gornju levu tačku, istu širinu i istu visinu
		//primera radi, boja ili status selektovanosti ne igraju nikakvu ulogu u jednakosti pravougaonika
		//dakle, gledamo samo stanje objekta, koje je određeno property-jima klase koji su definisani iznad
		if(obj instanceof Rectangle) {
			Rectangle other = (Rectangle) obj;
			if(this.upperLeftPoint.equals(other.upperLeftPoint) && 
					this.width==other.width && this.height==other.height) {
				return true;
			}else
				return false;
		}else
			return false;
	}
	
	public Point getUpperLeftPoint() {
		return upperLeftPoint;
	}
	public void setUpperLeftPoint(Point upperLeftPoint) {
		this.upperLeftPoint = upperLeftPoint;
	}
	public int getWidth() {
		return width;
	}
	public void setWidth(int width) {
		this.width = width;
	}
	public int getHeight() {
		return height;
	}
	public void setHeight(int height) {
		this.height = height;
	}
	
	public String toString() {
		return "Upper Left Point=" + upperLeftPoint + ", width=" + width + ", height=" + height;
	}

	@Override
	public void moveTo(int x, int y) {//opet omogućava pomeranje pravougaonika, ali na apsolutne koordinate
		this.upperLeftPoint.moveTo(x, y);
		//pomera gornju levu tačku pravougaonika na apsolutne koordinate (x,y)
		
	}

	
	
	
}
