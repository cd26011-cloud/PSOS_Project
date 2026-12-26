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
public class PaymentPage {

    private String orderId;
    private String method;
    private PaymentController paymentController;

    public PaymentPage(PaymentController paymentController) {
        this.paymentController = paymentController;
    }

    public void selectMakePayment() {
        System.out.println("\n--- Make Payment ---");
        ArrayList<Order> unpaid = paymentController.getUnpaidOrders(PSOS_Project.loggedInUser.getUserId());
        if (unpaid.isEmpty()) {
            System.out.println("No unpaid orders.");
            return;
        }
        for (Order o : unpaid) {
            System.out.printf("%s | %s | RM %.2f%n", o.getOrderId(), o.getDocumentName(), o.getTotalPrice());
        }
        System.out.print("Order ID to pay: ");
        String chosenId = PSOS_Project.input.nextLine().trim();
        boolean found = false;
        for (Order o : unpaid) {
            if (o.getOrderId().equalsIgnoreCase(chosenId)) {
                found = true;
            }
        }
        if (!found) {
            System.out.println("Payment failed. Order ID tiada dalam senarai unpaid anda.");
            return;
        }
        selectOrder(chosenId);
    }

    public void selectOrder(String orderId) {
        this.orderId = orderId;
        System.out.print("Method (1 = Cash at Counter, 2 = Online Transfer): ");
        String choice = PSOS_Project.input.nextLine().trim();
        if (choice.equals("1")) {
            selectPaymentMethod("Cash at Counter");
        } else if (choice.equals("2")) {
            selectPaymentMethod("Online Transfer");
        } else {
            System.out.println("Payment failed. Pilih 1 atau 2 je.");
        }
    }

    public void selectPaymentMethod(String method) {
        this.method = method;
        confirmPayment();
    }

    public void confirmPayment() {
        if (paymentController.makePayment(orderId, method)) {
            System.out.println("Payment successful via " + method + ".");
        } else {
            System.out.println("Payment failed. Order tak valid atau dah bayar.");
        }
    }

    public void selectGenerateReceipt() {
        System.out.println("\n--- Generate Receipt ---");
        System.out.print("Order ID: ");
        enterOrderId(PSOS_Project.input.nextLine().trim());
        Receipt r = null;
        Order found = new Order().findOrder(orderId);
        // customer cuma boleh tengok receipt order sendiri
        boolean allowed = found != null && (!(PSOS_Project.loggedInUser instanceof Customer)
                || found.getCustomerId().equals(PSOS_Project.loggedInUser.getUserId()));
        if (allowed) {
            r = paymentController.generateReceipt(orderId);
        }
        if (r == null) {
            System.out.println("No payment found for this order.");
            return;
        }
        System.out.println("\n========== RECEIPT ==========");
        System.out.println("Receipt ID : " + r.getReceiptId());
        System.out.println("Order ID   : " + r.getOrderId());
        System.out.println("Customer   : " + r.getCustomerName());
        System.out.println("Items      : " + r.getItems());
        System.out.printf("Total      : RM %.2f%n", r.getTotalPrice());
        System.out.println("Method     : " + r.getPaymentMethod());
        System.out.println("Date       : " + r.getDate());
        System.out.println("=============================");
    }

    public void enterOrderId(String orderId) {
        this.orderId = orderId;
    }

}
