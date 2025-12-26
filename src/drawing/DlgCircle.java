package drawing;

import geometry.Circle;
import geometry.Point;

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

public class DlgCircle extends JDialog {
	// Modalni dijalog za krug (centar, poluprečnik, boje ivice/unutrašnjosti) sa validacijom poluprečnika > 0.
	// TOK: Panel poziva dijalog kada korisnik klikne Circle alat i zatim klikne na panel
	// 1) Korisnik unese X, Y centra, poluprečnik, izabere boje
	// 2) Na OK: provera da je radius > 0 (u skladu sa pravilima aplikacije)
	// 3) Ako je validno: kreira se novi Circle i čuva u polju 'circle', postavlja se isConfirmed = true i dijalog se zatvara
	// 4) Pozivalac (panel) zatim čita vrednosti iz ovog dijaloga i dodaje krug u listu

    private static final long serialVersionUID = 1L;
    private final JPanel contentPanel = new JPanel();
    private JTextField txtX;
    private JTextField txtY;
    private JTextField txtRadius;
    private JButton btnColor;
    private JButton btnInnerColor;
    private Circle circle;
    private boolean isConfirmed;

    public DlgCircle() {
        setModal(true);
        setResizable(false);
        setTitle("Circle Properties");
        setBounds(100, 100, 450, 300);
        setLocationRelativeTo(null);
        getContentPane().setLayout(new BorderLayout());
        contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
        getContentPane().add(contentPanel, BorderLayout.CENTER);
        GridBagLayout gbl_contentPanel = new GridBagLayout();
        gbl_contentPanel.columnWidths = new int[]{0, 0, 0};
        gbl_contentPanel.rowHeights = new int[]{0, 0, 0, 0, 0, 0};
        gbl_contentPanel.columnWeights = new double[]{0.0, 1.0, Double.MIN_VALUE};
        gbl_contentPanel.rowWeights = new double[]{0.0, 0.0, 0.0, 0.0, 0.0, Double.MIN_VALUE};
        contentPanel.setLayout(gbl_contentPanel);
        {
            JLabel lblX = new JLabel("Center X:");
            GridBagConstraints gbc_lblX = new GridBagConstraints();
            gbc_lblX.insets = new Insets(0, 0, 5, 5);
            gbc_lblX.anchor = GridBagConstraints.EAST;
            gbc_lblX.gridx = 0;
            gbc_lblX.gridy = 0;
            contentPanel.add(lblX, gbc_lblX);
        }
        {
            txtX = new JTextField();
            GridBagConstraints gbc_txtX = new GridBagConstraints();
            gbc_txtX.insets = new Insets(0, 0, 5, 0);
            gbc_txtX.fill = GridBagConstraints.HORIZONTAL;
            gbc_txtX.gridx = 1;
            gbc_txtX.gridy = 0;
            contentPanel.add(txtX, gbc_txtX);
            txtX.setColumns(10);
        }
        {
            JLabel lblY = new JLabel("Center Y:");
            GridBagConstraints gbc_lblY = new GridBagConstraints();
            gbc_lblY.anchor = GridBagConstraints.EAST;
            gbc_lblY.insets = new Insets(0, 0, 5, 5);
            gbc_lblY.gridx = 0;
            gbc_lblY.gridy = 1;
            contentPanel.add(lblY, gbc_lblY);
        }
        {
            txtY = new JTextField();
            GridBagConstraints gbc_txtY = new GridBagConstraints();
            gbc_txtY.insets = new Insets(0, 0, 5, 0);
            gbc_txtY.fill = GridBagConstraints.HORIZONTAL;
            gbc_txtY.gridx = 1;
            gbc_txtY.gridy = 1;
            contentPanel.add(txtY, gbc_txtY);
            txtY.setColumns(10);
        }
        {
            JLabel lblRadius = new JLabel("Radius:");
            GridBagConstraints gbc_lblRadius = new GridBagConstraints();
            gbc_lblRadius.anchor = GridBagConstraints.EAST;
            gbc_lblRadius.insets = new Insets(0, 0, 5, 5);
            gbc_lblRadius.gridx = 0;
            gbc_lblRadius.gridy = 2;
            contentPanel.add(lblRadius, gbc_lblRadius);
        }
        {
            txtRadius = new JTextField();
            GridBagConstraints gbc_txtRadius = new GridBagConstraints();
            gbc_txtRadius.insets = new Insets(0, 0, 5, 0);
            gbc_txtRadius.fill = GridBagConstraints.HORIZONTAL;
            gbc_txtRadius.gridx = 1;
            gbc_txtRadius.gridy = 2;
            contentPanel.add(txtRadius, gbc_txtRadius);
            txtRadius.setColumns(10);
        }
        {
            JLabel lblColor = new JLabel("Border Color:");
            GridBagConstraints gbc_lblColor = new GridBagConstraints();
            gbc_lblColor.anchor = GridBagConstraints.EAST;
            gbc_lblColor.insets = new Insets(0, 0, 5, 5);
            gbc_lblColor.gridx = 0;
            gbc_lblColor.gridy = 3;
            contentPanel.add(lblColor, gbc_lblColor);
        }
        {
            btnColor = new JButton("Choose Color");
            btnColor.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    Color chosenColor = JColorChooser.showDialog(DlgCircle.this, "Choose Border Color", btnColor.getBackground());
                    if (chosenColor != null) {
                        btnColor.setBackground(chosenColor);
                    }
                }
            });
            GridBagConstraints gbc_btnColor = new GridBagConstraints();
            gbc_btnColor.insets = new Insets(0, 0, 5, 0);
            gbc_btnColor.gridx = 1;
            gbc_btnColor.gridy = 3;
            contentPanel.add(btnColor, gbc_btnColor);
        }
        {
            JLabel lblInnerColor = new JLabel("Inner Color:");
            GridBagConstraints gbc_lblInnerColor = new GridBagConstraints();
            gbc_lblInnerColor.anchor = GridBagConstraints.EAST;
            gbc_lblInnerColor.insets = new Insets(0, 0, 0, 5);
            gbc_lblInnerColor.gridx = 0;
            gbc_lblInnerColor.gridy = 4;
            contentPanel.add(lblInnerColor, gbc_lblInnerColor);
        }
        {
            btnInnerColor = new JButton("Choose Inner Color");
            btnInnerColor.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    Color chosenColor = JColorChooser.showDialog(DlgCircle.this, "Choose Inner Color", btnInnerColor.getBackground());
                    if (chosenColor != null) {
                        btnInnerColor.setBackground(chosenColor);
                    }
                }
            });
            GridBagConstraints gbc_btnInnerColor = new GridBagConstraints();
            gbc_btnInnerColor.gridx = 1;
            gbc_btnInnerColor.gridy = 4;
            contentPanel.add(btnInnerColor, gbc_btnInnerColor);
        }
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
                            int radius = Integer.parseInt(txtRadius.getText());

                            if (radius <= 0) {
                                JOptionPane.showMessageDialog(DlgCircle.this, "Radius must be greater than zero!", "Input Error", JOptionPane.ERROR_MESSAGE);
                                return;
                            }

                            circle = new Circle(new Point(x, y), radius, false, btnColor.getBackground(), btnInnerColor.getBackground());
                            isConfirmed = true; // korisnik je potvrdio unos
                            dispose(); // zatvaram dijalog
                        } catch (NumberFormatException ex) {
                            JOptionPane.showMessageDialog(DlgCircle.this, "Invalid input. Please enter numbers for X, Y and Radius.", "Input Error", JOptionPane.ERROR_MESSAGE);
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

    public Circle getCircle() {
        return circle;
    }

    public boolean isConfirmed() {
        return isConfirmed;
    }

    public void setCircle(Circle c) {
        // Popunjavanje vrednosti prilikom izmene postojećeg kruga
        txtX.setText(String.valueOf(c.getCenter().getX()));
        txtY.setText(String.valueOf(c.getCenter().getY()));
        txtRadius.setText(String.valueOf(c.getRadius()));
        btnColor.setBackground(c.getColor());
        btnInnerColor.setBackground(c.getInnerColor());
    }

    public JTextField getTxtX() {
        return txtX;
    }

    public JTextField getTxtY() {
        return txtY;
    }

    public JTextField getTxtRadius() {
        return txtRadius;
    }

    public JButton getBtnColor() {
        return btnColor;
    }

    public JButton getBtnInnerColor() {
        return btnInnerColor;
    }
}
