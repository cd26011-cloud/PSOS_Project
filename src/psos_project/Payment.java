/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package psos_project;

import java.io.Serializable;

import java.util.ArrayList;

/**
 *
 * @author ASUS TUF
 */
public class Payment implements Payable, Serializable {

    private String paymentId;
    private String orderId;
    private double amount;
    private String method;
    private String paymentDate;
    private Order order;   // association, the order being paid
    private Receipt receipt;   // composition, Receipt hidup dalam Payment

    private static ArrayList<Payment> paymentList = new ArrayList<Payment>();

    public Payment() {
        receipt = new Receipt();   // Payment cipta Receipt sendiri
    }

    public String getPaymentId() {
        return paymentId;
    }

    public String getOrderId() {
        return orderId;
    }

    @Override
    public double getAmount() {
        return amount;
    }

    public String getMethod() {
        return method;
    }

    public String getPaymentDate() {
        return paymentDate;
    }

    public Receipt getReceipt() {
        return receipt;
    }

    @Override
    public String recordPayment(String orderId, double amount, String method, String date) {
        this.paymentId = String.format("PAY%03d", paymentList.size() + 1);
        this.orderId = orderId;
        this.amount = amount;
        this.method = method;
        this.paymentDate = date;
        paymentList.add(this);
        return paymentId;
    }

    public Order getOrder() {
        return order;
    }

    public void setOrder(Order order) {
        this.order = order;
    }

    static ArrayList<Payment> getPaymentList() {   // used by DataStore
        return paymentList;
    }

    public Payment findPayment(String orderId) {
        for (Payment p : paymentList) {
            if (p.orderId.equalsIgnoreCase(orderId)) {
                return p;
            }
        }
        return null;
    }

    public ArrayList<Payment> findPaymentsByPeriod(String period) {
        ArrayList<Payment> result = new ArrayList<Payment>();
        for (Payment p : paymentList) {
            // period contoh 2026-12 (bulan) atau 2026-12-06 (hari)
            if (p.paymentDate.startsWith(period)) {
                result.add(p);
            }
        }
        return result;
    }

}
