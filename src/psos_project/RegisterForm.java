package psos_project;

import java.awt.BorderLayout;
import javax.swing.JButton;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

public class RegisterForm extends BaseForm {

    private final JTextField txtName = new JTextField(20);
    private final JTextField txtPhone = new JTextField(20);
    private final JTextField txtEmail = new JTextField(20);
    private final JPasswordField pwdPassword = new JPasswordField(20);
    private final JButton btnSave = new JButton("Register");
    private final JButton btnCancel = new JButton("Cancel");
    private final AccountController accountController;

    public RegisterForm(AccountController accountController) {
        super("Register Account");
        this.accountController = accountController;
        add(formPanel("Name:", txtName, "Phone (digits only):", txtPhone,
                "Email:", txtEmail, "Password (min 6):", pwdPassword), BorderLayout.CENTER);
        add(buttonPanel(btnSave, btnCancel), BorderLayout.SOUTH);
        btnSave.addActionListener(e -> register());
        btnCancel.addActionListener(e -> dispose());   // nothing is saved
        finishLayout();
    }

    private void register() {
        boolean ok = accountController.registerCustomer(txtName.getText().trim(),
                txtPhone.getText().trim(), txtEmail.getText().trim(),
                new String(pwdPassword.getPassword()));
        if (ok) {
            saveData();
            showInfo("Registration successful");
            dispose();
        } else {
            showError(accountController.getErrorMessage());   // stay open to fix it
        }
    }
}
