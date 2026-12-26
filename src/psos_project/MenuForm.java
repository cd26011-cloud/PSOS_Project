package psos_project;

import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

// one menu window, buttons depend on the user's role (polymorphism: getRole)
public class MenuForm extends JFrame {

    private final JPanel pnlMenu = new JPanel(new GridLayout(0, 1, 8, 8));

    public MenuForm(AccountController accountController, User user) {
        super("PSOS - " + user.getRole() + " Menu");
        pnlMenu.setBorder(javax.swing.BorderFactory.createEmptyBorder(16, 40, 16, 40));
        pnlMenu.add(new JLabel("Welcome, " + user.getName(), JLabel.CENTER));

        if (user instanceof Customer) {
            Customer customer = (Customer) user;   // downcast
            pnlMenu.add(new JLabel("Customer since " + customer.getRegisteredDate(), JLabel.CENTER));
            addButton("Place Print Order", () -> new PlaceOrderForm(new OrderController(), customer));
            addButton("View Order Status", () -> new ViewStatusForm(new OrderController(), customer));
            addButton("Make Payment", () -> new PaymentForm(new PaymentController(), customer));
        } else if (user instanceof Staff) {
            addButton("Update Order Status", () -> new UpdateStatusForm(new OrderController()));
            addButton("Generate Receipt", () -> new ReceiptForm(new PaymentController()));
        } else {
            addButton("Manage Service and Price", () -> new ManageServiceForm(new AdminController()));
            addButton("Generate Sales Report", () -> new SalesReportForm(new AdminController()));
        }

        JButton btnLogout = new JButton("Logout");
        btnLogout.addActionListener(e -> {
            new LoginForm(accountController).setVisible(true);
            dispose();
        });
        pnlMenu.add(btnLogout);

        add(pnlMenu);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        pack();
        setLocationRelativeTo(null);
    }

    // the form is created only when the button is clicked, so its data is fresh
    private void addButton(String text, java.util.function.Supplier<BaseForm> form) {
        JButton button = new JButton(text);
        button.addActionListener(e -> form.get().setVisible(true));
        pnlMenu.add(button);
    }
}
