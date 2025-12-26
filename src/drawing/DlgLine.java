package drawing;

import geometry.Line;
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

public class DlgLine extends JDialog {
	// Modalni dijalog za prikaz/izmenu linije (koordinate početne i krajnje tačke, boja linije) u Drawing aplikaciji.
	// TOK: Panel otvara ovaj dijalog kada korisnica želi da IZMENI postojeću liniju (Modify)
	// 1) Polja se popunjavaju trenutnim vrednostima start/end tačke i bojom
	// 2) Korisnica menja X/Y (start/end) i/ili boju
	// 3) Na OK: postavlja se isConfirmed=true i panel preuzima vrednosti iz polja i primenjuje na liniju
	// 4) Na Cancel: isConfirmed=false i ne primenjuju se izmene

    private static final long serialVersionUID = 1L;
    private final JPanel contentPanel = new JPanel();
    private JTextField txtStartX;
    private JTextField txtStartY;
    private JTextField txtEndX;
    private JTextField txtEndY;
    private JButton btnColor;
    private Line line;
    private boolean isConfirmed;

    public DlgLine() {
        setModal(true);
        setResizable(false);
        setTitle("Line Properties");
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
            JLabel lblStartX = new JLabel("Start X:");
            GridBagConstraints gbc_lblStartX = new GridBagConstraints();
            gbc_lblStartX.insets = new Insets(0, 0, 5, 5);
            gbc_lblStartX.anchor = GridBagConstraints.EAST;
            gbc_lblStartX.gridx = 0;
            gbc_lblStartX.gridy = 0;
            contentPanel.add(lblStartX, gbc_lblStartX);
        }
        {
            txtStartX = new JTextField();
            GridBagConstraints gbc_txtStartX = new GridBagConstraints();
            gbc_txtStartX.insets = new Insets(0, 0, 5, 0);
            gbc_txtStartX.fill = GridBagConstraints.HORIZONTAL;
            gbc_txtStartX.gridx = 1;
            gbc_txtStartX.gridy = 0;
            contentPanel.add(txtStartX, gbc_txtStartX);
            txtStartX.setColumns(10);
        }
        {
            JLabel lblStartY = new JLabel("Start Y:");
            GridBagConstraints gbc_lblStartY = new GridBagConstraints();
            gbc_lblStartY.anchor = GridBagConstraints.EAST;
            gbc_lblStartY.insets = new Insets(0, 0, 5, 5);
            gbc_lblStartY.gridx = 0;
            gbc_lblStartY.gridy = 1;
            contentPanel.add(lblStartY, gbc_lblStartY);
        }
        {
            txtStartY = new JTextField();
            GridBagConstraints gbc_txtStartY = new GridBagConstraints();
            gbc_txtStartY.insets = new Insets(0, 0, 5, 0);
            gbc_txtStartY.fill = GridBagConstraints.HORIZONTAL;
            gbc_txtStartY.gridx = 1;
            gbc_txtStartY.gridy = 1;
            contentPanel.add(txtStartY, gbc_txtStartY);
            txtStartY.setColumns(10);
        }
        {
            JLabel lblEndX = new JLabel("End X:");
            GridBagConstraints gbc_lblEndX = new GridBagConstraints();
            gbc_lblEndX.anchor = GridBagConstraints.EAST;
            gbc_lblEndX.insets = new Insets(0, 0, 5, 5);
            gbc_lblEndX.gridx = 0;
            gbc_lblEndX.gridy = 2;
            contentPanel.add(lblEndX, gbc_lblEndX);
        }
        {
            txtEndX = new JTextField();
            GridBagConstraints gbc_txtEndX = new GridBagConstraints();
            gbc_txtEndX.insets = new Insets(0, 0, 5, 0);
            gbc_txtEndX.fill = GridBagConstraints.HORIZONTAL;
            gbc_txtEndX.gridx = 1;
            gbc_txtEndX.gridy = 2;
            contentPanel.add(txtEndX, gbc_txtEndX);
            txtEndX.setColumns(10);
        }
        {
            JLabel lblEndY = new JLabel("End Y:");
            GridBagConstraints gbc_lblEndY = new GridBagConstraints();
            gbc_lblEndY.anchor = GridBagConstraints.EAST;
            gbc_lblEndY.insets = new Insets(0, 0, 5, 5);
            gbc_lblEndY.gridx = 0;
            gbc_lblEndY.gridy = 3;
            contentPanel.add(lblEndY, gbc_lblEndY);
        }
        {
            txtEndY = new JTextField();
            GridBagConstraints gbc_txtEndY = new GridBagConstraints();
            gbc_txtEndY.insets = new Insets(0, 0, 5, 0);
            gbc_txtEndY.fill = GridBagConstraints.HORIZONTAL;
            gbc_txtEndY.gridx = 1;
            gbc_txtEndY.gridy = 3;
            contentPanel.add(txtEndY, gbc_txtEndY);
            txtEndY.setColumns(10);
        }
        {
            JLabel lblColor = new JLabel("Color:");
            GridBagConstraints gbc_lblColor = new GridBagConstraints();
            gbc_lblColor.anchor = GridBagConstraints.EAST;
            gbc_lblColor.insets = new Insets(0, 0, 0, 5);
            gbc_lblColor.gridx = 0;
            gbc_lblColor.gridy = 4;
            contentPanel.add(lblColor, gbc_lblColor);
        }
        {
            btnColor = new JButton("Choose Color");
            btnColor.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    Color chosenColor = JColorChooser.showDialog(DlgLine.this, "Choose Color", btnColor.getBackground());
                    if (chosenColor != null) {
                        btnColor.setBackground(chosenColor);
                    }
                }
            });
            GridBagConstraints gbc_btnColor = new GridBagConstraints();
            gbc_btnColor.gridx = 1;
            gbc_btnColor.gridy = 4;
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
                            int startX = Integer.parseInt(txtStartX.getText());
                            int startY = Integer.parseInt(txtStartY.getText());
                            int endX = Integer.parseInt(txtEndX.getText());
                            int endY = Integer.parseInt(txtEndY.getText());
                            line = new Line(new Point(startX, startY), new Point(endX, endY), false, btnColor.getBackground());
                            isConfirmed = true; // potvrdila sam unos
                            dispose(); // zatvaram dijalog
                        } catch (NumberFormatException ex) {
                            JOptionPane.showMessageDialog(DlgLine.this, "Invalid input. Please enter numbers for coordinates.", "Input Error", JOptionPane.ERROR_MESSAGE);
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

    public Line getLine() {
        return line;
    }

    public boolean isConfirmed() {
        return isConfirmed;
    }

    public void setLine(Line l) {
        txtStartX.setText(String.valueOf(l.getStartPoint().getX()));
        txtStartY.setText(String.valueOf(l.getStartPoint().getY()));
        txtEndX.setText(String.valueOf(l.getEndPoint().getX()));
        txtEndY.setText(String.valueOf(l.getEndPoint().getY()));
        btnColor.setBackground(l.getColor());
    }

    public JTextField getTxtStartX() {
        return txtStartX;
    }

    public JTextField getTxtStartY() {
        return txtStartY;
    }

    public JTextField getTxtEndX() {
        return txtEndX;
    }

    public JTextField getTxtEndY() {
        return txtEndY;
    }

    public JButton getBtnColor() {
        return btnColor;
    }
}
