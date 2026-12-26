package psos_project;

import java.awt.BorderLayout;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JTextField;

public class PlaceOrderForm extends BaseForm {

    private final JTextField txtDocumentName = new JTextField(20);
    private final JComboBox<String> cmbPaperSize = new JComboBox<>(new String[]{"A4", "A3"});
    private final JComboBox<String> cmbColour = new JComboBox<>(new String[]{"Black & White", "Colour"});
    private final JTextField txtPages = new JTextField("1");
    private final JTextField txtCopies = new JTextField("1");
    private final JComboBox<String> cmbExtraService = new JComboBox<>();
    private final JLabel lblTotal = new JLabel("-");
    private final JButton btnCalculate = new JButton("Calculate Price");
    private final JButton btnConfirm = new JButton("Confirm Order");
    private final JButton btnCancel = new JButton("Cancel");
    private final OrderController orderController;
    private final Customer customer;
    private String quoted;   // the options the shown price belongs to

    public PlaceOrderForm(OrderController orderController, Customer customer) {
        super("Place Print Order");
        this.orderController = orderController;
        this.customer = customer;

        cmbExtraService.addItem("None");
        for (PrintService s : new PrintService().getAllServices()) {
            if (s.getPaperSize().equals("-")) {   // extra services only
                cmbExtraService.addItem(s.getServiceName());
            }
        }

        add(formPanel("Document name:", txtDocumentName, "Paper size:", cmbPaperSize,
                "Colour:", cmbColour, "Number of pages:", txtPages, "Number of copies:", txtCopies,
                "Extra service:", cmbExtraService, "Total price:", lblTotal), BorderLayout.CENTER);
        add(buttonPanel(btnCalculate, btnConfirm, btnCancel), BorderLayout.SOUTH);

        btnConfirm.setEnabled(false);   // price must be shown first
        btnCalculate.addActionListener(e -> calculate());
        btnConfirm.addActionListener(e -> confirmOrder());
        btnCancel.addActionListener(e -> dispose());
        finishLayout();
    }

    // all current inputs as one text, to detect a change
    private String options() {
        return txtDocumentName.getText() + "|" + cmbPaperSize.getSelectedItem() + "|"
                + cmbColour.getSelectedItem() + "|" + txtPages.getText() + "|"
                + txtCopies.getText() + "|" + cmbExtraService.getSelectedItem();
    }

    private void calculate() {
        btnConfirm.setEnabled(false);
        lblTotal.setText("-");
        if (txtDocumentName.getText().trim().isEmpty()) {
            showError("Document name cannot be empty.");
            return;
        }
        int pages;
        int copies;
        try {
            pages = Integer.parseInt(txtPages.getText().trim());
            copies = Integer.parseInt(txtCopies.getText().trim());
        } catch (NumberFormatException e) {
            pages = 0;   // rejected below
            copies = 0;
        }
        if (pages <= 0 || copies <= 0) {
            showError("Pages and copies must be positive whole numbers.");
            return;
        }
        double total = orderController.createOrder(customer.getUserId(),
                txtDocumentName.getText().trim(), (String) cmbPaperSize.getSelectedItem(),
                (String) cmbColour.getSelectedItem(), pages, copies,
                (String) cmbExtraService.getSelectedItem());
        if (total == -2) {
            showError("Price not available");
        } else if (total < 0) {
            showError("Invalid print options.");
        } else {
            lblTotal.setText(String.format("RM %.2f", total));
            quoted = options();
            btnConfirm.setEnabled(true);
        }
    }

    private void confirmOrder() {
        if (!options().equals(quoted)) {   // customer changed something
            btnConfirm.setEnabled(false);
            lblTotal.setText("-");
            showError("Options changed. Calculate the price again.");
            return;
        }
        String orderId = orderController.saveOrder();
        saveData();
        showInfo("Order placed. Order ID: " + orderId + ", " + lblTotal.getText() + " (Pending)");
        dispose();
    }
}
