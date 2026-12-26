/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package psos_project;

import java.io.Serializable;

/**
 *
 * @author ASUS TUF
 */
public class Receipt implements Serializable {

    private String receiptId;
    private String orderId;
    private String customerName;
    private String items;
    private double totalPrice;
    private String paymentMethod;
    private String date;

    public Receipt createReceipt(Order order, Payment payment) {
        this.receiptId = "RC" + payment.getPaymentId();
        this.orderId = order.getOrderId();
        this.customerName = order.getCustomer().getName();
        // cari nama customer dalam list user
        for (User u : User.userList) {
            if (u.getUserId().equals(order.getCustomerId())) {
                this.customerName = u.getName();
            }
        }
        this.items = order.getDocumentName() + " (" + order.getPaperSize() + ", " + order.getColour()
                + ", " + order.getPages() + " pages x " + order.getCopies() + " copies, "
                + order.getExtraService() + ")";
        this.totalPrice = payment.getAmount();
        this.paymentMethod = payment.getMethod();
        this.date = payment.getPaymentDate();
        return this;
    }

    public String getReceiptId() {
        return receiptId;
    }

    public String getOrderId() {
        return orderId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getItems() {
        return items;
    }

    public double getTotalPrice() {
        return totalPrice;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public String getDate() {
        return date;
    }

}
