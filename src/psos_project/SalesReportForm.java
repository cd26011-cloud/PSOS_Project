package psos_project;

import java.awt.BorderLayout;
import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.DateTimeParseException;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JTextField;

public class SalesReportForm extends BaseForm {

    private final JComboBox<String> cmbReportType = new JComboBox<>(new String[]{"Daily", "Monthly"});
    private final JTextField txtPeriod = new JTextField(LocalDate.now().toString(), 12);
    private final JLabel lblPeriodHint = new JLabel("Date (yyyy-MM-dd):");
    private final JLabel lblTotalOrders = new JLabel("-");
    private final JLabel lblTotalSales = new JLabel("-");
    private final JButton btnGenerate = new JButton("Generate");
    private final JButton btnClose = new JButton("Close");
    private final AdminController adminController;

    public SalesReportForm(AdminController adminController) {
        super("Generate Sales Report");
        this.adminController = adminController;
        javax.swing.JPanel fields = formPanel("Report type:", cmbReportType);
        fields.add(lblPeriodHint);
        fields.add(txtPeriod);
        fields.add(new JLabel("Total orders:"));
        fields.add(lblTotalOrders);
        fields.add(new JLabel("Total sales:"));
        fields.add(lblTotalSales);
        add(fields, BorderLayout.CENTER);
        add(buttonPanel(btnGenerate, btnClose), BorderLayout.SOUTH);

        cmbReportType.addActionListener(e -> {   // change the hint and example
            boolean daily = cmbReportType.getSelectedItem().equals("Daily");
            lblPeriodHint.setText(daily ? "Date (yyyy-MM-dd):" : "Month (yyyy-MM):");
            txtPeriod.setText(daily ? LocalDate.now().toString() : YearMonth.now().toString());
        });
        btnGenerate.addActionListener(e -> generate());
        btnClose.addActionListener(e -> dispose());
        finishLayout();
    }

    private void generate() {
        String type = (String) cmbReportType.getSelectedItem();
        String period = txtPeriod.getText().trim();
        lblTotalOrders.setText("-");
        lblTotalSales.setText("-");
        try {
            if (type.equals("Daily")) {
                LocalDate.parse(period);   // throws if the date is wrong
            } else {
                YearMonth.parse(period);
            }
        } catch (DateTimeParseException e) {
            showError("Invalid date or month. Please enter again.");
            return;
        }
        SalesReport report = adminController.generateSalesReport(type, period);
        if (report.getTotalOrders() == 0) {
            showInfo("No sales for this period");
            return;
        }
        lblTotalOrders.setText(String.valueOf(report.getTotalOrders()));
        lblTotalSales.setText(String.format("RM %.2f", report.getTotalSales()));
        showInfo("Report generated.");
    }
}
