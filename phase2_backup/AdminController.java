/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package psos_project;

import java.util.ArrayList;

/**
 *
 * @author ASUS TUF
 */
public class AdminController {

    private PrintService printService = new PrintService();
    private Payment payment = new Payment();
    private SalesReport salesReport;

    public ArrayList<PrintService> getServiceList() {
        return printService.getAllServices();
    }

    public boolean addService(String serviceName, double price) {
        if (serviceName.trim().isEmpty() || !validatePrice(price)) {
            return false;
        }
        return printService.saveService(serviceName, price);
    }

    public boolean validatePrice(double price) {
        return price > 0;
    }

    public SalesReport generateSalesReport(String reportType, String period) {
        salesReport = new SalesReport(reportType, period);
        return salesReport.calculateTotals(payment.findPaymentsByPeriod(period));
    }

}
