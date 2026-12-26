package psos_project;

import java.awt.BorderLayout;
import javax.swing.JButton;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

public class ReceiptForm extends BaseForm {

    private final DefaultTableModel model = readOnlyModel("Order ID", "Customer", "Document");
    private final JTable tblPaidOrders = createTable(model);
    private final JTextField txtOrderId = new JTextField(10);
    private final JTextArea txaReceipt = new JTextArea(10, 40);
    private final JButton btnGenerate = new JButton("Generate Receipt");
    private final JButton btnClose = new JButton("Close");
    private final PaymentController paymentController;

    public ReceiptForm(PaymentController paymentController) {
        super("Generate Receipt");
        this.paymentController = paymentController;
        Payment finder = new Payment();
        for (Order o : new Order().findAllOrders()) {
            if (finder.findPayment(o.getOrderId()) != null) {   // paid orders only
                model.addRow(new Object[]{o.getOrderId(), o.getCustomer().getName(), o.getDocumentName()});
            }
        }
        txaReceipt.setEditable(false);
        txaReceipt.setFont(new java.awt.Font(java.awt.Font.MONOSPACED, java.awt.Font.PLAIN, 12));

        javax.swing.JPanel top = new javax.swing.JPanel(new BorderLayout(8, 8));
        top.add(formPanel("Order ID:", txtOrderId), BorderLayout.NORTH);
        top.add(scroll(tblPaidOrders), BorderLayout.CENTER);
        add(top, BorderLayout.NORTH);
        add(new JScrollPane(txaReceipt), BorderLayout.CENTER);
        add(buttonPanel(btnGenerate, btnClose), BorderLayout.SOUTH);

        tblPaidOrders.getSelectionModel().addListSelectionListener(e -> {
            int row = tblPaidOrders.getSelectedRow();
            if (row >= 0) {
                txtOrderId.setText((String) model.getValueAt(row, 0));
            }
        });
        btnGenerate.addActionListener(e -> generate());
        btnClose.addActionListener(e -> dispose());
        finishLayout();
    }

    private void generate() {
        txaReceipt.setText("");
        String orderId = txtOrderId.getText().trim();
        if (new Order().findOrder(orderId) == null) {
            showError("Order not found");
            return;
        }
        Receipt r = paymentController.generateReceipt(orderId);
        if (r == null) {
            showError("Payment not found for this order");
            return;
        }
        txaReceipt.setText(String.format(
                "========== RECEIPT ==========%n"
                + "Receipt ID : %s%nOrder ID   : %s%nCustomer   : %s%nItems      : %s%n"
                + "Total      : RM %.2f%nMethod     : %s%nDate       : %s%n",
                r.getReceiptId(), r.getOrderId(), r.getCustomerName(), r.getItems(),
                r.getTotalPrice(), r.getPaymentMethod(), r.getDate()));
        showInfo("Receipt generated.");
    }
}
