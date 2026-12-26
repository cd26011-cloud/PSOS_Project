package psos_project;

import java.awt.BorderLayout;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class PaymentForm extends BaseForm {

    private final DefaultTableModel model = readOnlyModel("Order ID", "Document", "Total (RM)");
    private final JTable tblUnpaid = createTable(model);
    private final JComboBox<String> cmbMethod =
            new JComboBox<>(new String[]{"Cash at Counter", "Online Transfer"});
    private final JButton btnPay = new JButton("Pay");
    private final JButton btnClose = new JButton("Close");
    private final PaymentController paymentController;
    private final Customer customer;

    public PaymentForm(PaymentController paymentController, Customer customer) {
        super("Make Payment");
        this.paymentController = paymentController;
        this.customer = customer;
        add(scroll(tblUnpaid), BorderLayout.CENTER);
        JButton[] buttons = {btnPay, btnClose};
        javax.swing.JPanel bottom = buttonPanel(buttons);
        bottom.add(cmbMethod, 0);
        add(bottom, BorderLayout.SOUTH);
        btnPay.addActionListener(e -> pay());
        btnClose.addActionListener(e -> dispose());
        loadUnpaid();
        finishLayout();
    }

    private void loadUnpaid() {
        model.setRowCount(0);   // clear the table
        for (Order o : paymentController.getUnpaidOrders(customer.getUserId())) {
            model.addRow(new Object[]{o.getOrderId(), o.getDocumentName(),
                String.format("%.2f", o.getTotalPrice())});
        }
        btnPay.setEnabled(model.getRowCount() > 0);
    }

    @Override
    public void setVisible(boolean visible) {
        if (visible && model.getRowCount() == 0) {
            showInfo("No unpaid orders");   // do not open an empty screen
            dispose();
            return;
        }
        super.setVisible(visible);
    }

    private void pay() {
        int row = tblUnpaid.getSelectedRow();
        if (row < 0) {
            showError("Select an order first.");
            return;
        }
        String orderId = (String) model.getValueAt(row, 0);
        String method = (String) cmbMethod.getSelectedItem();
        if (method.equals("Cash at Counter")) {
            showInfo("Please pay at the counter");
        }
        if (!confirm("Pay RM " + model.getValueAt(row, 2) + " for " + orderId + " by " + method + "?")) {
            return;   // cancelled, nothing recorded
        }
        if (paymentController.makePayment(orderId, method)) {
            saveData();
            showInfo("Payment successful");
            loadUnpaid();
        } else {
            showError("Payment failed.");
        }
    }
}
