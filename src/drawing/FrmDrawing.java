package drawing;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JToggleButton;
import javax.swing.JToolBar;

public class FrmDrawing extends JFrame {
	//glavni prozor programa za crtanje
	// Toolbar birа režim rada (Point/Line/Rectangle/Circle/Donut/Select) i prosleđuje ga panelu (PnlDrawing)
	// Režimi:
	// 1 Point -> klik na panel kreira tačku
	// 2/3 Line -> prvi klik start, drugi klik end
	// 4 Rectangle -> klik postavlja UL tačku, dijalog traži širinu/visinu
	// 5 Circle -> klik postavlja centar, dijalog traži poluprečnik
	// 6 Donut -> klik postavlja centar, dijalog traži spoljašnji/unutrašnji poluprečnik
	// 7 Select -> klikom na panel bira poslednji nacrtan oblik ispod kursora

    private static final long serialVersionUID = 1L;
    private PnlDrawing pnlDrawing;
    private JToggleButton tglbtnPoint;
    private JToggleButton tglbtnLine;
    private JToggleButton tglbtnRectangle;
    private JToggleButton tglbtnCircle;
    private JToggleButton tglbtnDonut;
    private JToggleButton tglbtnSelect;
    private JButton btnModify;
    private JButton btnDelete;

    public FrmDrawing() {
        setTitle("Nedeljkovic Mia - Drawing");//naslov prozora za crtanje
        setSize(800, 600);//veličina prozora
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);//zatvaranje prozora
        setLocationRelativeTo(null);//centriranje prozora kad se otvori na ekranu

        pnlDrawing = new PnlDrawing(this);
        pnlDrawing.setBackground(Color.WHITE);
        getContentPane().add(pnlDrawing, BorderLayout.CENTER);//centar ekrana

        JToolBar toolBar = new JToolBar();
        getContentPane().add(toolBar, BorderLayout.NORTH);//da bi se našao na vrhu prozora, kao u Paint-u

        ButtonGroup shapeButtonGroup = new ButtonGroup();//grupa dugmića za selekciju oblika	

        tglbtnPoint = new JToggleButton("Point");
        tglbtnPoint.addActionListener(new ActionListener() {//drawing mode postaje Point na osnovu dugmića koji je selektovan (kliknut)
            @Override
            public void actionPerformed(ActionEvent e) {//kada neko klikne na dugme
                pnlDrawing.setDrawingMode(1); // Point mode
            }
        });
        toolBar.add(tglbtnPoint);//dodaje dugme na toolbar
        shapeButtonGroup.add(tglbtnPoint);//dodaje dugme u grupu dugmića

        tglbtnLine = new JToggleButton("Line");
        tglbtnLine.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                pnlDrawing.setDrawingMode(2); // Line mode
            }
        });
        toolBar.add(tglbtnLine);
        shapeButtonGroup.add(tglbtnLine);

        tglbtnRectangle = new JToggleButton("Rectangle");
        tglbtnRectangle.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                pnlDrawing.setDrawingMode(4); // Rectangle mode
            }
        });
        toolBar.add(tglbtnRectangle);
        shapeButtonGroup.add(tglbtnRectangle);

        tglbtnCircle = new JToggleButton("Circle");
        tglbtnCircle.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                pnlDrawing.setDrawingMode(5); // Circle mode
            }
        });
        toolBar.add(tglbtnCircle);
        shapeButtonGroup.add(tglbtnCircle);

        tglbtnDonut = new JToggleButton("Donut");
        tglbtnDonut.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                pnlDrawing.setDrawingMode(6); // Donut mode
            }
        });
        toolBar.add(tglbtnDonut);
        shapeButtonGroup.add(tglbtnDonut);
        
        toolBar.addSeparator();

        tglbtnSelect = new JToggleButton("Select");
        tglbtnSelect.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                pnlDrawing.setDrawingMode(7); // Select mode
            }
        });
        toolBar.add(tglbtnSelect);
        shapeButtonGroup.add(tglbtnSelect);
        
        btnModify = new JButton("Modify");
        btnModify.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                pnlDrawing.modifySelectedShape();
            }
        });
        toolBar.add(btnModify);
        btnModify.setEnabled(false); // Enabled samo kada je oblik selectovan, zato je default false
        //Logično, jer da bismo izmenili oblik, prvo moramo da ga selektujemo
        //Ovo omogućavamo u PnlDrawing klasi, kada se selektuje neki oblik
        
        btnDelete = new JButton("Delete");
        btnDelete.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                pnlDrawing.deleteSelectedShape();
            }
        });
        toolBar.add(btnDelete);
        btnDelete.setEnabled(false); // Enabled samo kada je oblik selectovan, zato je default false, kao kod modify

        // Placeholder za main metodu da bi se pokrenuo program (frame)
    }

    public static void main(String[] args) {//glavna metoda koja pokreće program
        java.awt.EventQueue.invokeLater(new Runnable() {//pokretanje GUI koda u posebnom thread-u (Event Dispatch Thread)
            public void run() {
                try {
                    FrmDrawing frame = new FrmDrawing();//nova instanca glavnog prozora
                    frame.setVisible(true);//vidljivost prozora na ekranu
                } catch (Exception e) {//ako se error desi prilikom kreiranja prozora
                    e.printStackTrace();//ispis greške na terminalu u slučaju da dođe do izuzetka
                }
            }
        });
    }

    public PnlDrawing getPnlDrawing() {
        return pnlDrawing;
    }

    public JToggleButton getTglbtnSelect() {
        return tglbtnSelect;
    }

    public JButton getBtnModify() {
        return btnModify;
    }

    public JButton getBtnDelete() {
        return btnDelete;
    }

    public JToggleButton getTglbtnPoint() {
        return tglbtnPoint;
    }

    public JToggleButton getTglbtnLine() {
        return tglbtnLine;
    }

    public JToggleButton getTglbtnRectangle() {
        return tglbtnRectangle;
    }

    public JToggleButton getTglbtnCircle() {
        return tglbtnCircle;
    }

    public JToggleButton getTglbtnDonut() {
        return tglbtnDonut;
    }
}
