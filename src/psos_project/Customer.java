/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package psos_project;

import java.time.LocalDate;

/**
 *
 * @author ASUS TUF
 */
public class Customer extends User {

    private String registeredDate;

    public Customer(String userId, String name, String phone, String email, String password) {
        super(userId, name, phone, email, password);
        this.role = "Customer";
        this.registeredDate = LocalDate.now().toString();
    }

    // constructor, yang ni boleh letak tarikh sendiri
    public Customer(String userId, String name, String phone, String email, String password, String registeredDate) {
        this(userId, name, phone, email, password);
        this.registeredDate = registeredDate;
    }

    @Override
    public String getRole() {
        return role;
    }

    public String getRegisteredDate() {
        return registeredDate;
    }

    public boolean checkEmailExists(String email) {
        for (User u : userList) {
            if (u.getEmail().equalsIgnoreCase(email)) {
                return true;   // dah ada orang guna email ni
            }
        }
        return false;
    }

    public boolean saveCustomer() {
        userList.add(this); // add into array
        return true;
    }

}
