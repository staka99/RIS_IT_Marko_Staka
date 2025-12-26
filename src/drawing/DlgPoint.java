package drawing;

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

public class DlgPoint extends JDialog {
	// Modalni dijalog za prikaz/izmenu tačke (x, y, boja) u Drawing aplikaciji.
	// TOK: Panel otvara ovaj dijalog kada korisnica menja tačku (Modify)
	// 1) Polja se popunjavaju trenutnim X/Y i bojom
	// 2) Na OK: isConfirmed=true i panel preuzima X/Y i boju i postavlja na tačku
	// 3) Na Cancel: isConfirmed=false i ne primenjuju se izmene

    private static final long serialVersionUID = 1L;
    private final JPanel contentPanel = new JPanel();
    private JTextField txtX;
    private JTextField txtY;
    private JButton btnColor;
    private Point point;
    private boolean isConfirmed;

    public DlgPoint() {
        setModal(true);
        setResizable(false);
        setTitle("Point Properties");
        setBounds(100, 100, 300, 200);
        setLocationRelativeTo(null);
        getContentPane().setLayout(new BorderLayout());
        contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
        getContentPane().add(contentPanel, BorderLayout.CENTER);
        GridBagLayout gbl_contentPanel = new GridBagLayout();
        gbl_contentPanel.columnWidths = new int[]{0, 0, 0};
        gbl_contentPanel.rowHeights = new int[]{0, 0, 0, 0};
        gbl_contentPanel.columnWeights = new double[]{0.0, 1.0, Double.MIN_VALUE};
        gbl_contentPanel.rowWeights = new double[]{0.0, 0.0, 0.0, Double.MIN_VALUE};
        contentPanel.setLayout(gbl_contentPanel);
        {
            JLabel lblX = new JLabel("X Coordinate:");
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
            JLabel lblY = new JLabel("Y Coordinate:");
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
            JLabel lblColor = new JLabel("Color:");
            GridBagConstraints gbc_lblColor = new GridBagConstraints();
            gbc_lblColor.anchor = GridBagConstraints.EAST;
            gbc_lblColor.insets = new Insets(0, 0, 0, 5);
            gbc_lblColor.gridx = 0;
            gbc_lblColor.gridy = 2;
            contentPanel.add(lblColor, gbc_lblColor);
        }
        {
            btnColor = new JButton("Choose Color");
            btnColor.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    Color chosenColor = JColorChooser.showDialog(DlgPoint.this, "Choose Color", btnColor.getBackground());
                    if (chosenColor != null) {
                        btnColor.setBackground(chosenColor);
                    }
                }
            });
            GridBagConstraints gbc_btnColor = new GridBagConstraints();
            gbc_btnColor.gridx = 1;
            gbc_btnColor.gridy = 2;
            contentPanel.add(btnColor, gbc_btnColor);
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
                            point = new Point(x, y, false, btnColor.getBackground());
                            isConfirmed = true; // potvrdila sam unos
                            dispose(); // zatvaram dijalog
                        } catch (NumberFormatException ex) {
                            JOptionPane.showMessageDialog(DlgPoint.this, "Invalid input. Please enter numbers for X and Y.", "Input Error", JOptionPane.ERROR_MESSAGE);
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
                        isConfirmed = false; // odustala sam
                        dispose();
                    }
                });
                cancelButton.setActionCommand("Cancel");
                buttonPane.add(cancelButton);
            }
        }
    }

    public Point getPoint() {
        return point;
    }

    public boolean isConfirmed() {
        return isConfirmed;
    }

    public void setPoint(Point p) {
        txtX.setText(String.valueOf(p.getX()));
        txtY.setText(String.valueOf(p.getY()));
        btnColor.setBackground(p.getColor());
    }

    public JTextField getTxtX() {
        return txtX;
    }

    public JTextField getTxtY() {
        return txtY;
    }

    public JButton getBtnColor() {
        return btnColor;
    }
}
