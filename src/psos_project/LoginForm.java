package psos_project;

import java.awt.BorderLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

// first window: Login (the Register button opens RegisterForm)
public class LoginForm extends JFrame {

    private final JTextField txtEmail = new JTextField(20);
    private final JPasswordField pwdPassword = new JPasswordField(20);
    private final JButton btnLogin = new JButton("Login");
    private final JButton btnRegister = new JButton("Register");
    private final JButton btnExit = new JButton("Exit");
    private final AccountController accountController;

    public LoginForm(AccountController accountController) {
        super("PSOS - Login");
        this.accountController = accountController;

        JPanel fields = new JPanel(new java.awt.GridLayout(2, 2, 8, 8));
        fields.add(new JLabel("Email:"));
        fields.add(txtEmail);
        fields.add(new JLabel("Password:"));
        fields.add(pwdPassword);
        JPanel buttons = new JPanel();
        buttons.add(btnLogin);
        buttons.add(btnRegister);
        buttons.add(btnExit);

        JPanel content = new JPanel(new BorderLayout(8, 8));
        content.setBorder(javax.swing.BorderFactory.createEmptyBorder(12, 12, 12, 12));
        content.add(new JLabel("Printing Service Order System", JLabel.CENTER), BorderLayout.NORTH);
        content.add(fields, BorderLayout.CENTER);
        content.add(buttons, BorderLayout.SOUTH);
        add(content);

        btnLogin.addActionListener(e -> login());                                   // event 1
        btnRegister.addActionListener(e -> new RegisterForm(accountController).setVisible(true));
        btnExit.addActionListener(e -> System.exit(0));
        getRootPane().setDefaultButton(btnLogin);                                   // Enter = Login

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        pack();
        setLocationRelativeTo(null);
    }

    private void login() {
        String email = txtEmail.getText().trim();
        String password = new String(pwdPassword.getPassword());
        if (accountController.login(email, password) == null) {
            JOptionPane.showMessageDialog(this, "Invalid email or password",
                    getTitle(), JOptionPane.ERROR_MESSAGE);
            return;
        }
        User user = accountController.getUser();
        JOptionPane.showMessageDialog(this, "Login successful. Welcome, " + user.getName() + ".");
        new MenuForm(accountController, user).setVisible(true);
        dispose();   // close the login window
    }
}
