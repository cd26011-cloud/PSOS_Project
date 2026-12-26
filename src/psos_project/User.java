/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package psos_project;

import java.io.Serializable;

import java.util.ArrayList;

/**
 *
 * @author ASUS TUF
 */
public abstract class User implements Serializable {

    protected String userId;
    protected String name;
    protected String phone;
    protected String email;
    protected String password;
    protected String role;

    // semua user (Customer, Staff, Admin) masuk list ni
    protected static ArrayList<User> userList = new ArrayList<User>();

    public User(String userId, String name, String phone, String email, String password) {
        this.userId = userId;
        this.name = name;
        this.phone = phone;
        this.email = email;
        this.password = password;
    }

    public boolean verifyLogin(String email, String password) {
        // email tak kisah huruf besar kecil, password kena sama betul
        return this.email.equalsIgnoreCase(email) && this.password.equals(password);
    }

    // abstract, tiap subclass kena bagi role dia sendiri
    public abstract String getRole();

    public String getUserId() {
        return userId;
    }

    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPassword(String password) {
        this.password = password;
    }

}
