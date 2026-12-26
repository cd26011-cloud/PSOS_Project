/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package psos_project;

/**
 *
 * @author ASUS TUF
 */
public class AccountController {

    // data member, encapsulation
    private Customer customer;
    private User user;
    private String errorMessage = "";   // sebab register gagal

    
    public boolean registerCustomer(String name, String phone, String email, String password) {
        // id customer ikut berapa customer dah ada
        int count = 0;
        for (User u : User.userList) {
            if (u instanceof Customer) {
                count++;
            }
        }
        
        
        customer = new Customer(String.format("C%03d", count + 1), name, phone, email, password);

        if (!validateDetails()) {
            return false;
        }
        if (customer.checkEmailExists(email)) {
            errorMessage = "This email is already registered.";
            return false;
        }
        return customer.saveCustomer();
    }

    public boolean validateDetails() {
        if (customer == null) {
            return false;
        }
        boolean nameOk = !customer.getName().trim().isEmpty();
        boolean phoneOk = customer.getPhone().matches("\\d{9,12}");
        boolean emailOk = customer.getEmail().matches("[^@\\s]+@[^@\\s]+\\.[^@\\s]+");
        boolean passwordOk = customer.getPassword().length() >= 6;
        if (!nameOk) {
            errorMessage = "Name cannot be empty.";
        } else if (!phoneOk) {
            errorMessage = "Phone must be digits only (9 to 12 digits).";
        } else if (!emailOk) {
            errorMessage = "Email format is not valid.";
        } else if (!passwordOk) {
            errorMessage = "Password must be at least 6 characters.";
        }
        return nameOk && phoneOk && emailOk && passwordOk;
    }

    public String getErrorMessage() {
        return errorMessage;
    }

    public String login(String email, String password) {
        user = null;   // reset dulu, supaya login gagal tak guna user lama
        for (User u : User.userList) {
            if (u.verifyLogin(email, password)) {
                user = u;   // upcast, Customer/Staff/Admin simpan sebagai User
                return user.getRole();
            }
        }
        return null;   // salah email atau password
    }

    public User getUser() {
        return user;
    }

}
