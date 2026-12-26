/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package psos_project;

import java.io.Serializable;

import java.time.LocalDate;
import java.util.ArrayList;

/**
 *
 * @author ASUS TUF
 */
public class Order implements Serializable {

    private String orderId;
    private String customerId;
    private Customer customer;   // association, who placed the order
    private String documentName;
    private String paperSize;
    private String colour;
    private int pages;
    private int copies;
    private String extraService;
    private double totalPrice;
    private String status;
    private String orderDate;

    // array status yang dibenarkan
    private static final String[] STATUS_LIST = {"Pending", "Printing", "Ready for Collection", "Completed", "Cancelled"};

    private static ArrayList<Order> orderList = new ArrayList<Order>();

    public Order() {
    }

    public Order(String customerId, String documentName, String paperSize, String colour,
            int pages, int copies, String extraService) {
        this.customerId = customerId;
        for (User u : User.userList) {   // find the Customer object
            if (u instanceof Customer && u.getUserId().equals(customerId)) {
                this.customer = (Customer) u;
            }
        }
        this.documentName = documentName;
        this.paperSize = paperSize;
        this.colour = colour;
        this.pages = pages;
        this.copies = copies;
        this.extraService = extraService;
        this.totalPrice = 0.0;
        this.status = "Pending";
        this.orderDate = LocalDate.now().toString();
    }

    public String getOrderId() {
        return orderId;
    }

    public String getCustomerId() {
        return customerId;
    }

    public Customer getCustomer() {
        return customer;
    }

    public String getDocumentName() {
        return documentName;
    }

    public String getPaperSize() {
        return paperSize;
    }

    public String getColour() {
        return colour;
    }

    public int getPages() {
        return pages;
    }

    public int getCopies() {
        return copies;
    }

    public String getExtraService() {
        return extraService;
    }

    public double getTotalPrice() {
        return totalPrice;
    }

    public String getOrderDate() {
        return orderDate;
    }

    public String saveOrder() {
        generateOrderId();
        orderList.add(this);
        return orderId;
    }

    public void generateOrderId() {
        this.orderId = String.format("ORD%03d", orderList.size() + 1);
    }

    public boolean setStatus(String status) {
        for (int i = 0; i < STATUS_LIST.length; i++) {
            if (STATUS_LIST[i].equalsIgnoreCase(status)) {
                this.status = STATUS_LIST[i];
                return true;
            }
        }
        return false;   // status tak wujud dalam array
    }

    public void setTotalPrice(double totalPrice) {
        this.totalPrice = totalPrice;
    }

    public ArrayList<Order> findUnpaidOrders(String customerId) {
        ArrayList<Order> unpaidList = new ArrayList<Order>();
        Payment payment = new Payment();
        for (Order o : orderList) {
            if (o.customerId.equals(customerId) && !o.status.equals("Cancelled")
                    && payment.findPayment(o.orderId) == null) {
                unpaidList.add(o);   // belum bayar lagi
            }
        }
        return unpaidList;
    }

    public Order findOrder(String orderId) {
        for (Order o : orderList) {
            if (o.orderId.equalsIgnoreCase(orderId)) {
                return o;
            }
        }
        return null;
    }

    public String getStatus() {
        return status;
    }

    public ArrayList<Order> findAllOrders() {
        return orderList;
    }

    // overloading: same name, filtered by status
    public ArrayList<Order> findAllOrders(String status) {
        ArrayList<Order> result = new ArrayList<Order>();
        for (Order o : orderList) {
            if (o.status.equals(status)) {
                result.add(o);
            }
        }
        return result;
    }

    static ArrayList<Order> getOrderList() {   // used by DataStore
        return orderList;
    }

}
