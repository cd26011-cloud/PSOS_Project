package psos_project;

import java.awt.BorderLayout;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

public class UpdateStatusForm extends BaseForm {

    private final DefaultTableModel model = readOnlyModel("Order ID", "Customer", "Document", "Status");
    private final JTable tblOrders = createTable(model);
    private final JComboBox<String> cmbFilter = new JComboBox<>(
            new String[]{"All", "Pending", "Printing", "Ready for Collection", "Completed"});
    private final JTextField txtOrderId = new JTextField(10);
    private final JComboBox<String> cmbNewStatus = new JComboBox<>(
            new String[]{"Printing", "Ready for Collection", "Completed"});
    private final JButton btnUpdate = new JButton("Update Status");
    private final JButton btnClose = new JButton("Close");
    private final OrderController orderController;

    public UpdateStatusForm(OrderController orderController) {
        super("Update Order Status");
        this.orderController = orderController;
        add(formPanel("Filter by status:", cmbFilter, "Order ID:", txtOrderId,
                "New status:", cmbNewStatus), BorderLayout.NORTH);
        add(scroll(tblOrders), BorderLayout.CENTER);
        add(buttonPanel(btnUpdate, btnClose), BorderLayout.SOUTH);

        cmbFilter.addActionListener(e -> loadOrders());
        tblOrders.getSelectionModel().addListSelectionListener(e -> {
            int row = tblOrders.getSelectedRow();
            if (row >= 0) {
                txtOrderId.setText((String) model.getValueAt(row, 0));
            }
        });
        btnUpdate.addActionListener(e -> update());
        btnClose.addActionListener(e -> dispose());
        loadOrders();
        finishLayout();
    }

    private void loadOrders() {
        String filter = (String) cmbFilter.getSelectedItem();
        model.setRowCount(0);
        // overloaded methods: with or without a status
        for (Order o : filter.equals("All") ? orderController.getAllOrders()
                : orderController.getAllOrders(filter)) {
            model.addRow(new Object[]{o.getOrderId(), o.getCustomer().getName(),
                o.getDocumentName(), o.getStatus()});
        }
    }

    private void update() {
        String orderId = txtOrderId.getText().trim();
        Order found = orderController.getOrder(orderId);
        if (found == null) {
            showError("Order not found");
            return;
        }
        if (found.getStatus().equals("Completed")) {
            showError("Status cannot be changed");
            return;
        }
        String status = (String) cmbNewStatus.getSelectedItem();
        if (!confirm("Change " + found.getOrderId() + " to " + status + "?")) {
            return;   // keep the current status
        }
        orderController.updateStatus(orderId, status);
        saveData();
        loadOrders();
        showInfo("Status updated");
    }
}
