package stack;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Stack;
import java.util.Collections;

import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;

import geometry.Circle;
import geometry.Point;

public class FrmStack extends JFrame {
	// Glavna forma za Stack/Sort aplikaciju: dodavanje/izuzimanje krugova sa steka i sortiranje po površini.
	// TOK:
	// Add: otvara DlgStackCircle (unos X,Y,radius, boje). Ako OK -> push na stek i inserovanje na vrh JList (index 0) za LIFO prikaz
	// Remove: ako nije prazan -> pop sa steka, brisanje iz JList, zatim prikaži isti dijalog u read-only režimu sa vrednostima uklonjenog kruga
	// Sort: uzima kopiju steka u listu, sortira po compareTo (Circle: opadajuća površina), pa prazni i ponovo puni stek i JList da odraze taj poredak

    private static final long serialVersionUID = 1L;
    private Stack<Circle> circlesStack = new Stack<>();
    private DefaultListModel<Circle> listModel = new DefaultListModel<>();
    private JList<Circle> circleList = new JList<>(listModel);

    public FrmStack() {
        setTitle("Nedeljkovic Mia - Stack");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout());
        JScrollPane scrollPane = new JScrollPane(circleList);
        mainPanel.add(scrollPane, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel();
        JButton btnAdd = new JButton("Add");
        JButton btnRemove = new JButton("Remove");

        btnAdd.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                DlgStackCircle dialog = new DlgStackCircle();
                dialog.setVisible(true);
                if (dialog.isConfirmed()) {
                    Circle newCircle = dialog.getCircle();
                    circlesStack.push(newCircle);
                    listModel.add(0, newCircle); // Add to top for LIFO display
                }
            }
        });

        btnRemove.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (circlesStack.isEmpty()) {
                    JOptionPane.showMessageDialog(FrmStack.this, "Stack is empty!", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                Circle removedCircle = circlesStack.pop();
                listModel.removeElement(removedCircle); // Remove from display

                DlgStackCircle dialog = new DlgStackCircle();
                dialog.setCircle(removedCircle);
                dialog.setEditable(false); // Make dialog non-editable
                dialog.setVisible(true);
            }
        });

        buttonPanel.add(btnAdd);
        buttonPanel.add(btnRemove);
        
        JButton btnSort = new JButton("Sort");
        btnSort.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (circlesStack.isEmpty()) {
                    JOptionPane.showMessageDialog(FrmStack.this, "Stack is empty!", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                // Convert stack to a list, sort it, then clear and repopulate the stack and listmodel
                java.util.List<Circle> sortedCircles = new java.util.ArrayList<>(circlesStack);
                sortedCircles.sort(null); // Uses the compareTo method in Circle.java (opadajući redosled površine)
                
                circlesStack.clear();
                listModel.clear();
                
                // Vraćamo u stek i listu tako da je najveći na vrhu (LIFO prikaz)
                for (int i = sortedCircles.size() - 1; i >= 0; i--) {
                    Circle c = sortedCircles.get(i);
                    circlesStack.push(c);
                    listModel.add(0, c);
                }
            }
        });
        buttonPanel.add(btnSort);
        
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(mainPanel);
    }

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new FrmStack().setVisible(true);
            }
        });
    }
}
