package psos_project;

import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

// starting point of the GUI system (Phase 3)
public class PSOS_GUI {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {   // Swing code runs on its own thread
            try {
                DataStore.load();
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Saved data could not be read: " + e.getMessage()
                        + "\nMove psos_data.dat to another folder, then run again.");
                return;   // stop, so the old file is not overwritten
            }
            if (User.userList.isEmpty()) {   // first run: staff and admin accounts
                User.userList.add(new Staff("S001", "Staff One", "0111111111",
                        "staff@psos.com", "staff123", "Counter Staff"));
                User.userList.add(new Admin("A001", "Admin One", "0122222222",
                        "admin@psos.com", "admin123", 1));
            }
            new LoginForm(new AccountController()).setVisible(true);
        });
    }
}
