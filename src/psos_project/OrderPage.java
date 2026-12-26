/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package psos_project;

/**
 *
 * @author ASUS TUF
 */
public class OrderPage {

    private String documentName;
    private String paperSize;
    private String colour;
    private int pages;
    private int copies;
    private String extraService;
    private String orderId;
    private String status;
    private OrderController orderController;

    public OrderPage(OrderController orderController) {
        this.orderController = orderController;
    }

    public void selectPlaceOrder() {
        System.out.println("\n--- Place Print Order ---");
        System.out.print("Document name: ");
        enterDocumentName(PSOS_Project.input.nextLine());

        System.out.print("Paper size (1 = A4, 2 = A3): ");
        String sizeChoice = PSOS_Project.input.nextLine().trim();
        if (!sizeChoice.equals("1") && !sizeChoice.equals("2")) {
            System.out.println("Invalid paper size. Pilih 1 atau 2 je.");
            return;
        }
        String size = sizeChoice.equals("2") ? "A3" : "A4";
        System.out.print("Colour (1 = Black & White, 2 = Colour): ");
        String colourChoice = PSOS_Project.input.nextLine().trim();
        if (!colourChoice.equals("1") && !colourChoice.equals("2")) {
            System.out.println("Invalid colour. Pilih 1 atau 2 je.");
            return;
        }
        String colour = colourChoice.equals("2") ? "Colour" : "Black & White";
        int pages = 0;
        int copies = 0;
        try {
            System.out.print("Number of pages: ");
            pages = Integer.parseInt(PSOS_Project.input.nextLine().trim());
            System.out.print("Number of copies: ");
            copies = Integer.parseInt(PSOS_Project.input.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Please key in number only.");   // pages / copies kekal 0, nanti kena reject
        }
        System.out.print("Extra service (None / Binding / Lamination): ");
        String extra = PSOS_Project.input.nextLine().trim();
        if (extra.isEmpty()) {
            extra = "None";
        }
        selectPrintOptions(size, colour, pages, copies, extra);
    }

    public void enterDocumentName(String documentName) {
        this.documentName = documentName;
    }

    public void confirmOrder() {
        System.out.print("Confirm order? (y/n): ");
        if (PSOS_Project.input.nextLine().trim().equalsIgnoreCase("y")) {
            orderId = orderController.saveOrder();
            System.out.println("Order placed. Order ID: " + orderId + " (Pending)");
        } else {
            System.out.println("Order not saved.");
        }
    }

    public void selectPrintOptions(String paperSize, String colour, int pages, int copies, String extraService) {
        this.paperSize = paperSize;
        this.colour = colour;
        this.pages = pages;
        this.copies = copies;
        this.extraService = extraService;
        confirmPrintOptions();
    }

    public void confirmPrintOptions() {
        double total = orderController.createOrder(PSOS_Project.loggedInUser.getUserId(), documentName,
                paperSize, colour, pages, copies, extraService);
        if (total < 0) {
            System.out.println("Invalid print options. Order not created.");
            return;
        }
        System.out.printf("Total price: RM %.2f%n", total);
        confirmOrder();
    }

    public void selectViewOrderStatus() {
        System.out.println("\n--- View Order Status ---");
        System.out.print("Order ID: ");
        enterOrderId(PSOS_Project.input.nextLine().trim());
        String currentStatus = orderController.getOrderStatus(orderId);
        Order found = new Order().findOrder(orderId);
        // customer cuma boleh tengok order sendiri
        if (found != null && PSOS_Project.loggedInUser instanceof Customer
                && !found.getCustomerId().equals(PSOS_Project.loggedInUser.getUserId())) {
            currentStatus = null;
        }
        if (currentStatus == null) {
            System.out.println("Order not found.");
        } else {
            System.out.println("Order " + orderId + " status: " + currentStatus);
        }
    }

    public void enterOrderId(String orderId) {
        this.orderId = orderId;
    }

    public void selectUpdateOrderStatus() {
        System.out.println("\n--- Update Order Status ---");
        for (Order o : orderController.getAllOrders()) {
            System.out.println(o.getOrderId() + " | " + o.getDocumentName() + " | " + o.getStatus());
        }
        System.out.print("Order ID: ");
        enterOrderId(PSOS_Project.input.nextLine().trim());
        System.out.println("1 = Pending, 2 = Printing, 3 = Ready for Collection, 4 = Completed, 5 = Cancelled");
        System.out.print("New status: ");
        String choice = PSOS_Project.input.nextLine().trim();
        String[] names = {"Pending", "Printing", "Ready for Collection", "Completed", "Cancelled"};
        String selected = "";
        if (choice.matches("[1-5]")) {
            selected = names[Integer.parseInt(choice) - 1];
        }
        selectNewStatus(selected);
    }

    public void selectNewStatus(String status) {
        this.status = status;
        if (orderController.updateStatus(orderId, this.status)) {
            System.out.println("Status updated to " + this.status + ".");
        } else {
            System.out.println("Update failed. Check order ID atau status.");
        }
    }

}
