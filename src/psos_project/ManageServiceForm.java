package psos_project;

import java.awt.BorderLayout;
import javax.swing.JButton;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

public class ManageServiceForm extends BaseForm {

    private final DefaultTableModel model = readOnlyModel("Service ID", "Service Name", "Price (RM)");
    private final JTable tblServices = createTable(model);
    private final JTextField txtServiceName = new JTextField(20);
    private final JTextField txtPrice = new JTextField(20);
    private final JButton btnAdd = new JButton("Add");
    private final JButton btnUpdate = new JButton("Update Price");
    private final JButton btnDelete = new JButton("Delete");
    private final JButton btnClose = new JButton("Close");
    private final AdminController adminController;

    public ManageServiceForm(AdminController adminController) {
        super("Manage Service and Price");
        this.adminController = adminController;
        add(scroll(tblServices), BorderLayout.CENTER);
        javax.swing.JPanel bottom = new javax.swing.JPanel(new BorderLayout(8, 8));
        bottom.add(formPanel("Service name:", txtServiceName, "Price (RM):", txtPrice), BorderLayout.CENTER);
        bottom.add(buttonPanel(btnAdd, btnUpdate, btnDelete, btnClose), BorderLayout.SOUTH);
        add(bottom, BorderLayout.SOUTH);

        tblServices.getSelectionModel().addListSelectionListener(e -> {
            int row = tblServices.getSelectedRow();
            if (row >= 0) {
                txtServiceName.setText((String) model.getValueAt(row, 1));
                txtPrice.setText((String) model.getValueAt(row, 2));
            }
        });
        btnAdd.addActionListener(e -> add());
        btnUpdate.addActionListener(e -> update());
        btnDelete.addActionListener(e -> delete());
        btnClose.addActionListener(e -> dispose());
        loadServices();
        finishLayout();
    }

    private void loadServices() {
        model.setRowCount(0);
        for (PrintService s : adminController.getServiceList()) {
            model.addRow(new Object[]{s.getServiceId(), s.getServiceName(),
                String.format("%.2f", s.getPrice())});
        }
    }

    // returns -1 when the text is not a positive number
    private double readPrice() {
        try {
            double price = Double.parseDouble(txtPrice.getText().trim());
            return adminController.validatePrice(price) ? price : -1;
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    // ID of the selected row, or null
    private String selectedId() {
        int row = tblServices.getSelectedRow();
        return row < 0 ? null : (String) model.getValueAt(row, 0);
    }

    private void add() {
        String name = txtServiceName.getText().trim();
        double price = readPrice();
        if (name.isEmpty()) {
            showError("Service name cannot be empty.");
        } else if (price < 0) {
            showError("Price must be a positive number.");
        } else if (adminController.serviceExists(name)) {
            showError("Service already exists");
        } else {
            adminController.addService(name, price);
            saveData();
            loadServices();
            showInfo("Service saved.");
        }
    }

    private void update() {
        String id = selectedId();
        double price = readPrice();
        if (id == null) {
            showError("Select a service first.");
        } else if (price < 0) {
            showError("Price must be a positive number.");
        } else {
            adminController.updatePrice(id, price);
            saveData();
            loadServices();
            showInfo("New price saved.");
        }
    }

    private void delete() {
        String id = selectedId();
        if (id == null) {
            showError("Select a service first.");
        } else if (confirm("Delete service " + id + "?")) {
            adminController.deleteService(id);
            saveData();
            loadServices();
            showInfo("Service removed.");
        }
    }
}
