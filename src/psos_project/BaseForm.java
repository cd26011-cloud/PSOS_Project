package psos_project;

import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.GridLayout;
import java.io.IOException;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;

// superclass of every dialog: shared layout and message code (inheritance)
public abstract class BaseForm extends JDialog {

    protected BaseForm(String title) {
        super((java.awt.Frame) null, title, true);   // true = modal dialog
        setLayout(new BorderLayout(8, 8));
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
    }

    // call at the end of each constructor
    protected void finishLayout() {
        ((JPanel) getContentPane()).setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        pack();
        setLocationRelativeTo(null);
    }

    // two columns: label on the left, input on the right
    protected JPanel formPanel(Object... labelAndField) {
        JPanel panel = new JPanel(new GridLayout(0, 2, 8, 8));
        for (int i = 0; i < labelAndField.length; i += 2) {
            panel.add(new JLabel((String) labelAndField[i]));
            panel.add((Component) labelAndField[i + 1]);
        }
        return panel;
    }

    protected JPanel buttonPanel(JButton... buttons) {
        JPanel panel = new JPanel();
        for (JButton b : buttons) {
            panel.add(b);
        }
        return panel;
    }

    // table model that the user cannot type into
    protected static DefaultTableModel readOnlyModel(String... columns) {
        return new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
    }

    protected static JTable createTable(DefaultTableModel model) {
        JTable table = new JTable(model);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        return table;
    }

    protected static JScrollPane scroll(JTable table) {
        JScrollPane pane = new JScrollPane(table);
        pane.setPreferredSize(new java.awt.Dimension(560, 180));
        return pane;
    }

    protected void showInfo(String message) {
        JOptionPane.showMessageDialog(this, message, getTitle(), JOptionPane.INFORMATION_MESSAGE);
    }

    protected void showError(String message) {
        JOptionPane.showMessageDialog(this, message, getTitle(), JOptionPane.ERROR_MESSAGE);
    }

    protected boolean confirm(String message) {
        return JOptionPane.showConfirmDialog(this, message, getTitle(),
                JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION;
    }

    // save to file after any change
    protected void saveData() {
        try {
            DataStore.save();
        } catch (IOException e) {
            showError("Data could not be saved: " + e.getMessage());
        }
    }
}
