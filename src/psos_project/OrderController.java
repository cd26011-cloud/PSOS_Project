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
public class OrderController {

    private Order order;
    private PrintService printService = new PrintService();

    // array saiz kertas dan warna yang dibenarkan
    private String[] validPaperSizes = {"A4", "A3"};
    private String[] validColours = {"Black & White", "Colour"};

    public double createOrder(String customerId, String documentName, String paperSize, String colour,
            int pages, int copies, String extraService) {
        order = new Order(customerId, documentName, paperSize, colour, pages, copies, extraService);
        if (!validateOptions()) {
            return -1;   // option tak valid
        }
        if (printService.getPricePerPage(paperSize, colour) <= 0) {
            return -2;   // price not available
        }
        return calculatePrice(order);
    }

    public double calculatePrice(Order order) {
        double pricePerPage = printService.getPricePerPage(order.getPaperSize(), order.getColour());
        double servicePrice = printService.getServicePrice(order.getExtraService());
        double total = computeTotal(pricePerPage, order.getPages(), order.getCopies(), servicePrice);
        order.setTotalPrice(total);
        return total;
    }

    public String saveOrder() {
        return order.saveOrder();
    }

    public boolean validateOptions() {
        if (order == null || order.getDocumentName().trim().isEmpty()) {
            return false;
        }
        boolean sizeOk = false;
        for (int i = 0; i < validPaperSizes.length; i++) {
            if (validPaperSizes[i].equals(order.getPaperSize())) {
                sizeOk = true;
            }
        }
        boolean colourOk = false;
        for (int i = 0; i < validColours.length; i++) {
            if (validColours[i].equals(order.getColour())) {
                colourOk = true;
            }
        }
        // extra service kena None atau service yang wujud
        boolean extraOk = order.getExtraService().equalsIgnoreCase("None");
        for (PrintService s : printService.getAllServices()) {
            if (s.getPaperSize().equals("-") && s.getServiceName().equalsIgnoreCase(order.getExtraService())) {
                extraOk = true;
            }
        }
        return sizeOk && colourOk && extraOk && order.getPages() > 0 && order.getCopies() > 0;
    }

    public double computeTotal(double pricePerPage, int pages, int copies, double servicePrice) {
        return (pricePerPage * pages * copies) + servicePrice;
    }

    public String getOrderStatus(String orderId) {
        Order found = getOrder(orderId);
        if (found == null) {
            return null;
        }
        return found.getStatus();
    }

    public ArrayList<Order> getAllOrders() {
        Order temp = new Order();
        return temp.findAllOrders();
    }

    public ArrayList<Order> getAllOrders(String status) {   // overloading
        return new Order().findAllOrders(status);
    }

    public Order getOrder(String orderId) {
        Order temp = new Order();
        return temp.findOrder(orderId);
    }

    public boolean updateStatus(String orderId, String status) {
        Order found = getOrder(orderId);
        if (found == null) {
            return false;
        }
        return found.setStatus(status);
    }

}
