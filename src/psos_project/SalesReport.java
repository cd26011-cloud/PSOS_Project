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
public class SalesReport {

    private String reportType;
    private String period;
    private int totalOrders;
    private double totalSales;
    private ArrayList<Payment> paymentList;   // aggregation, Payment wujud sendiri tanpa report

    public SalesReport(String reportType, String period) {
        this.reportType = reportType;
        this.period = period;
    }

    public SalesReport calculateTotals(ArrayList<Payment> paymentList) {
        this.paymentList = paymentList;
        totalOrders = paymentList.size();
        totalSales = 0.0;
        for (Payment p : paymentList) {
            totalSales += p.getAmount();
        }
        return this;
    }

    public String getReportType() {
        return reportType;
    }

    public String getPeriod() {
        return period;
    }

    public int getTotalOrders() {
        return totalOrders;
    }

    public double getTotalSales() {
        return totalSales;
    }

}
