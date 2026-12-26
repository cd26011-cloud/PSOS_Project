/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package psos_project;

import java.util.Scanner;

/**
 *
 * @author ASUS TUF
 */
public class PSOS_Project {

    // satu Scanner je untuk semua page
    public static Scanner input = new Scanner(System.in);
    // user yang tengah login
    public static User loggedInUser;

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // data awal, staff dengan admin
        User.userList.add(new Staff("S001", "Staff One", "0111111111", "staff@psos.com", "staff123", "Counter Staff"));
        User.userList.add(new Admin("A001", "Admin One", "0122222222", "admin@psos.com", "admin123", 1));

        AccountController accountController = new AccountController();
        OrderController orderController = new OrderController();
        PaymentController paymentController = new PaymentController();
        AdminController adminController = new AdminController();

        AccountPage accountPage = new AccountPage(accountController);
        OrderPage orderPage = new OrderPage(orderController);
        PaymentPage paymentPage = new PaymentPage(paymentController);
        AdminPage adminPage = new AdminPage(adminController);

        System.out.println("=== PRINTING SERVICE ORDER SYSTEM ===");
        boolean running = true;
        while (running) {
            System.out.println("\n1. Register Account");
            System.out.println("2. Login");
            System.out.println("0. Exit");
            System.out.print("Choose: ");
            String choice = input.nextLine().trim();

            if (choice.equals("1")) {
                accountPage.selectRegister();
            } else if (choice.equals("2")) {
                accountPage.selectLogin();
                loggedInUser = accountController.getUser();
                if (loggedInUser != null) {
                    runSession(accountPage, orderPage, paymentPage, adminPage);
                }
            } else if (choice.equals("0")) {
                running = false;
            }
        }
        System.out.println("Goodbye.");
    }

    private static void runSession(AccountPage accountPage, OrderPage orderPage,
            PaymentPage paymentPage, AdminPage adminPage) {
        String role = loggedInUser.getRole();   // polymorphism, method ikut jenis user sebenar

        // downcast, baru boleh guna method Customer
        if (loggedInUser instanceof Customer) {
            Customer customer = (Customer) loggedInUser;
            System.out.println("Customer since " + customer.getRegisteredDate());
        }

        boolean loggedIn = true;
        while (loggedIn) {
            accountPage.displayRoleMenu(role);
            String choice = input.nextLine().trim();

            if (choice.equals("0")) {
                loggedIn = false;
            } else if (role.equals("Customer")) {
                if (choice.equals("1")) {
                    orderPage.selectPlaceOrder();
                } else if (choice.equals("2")) {
                    orderPage.selectViewOrderStatus();
                } else if (choice.equals("3")) {
                    paymentPage.selectMakePayment();
                } else if (choice.equals("4")) {
                    paymentPage.selectGenerateReceipt();
                }
            } else if (role.equals("Staff")) {
                if (choice.equals("1")) {
                    orderPage.selectViewOrderStatus();
                } else if (choice.equals("2")) {
                    orderPage.selectUpdateOrderStatus();
                }
            } else if (role.equals("Admin")) {
                if (choice.equals("1")) {
                    adminPage.selectManageServiceAndPrice();
                } else if (choice.equals("2")) {
                    adminPage.selectGenerateSalesReport();
                }
            }
        }
        loggedInUser = null;
    }

}
