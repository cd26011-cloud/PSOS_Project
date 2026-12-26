/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package psos_project;

import java.time.LocalDate;
import java.util.ArrayList;

/**
 *
 * @author ASUS TUF
 */
public class PaymentController {

    private Order order;
    private Payment payment;
    private Receipt receipt;

    public ArrayList<Order> getUnpaidOrders(String customerId) {
        Order temp = new Order();
        return temp.findUnpaidOrders(customerId);
    }

    public boolean makePayment(String orderId, String method) {
        Order temp = new Order();
        order = temp.findOrder(orderId);
        if (order == null || order.getStatus().equals("Cancelled")) {
            return false;   // order tak wujud atau dah cancel
        }
        if (!method.equals("Cash at Counter") && !method.equals("Online Transfer")) {
            return false;
        }
        payment = new Payment();
        if (payment.findPayment(orderId) != null) {
            return false;   // order ni dah bayar
        }
        payment.setOrder(order);   // link payment to its order
        Payable payable = payment;   // refer to it through the interface
        payable.recordPayment(order.getOrderId(), order.getTotalPrice(), method, LocalDate.now().toString());
        return true;
    }

    public Receipt generateReceipt(String orderId) {
        Order temp = new Order();
        order = temp.findOrder(orderId);
        Payment finder = new Payment();
        payment = finder.findPayment(orderId);
        if (order == null || payment == null) {
            return null;   // belum bayar lagi
        }
        receipt = payment.getReceipt().createReceipt(order, payment);
        return receipt;
    }

}
