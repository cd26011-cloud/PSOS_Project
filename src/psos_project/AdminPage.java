/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package psos_project;

/**
 *
 * @author ASUS TUF
 */
public class AdminPage {

    private String serviceName;
    private double price;
    private String reportType;
    private String period;
    private AdminController adminController;

    public AdminPage(AdminController adminController) {
        this.adminController = adminController;
    }

    public void selectManageServiceAndPrice() {
        System.out.println("\n--- Manage Service and Price ---");
        for (PrintService s : adminController.getServiceList()) {
            System.out.printf("%s | %s | RM %.2f%n", s.getServiceId(), s.getServiceName(), s.getPrice());
        }
        selectAdd();
    }

    public void selectAdd() {
        System.out.print("Add or update extra service? (y/n): ");
        if (PSOS_Project.input.nextLine().trim().equalsIgnoreCase("y")) {
            System.out.print("Service name: ");
            String name = PSOS_Project.input.nextLine();
            System.out.print("Price (RM): ");
            double p = -1;
            try {
                p = Double.parseDouble(PSOS_Project.input.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Price kena nombor.");
            }
            enterServiceDetails(name, p);
        }
    }

    public void enterServiceDetails(String serviceName, double price) {
        this.serviceName = serviceName;
        this.price = price;
        if (adminController.addService(this.serviceName, this.price)) {
            System.out.println("Service saved.");
        } else {
            System.out.println("Invalid service name or price.");
        }
    }

    public void selectGenerateSalesReport() {
        System.out.println("\n--- Generate Sales Report ---");
        System.out.print("Report type (1 = Daily, 2 = Monthly): ");
        boolean daily = PSOS_Project.input.nextLine().trim().equals("1");
        String type = daily ? "Daily" : "Monthly";
        System.out.print(daily ? "Date (yyyy-MM-dd): " : "Month (yyyy-MM): ");
        String p = PSOS_Project.input.nextLine().trim();
        selectReportType(type, p);
    }

    public void selectReportType(String reportType, String period) {
        this.reportType = reportType;
        this.period = period;
        SalesReport report = adminController.generateSalesReport(this.reportType, this.period);
        System.out.println("\n===== " + report.getReportType() + " SALES REPORT =====");
        System.out.println("Period       : " + report.getPeriod());
        System.out.println("Total orders : " + report.getTotalOrders());
        System.out.printf("Total sales  : RM %.2f%n", report.getTotalSales());
    }

}
