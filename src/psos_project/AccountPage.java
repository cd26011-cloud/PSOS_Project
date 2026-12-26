/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package psos_project;

/**
 *
 * @author ASUS TUF
 */
public class AccountPage {

    private String name;
    private String phone;
    private String email;
    private String password;
    private AccountController accountController;

    public AccountPage(AccountController accountController) {
        this.accountController = accountController;
    }

    public void selectRegister() {
        System.out.println("\n--- Register Account ---");
        System.out.print("Name: ");
        String name = PSOS_Project.input.nextLine();
        System.out.print("Phone (digits only): ");
        String phone = PSOS_Project.input.nextLine();
        System.out.print("Email: ");
        String email = PSOS_Project.input.nextLine();
        System.out.print("Password (min 6 characters): ");
        String password = PSOS_Project.input.nextLine();
        enterRegistrationDetails(name, phone, email, password);
    }

    public void enterRegistrationDetails(String name, String phone, String email, String password) {
        this.name = name;
        this.phone = phone;
        this.email = email;
        this.password = password;
        if (accountController.registerCustomer(this.name, this.phone, this.email, this.password)) {
            System.out.println("Registration successful. Please login.");
        } else {
            System.out.println("Registration failed. " + accountController.getErrorMessage());
        }
    }

    public void selectLogin() {
        System.out.println("\n--- Login ---");
        System.out.print("Email: ");
        String email = PSOS_Project.input.nextLine();
        System.out.print("Password: ");
        String password = PSOS_Project.input.nextLine();
        enterLoginDetails(email, password);
    }

    public void enterLoginDetails(String email, String password) {
        this.email = email;
        this.password = password;
        String role = accountController.login(this.email, this.password);
        if (role == null) {
            System.out.println("Invalid email or password.");
        } else {
            System.out.println("Login successful. Welcome, " + accountController.getUser().getName() + ".");
        }
    }

    public void displayRoleMenu(String role) {
        System.out.println("\n=== " + role + " Menu ===");
        if (role.equals("Customer")) {
            System.out.println("1. Place Print Order");
            System.out.println("2. View Order Status");
            System.out.println("3. Make Payment");
            System.out.println("4. Generate Receipt");
        } else if (role.equals("Staff")) {
            System.out.println("1. View Order Status");
            System.out.println("2. Update Order Status");
        } else if (role.equals("Admin")) {
            System.out.println("1. Manage Service and Price");
            System.out.println("2. Generate Sales Report");
        }
        System.out.println("0. Logout");
        System.out.print("Choose: ");
    }

}
