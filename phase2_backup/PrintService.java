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
public class PrintService {

    private String serviceId;
    private String serviceName;
    private String paperSize;
    private String colour;
    private double price;

    // list service, siap ada data awal
    private static ArrayList<PrintService> serviceList = new ArrayList<PrintService>();

    static {
        serviceList.add(new PrintService("SV001", "Print A4 Black & White", "A4", "Black & White", 0.10));
        serviceList.add(new PrintService("SV002", "Print A4 Colour", "A4", "Colour", 0.50));
        serviceList.add(new PrintService("SV003", "Print A3 Black & White", "A3", "Black & White", 0.20));
        serviceList.add(new PrintService("SV004", "Print A3 Colour", "A3", "Colour", 1.00));
        serviceList.add(new PrintService("SV005", "Binding", "-", "-", 3.00));
        serviceList.add(new PrintService("SV006", "Lamination", "-", "-", 2.00));
    }

    public PrintService() {
    }

    public PrintService(String serviceId, String serviceName, String paperSize, String colour, double price) {
        this.serviceId = serviceId;
        this.serviceName = serviceName;
        this.paperSize = paperSize;
        this.colour = colour;
        this.price = price;
    }

    public String getServiceId() {
        return serviceId;
    }

    public String getServiceName() {
        return serviceName;
    }

    public String getPaperSize() {
        return paperSize;
    }

    public String getColour() {
        return colour;
    }

    public double getPrice() {
        return price;
    }

    public double getPricePerPage(String paperSize, String colour) {
        for (PrintService s : serviceList) {
            if (s.paperSize.equalsIgnoreCase(paperSize) && s.colour.equalsIgnoreCase(colour)) {
                return s.price;
            }
        }
        return 0.0;
    }

    public double getServicePrice(String extraService) {
        for (PrintService s : serviceList) {
            if (s.paperSize.equals("-") && s.serviceName.equalsIgnoreCase(extraService)) {
                return s.price;
            }
        }
        return 0.0;   // None atau tak jumpa, free
    }

    public ArrayList<PrintService> getAllServices() {
        return serviceList;
    }

    public boolean saveService(String serviceName, double price) {
        // kalau service dah ada, update harga je
        for (PrintService s : serviceList) {
            if (s.paperSize.equals("-") && s.serviceName.equalsIgnoreCase(serviceName)) {
                s.price = price;
                return true;
            }
        }
        String id = String.format("SV%03d", serviceList.size() + 1);
        serviceList.add(new PrintService(id, serviceName, "-", "-", price));
        return true;
    }

}
