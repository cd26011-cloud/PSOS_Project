package psos_project;

import java.awt.BorderLayout;
import javax.swing.JButton;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

public class ViewStatusForm extends BaseForm {

    private final DefaultTableModel model = readOnlyModel("Order ID", "Document", "Price (RM)", "Status");
    private final JTable tblOrders = createTable(model);
    private final JTextField txtOrderId = new JTextField(10);
    private final JButton btnView = new JButton("View Status");
    private final JButton btnClose = new JButton("Close");
    private final OrderController orderController;
    private final Customer customer;

    public ViewStatusForm(OrderController orderController, Customer customer) {
        super("View Order Status");
        this.orderController = orderController;
        this.customer = customer;
        for (Order o : orderController.getAllOrders()) {
            if (o.getCustomerId().equals(customer.getUserId())) {   // own orders only
                model.addRow(new Object[]{o.getOrderId(), o.getDocumentName(),
                    String.format("%.2f", o.getTotalPrice()), o.getStatus()});
            }
        }
        add(formPanel("Order ID:", txtOrderId), BorderLayout.NORTH);
        add(scroll(tblOrders), BorderLayout.CENTER);
        add(buttonPanel(btnView, btnClose), BorderLayout.SOUTH);

        // clicking a row copies its ID into the text field
        tblOrders.getSelectionModel().addListSelectionListener(e -> {
            int row = tblOrders.getSelectedRow();
            if (row >= 0) {
                txtOrderId.setText((String) model.getValueAt(row, 0));
            }
        });
        btnView.addActionListener(e -> view());
        btnClose.addActionListener(e -> dispose());
        finishLayout();
    }

    private void view() {
        Order found = orderController.getOrder(txtOrderId.getText().trim());
        if (found == null || !found.getCustomerId().equals(customer.getUserId())) {
            showError("Order not found");
            return;
        }
        showInfo("Order " + found.getOrderId() + ": " + found.getDocumentName() + " ("
                + found.getPaperSize() + ", " + found.getColour() + ", " + found.getPages()
                + " pages x " + found.getCopies() + ")\nStatus: " + found.getStatus());
    }
}
