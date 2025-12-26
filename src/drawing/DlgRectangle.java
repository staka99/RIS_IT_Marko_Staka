package drawing;

import geometry.Point;
import geometry.Rectangle;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JColorChooser;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

//Klasa za dijalog prozor za unos i izmenu pravougaonika
public class DlgRectangle extends JDialog {//pop-up widow
	//Dialog window klasa za pravljenje i izmenu pravougaonika
	// TOK: Panel poziva ovaj dijalog kada korisnik bira Rectangle alat i klikne na panel
	// 1) Korisnik unese X,Y za gornju levu tačku, širinu i visinu, i odabere boje (ivica i unutrašnjost)
	// 2) Na OK vrši se validacija (širina/visina > 0). Ako je sve ispravno, kreira se Rectangle i setuje u polje 'rectangle'
	// 3) isConfirmed = true i dijalog se zatvara; pozivalac (panel) čita 'rectangle' i dodaje ga u listu
	// 4) Na Cancel isConfirmed = false i ništa se ne kreira
    private static final long serialVersionUID = 1L;//serijalizacija objekata
    private final JPanel contentPanel = new JPanel();//main panel za dodavanje komponenti/input field-ove
    private JTextField txtX;
    private JTextField txtY;
    private JTextField txtWidth;
    private JTextField txtHeight;
    private JButton btnColor;//border color
    private JButton btnInnerColor;//inner fill color
    private Rectangle rectangle;//čuva kreirani pravougaonik
    private boolean isConfirmed;//da li sam kliknula OK ili Cancel

    //konstruktor
    public DlgRectangle() {//inicijalizacija dijalog prozora
        setModal(true);//blokira druge prozore dok je ovaj otvoren
        setResizable(false);//ne dozvoljava promenu velicine prozora
        setTitle("Rectangle Properties");
        setBounds(100, 100, 450, 300);
        setLocationRelativeTo(null);//centrira prozor na ekranu
        getContentPane().setLayout(new BorderLayout());// Postavlja BorderLayout
        contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));//padding
        getContentPane().add(contentPanel, BorderLayout.CENTER);
        
        // Postavljanje GridBagLayout-a za raspored komponenti
        GridBagLayout gbl_contentPanel = new GridBagLayout();
        gbl_contentPanel.columnWidths = new int[]{0, 0, 0};
        gbl_contentPanel.rowHeights = new int[]{0, 0, 0, 0, 0, 0, 0};
        gbl_contentPanel.columnWeights = new double[]{0.0, 1.0, Double.MIN_VALUE};
        gbl_contentPanel.rowWeights = new double[]{0.0, 0.0, 0.0, 0.0, 0.0, 0.0, Double.MIN_VALUE};
        contentPanel.setLayout(gbl_contentPanel);
        // Labela i polje za X koordinatu
        {
            JLabel lblX = new JLabel("Upper Left X:");
            GridBagConstraints gbc_lblX = new GridBagConstraints();
            gbc_lblX.insets = new Insets(0, 0, 5, 5);
            gbc_lblX.anchor = GridBagConstraints.EAST;
            gbc_lblX.gridx = 0;
            gbc_lblX.gridy = 0;
            contentPanel.add(lblX, gbc_lblX);
        }
        {
            txtX = new JTextField();//input field za X koordinatu
            GridBagConstraints gbc_txtX = new GridBagConstraints();
            gbc_txtX.insets = new Insets(0, 0, 5, 0);
            gbc_txtX.fill = GridBagConstraints.HORIZONTAL;
            gbc_txtX.gridx = 1;
            gbc_txtX.gridy = 0;
            contentPanel.add(txtX, gbc_txtX);
            txtX.setColumns(10);
        }
        {// Labela i polje za Y koordinatu
            JLabel lblY = new JLabel("Upper Left Y:");
            GridBagConstraints gbc_lblY = new GridBagConstraints();
            gbc_lblY.anchor = GridBagConstraints.EAST;
            gbc_lblY.insets = new Insets(0, 0, 5, 5);
            gbc_lblY.gridx = 0;
            gbc_lblY.gridy = 1;
            contentPanel.add(lblY, gbc_lblY);
        }
        {
            txtY = new JTextField();// Unos Y koordinate
            GridBagConstraints gbc_txtY = new GridBagConstraints();
            gbc_txtY.insets = new Insets(0, 0, 5, 0);
            gbc_txtY.fill = GridBagConstraints.HORIZONTAL;
            gbc_txtY.gridx = 1;
            gbc_txtY.gridy = 1;
            contentPanel.add(txtY, gbc_txtY);
            txtY.setColumns(10);
        }
        { // Labela i polje za širinu
            JLabel lblWidth = new JLabel("Width:");
            GridBagConstraints gbc_lblWidth = new GridBagConstraints();
            gbc_lblWidth.anchor = GridBagConstraints.EAST;
            gbc_lblWidth.insets = new Insets(0, 0, 5, 5);
            gbc_lblWidth.gridx = 0;
            gbc_lblWidth.gridy = 2;
            contentPanel.add(lblWidth, gbc_lblWidth);
        }
        {
            txtWidth = new JTextField();//unos širine
            GridBagConstraints gbc_txtWidth = new GridBagConstraints();
            gbc_txtWidth.insets = new Insets(0, 0, 5, 0);
            gbc_txtWidth.fill = GridBagConstraints.HORIZONTAL;
            gbc_txtWidth.gridx = 1;
            gbc_txtWidth.gridy = 2;
            contentPanel.add(txtWidth, gbc_txtWidth);
            txtWidth.setColumns(10);
        }
        { // Labela i polje za visinu
            JLabel lblHeight = new JLabel("Height:");
            GridBagConstraints gbc_lblHeight = new GridBagConstraints();
            gbc_lblHeight.anchor = GridBagConstraints.EAST;
            gbc_lblHeight.insets = new Insets(0, 0, 5, 5);
            gbc_lblHeight.gridx = 0;
            gbc_lblHeight.gridy = 3;
            contentPanel.add(lblHeight, gbc_lblHeight);
        }
        {
            txtHeight = new JTextField();//unos visine
            GridBagConstraints gbc_txtHeight = new GridBagConstraints();
            gbc_txtHeight.insets = new Insets(0, 0, 5, 0);
            gbc_txtHeight.fill = GridBagConstraints.HORIZONTAL;
            gbc_txtHeight.gridx = 1;
            gbc_txtHeight.gridy = 3;
            contentPanel.add(txtHeight, gbc_txtHeight);
            txtHeight.setColumns(10);
        }
        {
            JLabel lblColor = new JLabel("Border Color:");//border color label
            GridBagConstraints gbc_lblColor = new GridBagConstraints();
            gbc_lblColor.anchor = GridBagConstraints.EAST;
            gbc_lblColor.insets = new Insets(0, 0, 5, 5);
            gbc_lblColor.gridx = 0;
            gbc_lblColor.gridy = 4;
            contentPanel.add(lblColor, gbc_lblColor);
        }
        {
            btnColor = new JButton("Choose Color");//otvara se color chooser za border
            btnColor.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    Color chosenColor = JColorChooser.showDialog(DlgRectangle.this, "Choose Border Color", btnColor.getBackground());
                    if (chosenColor != null) {
                        btnColor.setBackground(chosenColor);
                    }
                }
            });
            GridBagConstraints gbc_btnColor = new GridBagConstraints();
            gbc_btnColor.insets = new Insets(0, 0, 5, 0);
            gbc_btnColor.gridx = 1;
            gbc_btnColor.gridy = 4;
            contentPanel.add(btnColor, gbc_btnColor);
        }
        {
            JLabel lblInnerColor = new JLabel("Inner Color:");
            GridBagConstraints gbc_lblInnerColor = new GridBagConstraints();
            gbc_lblInnerColor.anchor = GridBagConstraints.EAST;
            gbc_lblInnerColor.insets = new Insets(0, 0, 0, 5);
            gbc_lblInnerColor.gridx = 0;
            gbc_lblInnerColor.gridy = 5;
            contentPanel.add(lblInnerColor, gbc_lblInnerColor);
        }
        {
            btnInnerColor = new JButton("Choose Inner Color");//otvara se color chooser za unutrašnju boju
            btnInnerColor.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    Color chosenColor = JColorChooser.showDialog(DlgRectangle.this, "Choose Inner Color", btnInnerColor.getBackground());
                    if (chosenColor != null) {
                        btnInnerColor.setBackground(chosenColor);
                    }
                }
            });
            GridBagConstraints gbc_btnInnerColor = new GridBagConstraints();
            gbc_btnInnerColor.gridx = 1;
            gbc_btnInnerColor.gridy = 5;
            contentPanel.add(btnInnerColor, gbc_btnInnerColor);
        }
        // Donji panel sa OK/Cancel dugmadima
        {
            JPanel buttonPane = new JPanel();
            buttonPane.setLayout(new FlowLayout(FlowLayout.RIGHT));
            getContentPane().add(buttonPane, BorderLayout.SOUTH);
            {
                JButton okButton = new JButton("OK");
                okButton.addActionListener(new ActionListener() {
                    public void actionPerformed(ActionEvent e) {
                        try {
                            int x = Integer.parseInt(txtX.getText());
                            int y = Integer.parseInt(txtY.getText());
                            int width = Integer.parseInt(txtWidth.getText());
                            int height = Integer.parseInt(txtHeight.getText());

                            if (width <= 0 || height <= 0) {
                                JOptionPane.showMessageDialog(DlgRectangle.this, "Width and height must be greater than zero!", "Input Error", JOptionPane.ERROR_MESSAGE);
                                return;
                            }

                            rectangle = new Rectangle(new Point(x, y), width, height, false, btnColor.getBackground(), btnInnerColor.getBackground());
                            isConfirmed = true; // obeležavamo da je unos potvrđen
                            dispose(); // zatvaramo dijalog
                        } catch (NumberFormatException ex) {
                            JOptionPane.showMessageDialog(DlgRectangle.this, "Invalid input. Please enter numbers for X, Y, width and height.", "Input Error", JOptionPane.ERROR_MESSAGE);
                        }
                    }
                });
                okButton.setActionCommand("OK");
                buttonPane.add(okButton);
                getRootPane().setDefaultButton(okButton);
            }
            {
                JButton cancelButton = new JButton("Cancel");
                cancelButton.addActionListener(new ActionListener() {
                    public void actionPerformed(ActionEvent e) {
                        isConfirmed = false; // odustajanje od unosa
                        dispose();
                    }
                });
                cancelButton.setActionCommand("Cancel");
                buttonPane.add(cancelButton);
            }
        }
    }

    public Rectangle getRectangle() {
        return rectangle;
    }

    public boolean isConfirmed() {
        return isConfirmed;
    }

    public void setRectangle(Rectangle r) {
        // Popunjavanje postojećim vrednostima prilikom izmene
        txtX.setText(String.valueOf(r.getUpperLeftPoint().getX()));
        txtY.setText(String.valueOf(r.getUpperLeftPoint().getY()));
        txtWidth.setText(String.valueOf(r.getWidth()));
        txtHeight.setText(String.valueOf(r.getHeight()));
        btnColor.setBackground(r.getColor());
        btnInnerColor.setBackground(r.getInnerColor());
    }

    public JTextField getTxtX() {
        return txtX;
    }

    public JTextField getTxtY() {
        return txtY;
    }

    public JTextField getTxtWidth() {
        return txtWidth;
    }

    public JTextField getTxtHeight() {
        return txtHeight;
    }

    public JButton getBtnColor() {
        return btnColor;
    }

    public JButton getBtnInnerColor() {
        return btnInnerColor;
    }
}
