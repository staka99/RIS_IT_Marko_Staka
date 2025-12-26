package drawing;

import geometry.Circle;
import geometry.Donut;
import geometry.Line;
import geometry.Point;
import geometry.Rectangle;
import geometry.Shape;

import javax.swing.JOptionPane;
import javax.swing.JPanel;

import java.awt.Graphics;
import java.awt.Color;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.util.ArrayList;
import java.util.Iterator;

public class PnlDrawing extends JPanel implements MouseListener {
	// Panel za crtanje: čuva listu oblika, crta ih i obrađuje klikove (kreiranje, selekcija, izmena, brisanje).
	// TOK KORIŠĆENJA (primer pravougaonika):
	// 1) U FrmDrawing korisnik klikne "Rectangle" dugme -> setDrawingMode(4)
	// 2) Korisnik klikne na panel (ovde) da definiše gornju levu tačku
	// 3) Otvara se DlgRectangle (modalan), unose se širina/visina i boje
	// 4) Ako je unos ispravan (width>0 && height>0), kreira se Rectangle i dodaje u listu shapes
	// 5) Poziva se repaint() i rectangle se iscrta u paintComponent
	// SELEKCIJA: U Select režimu (7) klik na panel proverava koji je poslednji nacrtani oblik pod klikom (contains)
	// MODIFIKACIJA: Dugme Modify otvara odgovarajući Dlg* sa popunjenim podacima; nakon OK ažuriraju se vrednosti
	// BRISANJE: Dugme Delete traži potvrdu, i ako YES uklanja selektovani oblik iz liste, pa repaint.

    private static final long serialVersionUID = 1L;
    private ArrayList<Shape> shapes = new ArrayList<>();
    private Shape selectedShape;
    private FrmDrawing frame;
    
    // Drawing modes
    private int currentMode = 0; // 0: None, 1: Point, 2: Line (first click), 3: Line (second click), 4: Rectangle, 5: Circle, 6: Donut, 7: Select
    private Point startPointForLine;
    
    public PnlDrawing() {
        addMouseListener(this);
    }

    public PnlDrawing(FrmDrawing frame) {
        this();
        this.frame = frame;
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        // Svaki oblik zna kako da se iscrta preko metode draw(g)
        for (Shape shape : shapes) {
            shape.draw(g);
        }
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        Point clickPoint = new Point(e.getX(), e.getY());

        if (currentMode == 7) { // Select mode
            Shape clickedOnShape = null;
            // Iterate backwards to select the last drawn object if multiple overlap
            for (int i = shapes.size() - 1; i >= 0; i--) {
                if (shapes.get(i).contains(e.getX(), e.getY())) {
                    clickedOnShape = shapes.get(i);
                    break;
                }
            }

            // Desekcija starog selektovanog ako postoji
            if (selectedShape != null) {
                selectedShape.setSelected(false);
            }

            // Ako smo kliknuli na neki oblik -> selektuj ga i uključi Modify/Delete
            if (clickedOnShape != null) {
                clickedOnShape.setSelected(true);
                selectedShape = clickedOnShape;
                frame.getBtnModify().setEnabled(true);
                frame.getBtnDelete().setEnabled(true);
            } else {
                // Ako nismo kliknuli na oblik -> nema selekcije, isključi dugmad
                selectedShape = null;
                frame.getBtnModify().setEnabled(false);
                frame.getBtnDelete().setEnabled(false);
            }
            repaint();
        } else if (currentMode == 1) { // Point
            // Kreiranje tačke direktno na mestu klika
            Point p = new Point(e.getX(), e.getY(), false, Color.BLACK);
            shapes.add(p);
            repaint();
        } else if (currentMode == 2) { // Line - first click
            // Prvi klik postavlja početnu tačku linije
            startPointForLine = clickPoint;
            currentMode = 3; // Switch to second click mode for line
        } else if (currentMode == 3) { // Line - second click
            // Drugi klik postavlja krajnju tačku linije
            Line l = new Line(startPointForLine, clickPoint, false, Color.BLACK);
            shapes.add(l);
            startPointForLine = null;
            currentMode = 2; // Reset to first click mode for next line
            repaint();
        } else if (currentMode == 4) { // Rectangle
            // Pravougaonik: klik na panel -> otvaranje DlgRectangle za unos širine/visine i boja
            DlgRectangle dialog = new DlgRectangle();
            dialog.setVisible(true);
            if (dialog.isConfirmed()) {
                try {
                    int width = Integer.parseInt(dialog.getTxtWidth().getText());
                    int height = Integer.parseInt(dialog.getTxtHeight().getText());
                    if (width <= 0 || height <= 0) {
                        JOptionPane.showMessageDialog(this, "Width and height must be greater than zero!", "Input Error", JOptionPane.ERROR_MESSAGE);
                    } else {
                        Rectangle r = new Rectangle(clickPoint, width, height, false, dialog.getBtnColor().getBackground(), dialog.getBtnInnerColor().getBackground());
                        shapes.add(r);
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(this, "Invalid input. Please enter numbers for width and height.", "Input Error", JOptionPane.ERROR_MESSAGE);
                }
            }
            repaint();
        } else if (currentMode == 5) { // Circle
            // Krug: klik na panel -> DlgCircle za unos poluprečnika i boja
            DlgCircle dialog = new DlgCircle();
            dialog.setVisible(true);
            if (dialog.isConfirmed()) {
                try {
                    int radius = Integer.parseInt(dialog.getTxtRadius().getText());
                    if (radius <= 0) {
                        JOptionPane.showMessageDialog(this, "Radius must be greater than zero!", "Input Error", JOptionPane.ERROR_MESSAGE);
                    } else {
                        Circle c = new Circle(clickPoint, radius, false, dialog.getBtnColor().getBackground(), dialog.getBtnInnerColor().getBackground());
                        shapes.add(c);
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(this, "Invalid input. Please enter a number for radius.", "Input Error", JOptionPane.ERROR_MESSAGE);
                }
            }
            repaint();
        } else if (currentMode == 6) { // Donut
            // Donut: klik -> DlgDonut za unos spoljašnjeg i unutrašnjeg poluprečnika i boja
            DlgDonut dialog = new DlgDonut();
            dialog.setVisible(true);
            if (dialog.isConfirmed()) {
                try {
                    int radius = Integer.parseInt(dialog.getTxtRadius().getText());
                    int innerRadius = Integer.parseInt(dialog.getTxtInnerRadius().getText());
                    if (radius <= 0 || innerRadius <= 0 || innerRadius >= radius) {
                        JOptionPane.showMessageDialog(this, "Radius and inner radius must be greater than zero, and inner radius must be less than radius!", "Input Error", JOptionPane.ERROR_MESSAGE);
                    }
                    else {
                        Donut d = new Donut(clickPoint, radius, innerRadius, false, dialog.getBtnColor().getBackground(), dialog.getBtnInnerColor().getBackground());
                        shapes.add(d);
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(this, "Invalid input. Please enter numbers for radius and inner radius.", "Input Error", JOptionPane.ERROR_MESSAGE);
                }
            }
            repaint();
        }
    }

    public void modifySelectedShape() {
        if (selectedShape == null) {
            JOptionPane.showMessageDialog(this, "No shape selected for modification.", "Information", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        // Otvara se odgovarajući dijalog u kome su vrednosti već popunjene.
        // Nakon potvrde (OK), vrednosti se čitaju iz dijaloga i primenjuju na objekat.
        if (selectedShape instanceof Point) {
            Point p = (Point) selectedShape;
            DlgPoint dialog = new DlgPoint();
            dialog.setPoint(p);
            dialog.setVisible(true);
            if (dialog.isConfirmed()) {
                p.setX(Integer.parseInt(dialog.getTxtX().getText()));
                p.setY(Integer.parseInt(dialog.getTxtY().getText()));
                p.setColor(dialog.getBtnColor().getBackground());
            }
        } else if (selectedShape instanceof Line) {
            Line l = (Line) selectedShape;
            DlgLine dialog = new DlgLine();
            dialog.setLine(l);
            dialog.setVisible(true);
            if (dialog.isConfirmed()) {
                l.getStartPoint().setX(Integer.parseInt(dialog.getTxtStartX().getText()));
                l.getStartPoint().setY(Integer.parseInt(dialog.getTxtStartY().getText()));
                l.getEndPoint().setX(Integer.parseInt(dialog.getTxtEndX().getText()));
                l.getEndPoint().setY(Integer.parseInt(dialog.getTxtEndY().getText()));
                l.setColor(dialog.getBtnColor().getBackground());
            }
        } else if (selectedShape instanceof Rectangle) {
            Rectangle r = (Rectangle) selectedShape;
            DlgRectangle dialog = new DlgRectangle();
            dialog.setRectangle(r);
            dialog.setVisible(true);
            if (dialog.isConfirmed()) {
                try {
                    int newX = Integer.parseInt(dialog.getTxtX().getText());
                    int newY = Integer.parseInt(dialog.getTxtY().getText());
                    int newWidth = Integer.parseInt(dialog.getTxtWidth().getText());
                    int newHeight = Integer.parseInt(dialog.getTxtHeight().getText());
                    if (newWidth <= 0 || newHeight <= 0) {
                        JOptionPane.showMessageDialog(this, "Width and height must be greater than zero!", "Input Error", JOptionPane.ERROR_MESSAGE);
                    } else {
                        r.getUpperLeftPoint().setX(newX);
                        r.getUpperLeftPoint().setY(newY);
                        r.setWidth(newWidth);
                        r.setHeight(newHeight);
                        r.setColor(dialog.getBtnColor().getBackground());
                        r.setInnerColor(dialog.getBtnInnerColor().getBackground());
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(this, "Invalid input. Please enter numbers for X, Y, width and height.", "Input Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        } else if (selectedShape instanceof Donut) {
            Donut d = (Donut) selectedShape;
            DlgDonut dialog = new DlgDonut();
            dialog.setDonut(d);
            dialog.setVisible(true);
            if (dialog.isConfirmed()) {
                d.getCenter().setX(Integer.parseInt(dialog.getTxtX().getText()));
                d.getCenter().setY(Integer.parseInt(dialog.getTxtY().getText()));
                try {
                    d.setRadius(Integer.parseInt(dialog.getTxtRadius().getText()));
                    d.setInnerRadius(Integer.parseInt(dialog.getTxtInnerRadius().getText()));
                } catch (Exception e) {
                    JOptionPane.showMessageDialog(this, e.getMessage(), "Input Error", JOptionPane.ERROR_MESSAGE);
                }
                d.setColor(dialog.getBtnColor().getBackground());
                d.setInnerColor(dialog.getBtnInnerColor().getBackground());
            }
        } else if (selectedShape instanceof Circle) {
            Circle c = (Circle) selectedShape;
            DlgCircle dialog = new DlgCircle();
            dialog.setCircle(c);
            dialog.setVisible(true);
            if (dialog.isConfirmed()) {
                c.getCenter().setX(Integer.parseInt(dialog.getTxtX().getText()));
                c.getCenter().setY(Integer.parseInt(dialog.getTxtY().getText()));
                try {
                    c.setRadius(Integer.parseInt(dialog.getTxtRadius().getText()));
                } catch (Exception e) {
                    JOptionPane.showMessageDialog(this, e.getMessage(), "Input Error", JOptionPane.ERROR_MESSAGE);
                }
                c.setColor(dialog.getBtnColor().getBackground());
                c.setInnerColor(dialog.getBtnInnerColor().getBackground());
            }
        }
        repaint();
    }

    public void deleteSelectedShape() {
        if (selectedShape == null) {
            JOptionPane.showMessageDialog(this, "No shape selected for deletion.", "Information", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        int option = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete the selected shape?", "Delete Shape", JOptionPane.YES_NO_OPTION);
        if (option == JOptionPane.YES_OPTION) {
            shapes.remove(selectedShape);
            selectedShape = null;
            frame.getBtnModify().setEnabled(false);
            frame.getBtnDelete().setEnabled(false);
            repaint();
        }
    }

    public void setDrawingMode(int mode) {
        this.currentMode = mode;
        // Svaka promena moda koja nije Select resetuje selekciju
        if (mode != 7) { // If not select mode, deselect any selected shape
            if (selectedShape != null) {
                selectedShape.setSelected(false);
                selectedShape = null;
                frame.getBtnModify().setEnabled(false);
                frame.getBtnDelete().setEnabled(false);
                repaint();
            }
        }
    }

    @Override
    public void mousePressed(MouseEvent e) { /* Not used */ }

    @Override
    public void mouseReleased(MouseEvent e) { /* Not used */ }

    @Override
    public void mouseEntered(MouseEvent e) { /* Not used */ }

    @Override
    public void mouseExited(MouseEvent e) { /* Not used */ }
}
